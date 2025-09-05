package com.example.demo.service;

import java.util.List;

import com.example.demo.model.EstacionamientoRegistro;
import com.example.demo.model.TipoVehiculo;
import com.example.demo.model.Vehiculo;

public interface EstacionamientoService {
	Vehiculo registroVehiculo(String plateNumber, TipoVehiculo tipo);
	EstacionamientoRegistro registrarEntrada(String placaNumero);
	EstacionamientoRegistro registrarSalida(String placaNumero);
	double calcularTarifaEstacionamiento(String placaNumero);
	double obtenerTarifaMes(String placaNumero, int year, int mes);
	List<EstacionamientoRegistro> obtenerEstacionamientosActivos();

}
