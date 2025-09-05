package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.EstacionamientoRegistro;
import com.example.demo.model.TipoVehiculo;
import com.example.demo.model.Vehiculo;
import com.example.demo.repository.RegistroEstacionamientoRepository;
import com.example.demo.repository.VehiculoRepository;
import java.time.YearMonth;

@Service
@Transactional
public class EstacionamientoServiceImpl implements EstacionamientoService {
	
	private final VehiculoRepository vehiculoRepository;
	private final RegistroEstacionamientoRepository registroEstacionamientoRepository;
	
	public EstacionamientoServiceImpl(VehiculoRepository vehiculoRepository, RegistroEstacionamientoRepository registroEstacionamientoRepository) {
		this.vehiculoRepository = vehiculoRepository;
		this.registroEstacionamientoRepository = registroEstacionamientoRepository;
	}
	
	@Override
    public Vehiculo registroVehiculo(String placaNumero, TipoVehiculo tipo) {
        Optional<Vehiculo> existeVehiculo = vehiculoRepository.findByPlacaNumero(placaNumero);
        
        if (existeVehiculo.isPresent()) {
        	Vehiculo vehiculo = existeVehiculo.get();
        	vehiculo.setTipo(tipo);
            return vehiculoRepository.save(vehiculo);
        }
        
        Vehiculo newVehicle = new Vehiculo(placaNumero, tipo);
        return vehiculoRepository.save(newVehicle);
    }
    
    @Override
    public EstacionamientoRegistro registrarEntrada(String placaNumero) {
        
        Optional<EstacionamientoRegistro> activeRecord = registroEstacionamientoRepository.findByPlacaNumeroAndSalidaTimeIsNull(placaNumero);
        if (activeRecord.isPresent()) {
            throw new IllegalStateException("El vehículo ya está estacionado");
        }
        
        // Get or create vehicle
        Optional<Vehiculo> vehiculoOpt = vehiculoRepository.findByPlacaNumero(placaNumero);
        Vehiculo vehiculo = vehiculoOpt.orElseGet(() -> 
            registroVehiculo(placaNumero, TipoVehiculo.NO_RESIDENTES) 
        );
        
        EstacionamientoRegistro registro = new EstacionamientoRegistro(placaNumero, vehiculo.getTipo(), LocalDateTime.now());
        return registroEstacionamientoRepository.save(registro);
    }
    
    @Override
    public EstacionamientoRegistro registrarSalida(String placaNumero) {
    	EstacionamientoRegistro registro = registroEstacionamientoRepository.findByPlacaNumeroAndSalidaTimeIsNull(placaNumero)
                .orElseThrow(() -> new IllegalStateException("No se encontró estacionamiento activo para el vehículo"));
        
        registro.setSalidaTime(LocalDateTime.now());
        
        if (registro.getTipoVehiculo() == TipoVehiculo.NO_RESIDENTES) {
            long registroMinutos = registro.getRegistroMinutos();
            double cantidad = registroMinutos * 0.5;
            registro.setCantidadPagar(cantidad);
        } 

        else if (registro.getTipoVehiculo() == TipoVehiculo.RESIDENTES) {
            long estacionamientoMinutos = registro.getRegistroMinutos();
            Vehiculo vehiculo = vehiculoRepository.findByPlacaNumero(placaNumero)
                    .orElseThrow(() -> new IllegalStateException("Vehiculo No encontrado"));
            vehiculo.agregarParkedMinutos((int) estacionamientoMinutos);
            vehiculoRepository.save(vehiculo);
        }
        
        return registroEstacionamientoRepository.save(registro);
    }
    
    @Override
    public double calcularTarifaEstacionamiento(String plateNumber) {
        EstacionamientoRegistro registro = registroEstacionamientoRepository.findByPlacaNumeroAndSalidaTimeIsNull(plateNumber)
                .orElseThrow(() -> new IllegalStateException("No se encontró estacionamiento activo para el vehículo"));
        
        if (registro.getTipoVehiculo() != TipoVehiculo.NO_RESIDENTES) {
            throw new IllegalStateException("Sólo los vehículos de no residentes pagan a la salida");
        }
        
        long estacionamientoMinutos = java.time.Duration.between(registro.getEntradaTime(), LocalDateTime.now()).toMinutes();
        return estacionamientoMinutos * 0.5;
    }
    
    @Override
    public double obtenerTarifaMes(String placaNumero, int year, int mes) {
        Vehiculo vehiculo = vehiculoRepository.findByPlacaNumero(placaNumero)
                .orElseThrow(() -> new IllegalStateException("Vehiculo no encontrado"));
        
        if (vehiculo.getTipo() != TipoVehiculo.RESIDENTES) {
            throw new IllegalStateException("Sólo los vehículos residentes tienen cuotas mensuales");
        }
        
        YearMonth yearMes = YearMonth.of(year, mes);
        LocalDateTime empiezaFecha = yearMes.atDay(1).atStartOfDay();
        LocalDateTime finFecha = yearMes.atEndOfMonth().atTime(23, 59, 59);
        
        List<EstacionamientoRegistro> records = registroEstacionamientoRepository
        		.findCompletoRegistroByPlacaNumeroRangoFecha(placaNumero, empiezaFecha, finFecha);
            
        
        long totalMinutes = records.stream()
                .mapToLong(EstacionamientoRegistro::getRegistroMinutos)
                .sum();
        
        return totalMinutes * 0.05;
    }
    
    @Override
    public List<EstacionamientoRegistro> obtenerEstacionamientosActivos() {
        return registroEstacionamientoRepository.findBySalidaTimeIsNull();
    }

}
