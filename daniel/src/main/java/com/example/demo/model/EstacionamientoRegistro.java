package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "estacionamiento_registros")
public class EstacionamientoRegistro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "placa_numero", nullable = false)
    private String placaNumero;
    
    @Column(name = "entrada_time", nullable = false)
    private LocalDateTime entradaTime;
    
    @Column(name = "salida_time")
    private LocalDateTime salidaTime;
    
    @Column(name = "cantidad_pagar")
    private Double cantidadPagar = 0.0;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoVehiculo tipoVehiculo;

	public EstacionamientoRegistro() {
		
	}
    
	public EstacionamientoRegistro(String placaNumero, TipoVehiculo tipoVehiculo, LocalDateTime entradaTime) {
		this.placaNumero = placaNumero;
		this.tipoVehiculo = tipoVehiculo;
		this.entradaTime = entradaTime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPlacaNumero() {
		return placaNumero;
	}

	public void setPlacaNumero(String placaNumero) {
		this.placaNumero = placaNumero;
	}

	public LocalDateTime getEntradaTime() {
		return entradaTime;
	}

	public void setEntradaTime(LocalDateTime entradaTime) {
		this.entradaTime = entradaTime;
	}

	public LocalDateTime getSalidaTime() {
		return salidaTime;
	}

	public void setSalidaTime(LocalDateTime salidaTime) {
		this.salidaTime = salidaTime;
	}

	public Double getCantidadPagar() {
		return cantidadPagar;
	}

	public void setCantidadPagar(Double cantidadPagar) {
		this.cantidadPagar = cantidadPagar;
	}

	public TipoVehiculo getTipoVehiculo() {
		return tipoVehiculo;
	}

	public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}
    
	public long getRegistroMinutos() {
		if(salidaTime == null) return 0;
		return java.time.Duration.between(salidaTime, entradaTime).toMinutes();
	}

}
