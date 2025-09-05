package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {
	@Id
    @Column(name = "placa_numero", unique = true)
    private String numeroPlaca;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoVehiculo tipo;
    
    @Column(name = "total_estacionamiento_minutos")
    private int totalEstacionamientoMinutos = 0;
    
   
    public Vehiculo() {}
    
    public Vehiculo(String numeroPlaca, TipoVehiculo tipo) {
        this.numeroPlaca = numeroPlaca;
        this.tipo = tipo;
    }
    
    // Getters and Setters
    public String getNumeroPlaca() { return numeroPlaca; }
    public void setNumeroPlaca(String numeroPlaca) { this.numeroPlaca = numeroPlaca; }
    
    public TipoVehiculo getTipo() { return tipo; }
    public void setTipo(TipoVehiculo tipo) { this.tipo = tipo; }
    
    public int getTotalParkedMinutos() { return totalEstacionamientoMinutos; }
    public void setTotalParkedMinutos(int totalParkedMinutos) { 
        this.totalEstacionamientoMinutos = totalParkedMinutos; 
    }
    public void agregarParkedMinutos(int minutes) {
        this.totalEstacionamientoMinutos += minutes;
    }

}
