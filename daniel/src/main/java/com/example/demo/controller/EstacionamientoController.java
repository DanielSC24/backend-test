package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.EstacionamientoRegistro;
import com.example.demo.model.TipoVehiculo;
import com.example.demo.model.Vehiculo;
import com.example.demo.service.EstacionamientoService;

@RestController
@RequestMapping("api/estacionamiento")
public class EstacionamientoController {
	private final EstacionamientoService estacionamientoService;
	
	public EstacionamientoController(EstacionamientoService estacionamientoService) {
		this.estacionamientoService = estacionamientoService;
	}
	
	@PostMapping("/vehiculo")
	public ResponseEntity<Vehiculo> registroVehiculo(
			@RequestParam String placaNumero,
			@RequestParam TipoVehiculo tipo){
		Vehiculo vehiculo = estacionamientoService.registroVehiculo(placaNumero, tipo);
		return ResponseEntity.ok(vehiculo);
	}
	
	@PostMapping("/entrada/{placaNumero}")
	public ResponseEntity<EstacionamientoRegistro> registroEntrada(@PathVariable String placaNumero){
		EstacionamientoRegistro registro = estacionamientoService.registrarEntrada(placaNumero);
		return ResponseEntity.ok(registro);
	}
	
	@GetMapping("/salida/{placaNumero}")
	public ResponseEntity<EstacionamientoRegistro> registroSalida(@PathVariable String placaNumero){
		EstacionamientoRegistro registro = estacionamientoService.registrarSalida(placaNumero);
		return ResponseEntity.ok(registro);
	}
	
	@GetMapping("/tarifa/{placaNumero}")
	public ResponseEntity<Double> getTarifaActual(@PathVariable String placaNumero){
		double tarifa = estacionamientoService.calcularTarifaEstacionamiento(placaNumero);
		return ResponseEntity.ok(tarifa);
	}
	
	@GetMapping("/tarifa-mensual/{placaNumero}")
	public ResponseEntity<Double> getMensualTarifa(
			@PathVariable String placaNumero,
			@RequestParam int year,
			@RequestParam int mes){
		double tarifa = estacionamientoService.obtenerTarifaMes(placaNumero, year, mes);
		return ResponseEntity.ok(tarifa);
	}
	
	@GetMapping("/activos")
	public ResponseEntity<List<EstacionamientoRegistro>> getEstacionamientosActivos(){
		List<EstacionamientoRegistro> estacionamientosActivos = estacionamientoService.obtenerEstacionamientosActivos();
		return ResponseEntity.ok(estacionamientosActivos);
	}

}
