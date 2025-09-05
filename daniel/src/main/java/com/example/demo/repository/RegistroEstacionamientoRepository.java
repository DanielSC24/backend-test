package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.EstacionamientoRegistro;

@Repository
public interface RegistroEstacionamientoRepository extends JpaRepository<EstacionamientoRegistro, Long>{
	List<EstacionamientoRegistro> findByPlacaNumero(String placaNumero);
	Optional<EstacionamientoRegistro> findByPlacaNumeroAndSalidaTimeIsNull(String placaNumero);
	
	@Query("SELECT er FROM estacionamiento_registros er WHERE er.placaNumero = :placaNumero " +
	           "AND er.salidaTime IS NOT NULL AND er.entradaTime >= :empiezaFecha AND er.entradaTime <= :finFecha")
	List<EstacionamientoRegistro> findCompletoRegistroByPlacaNumeroRangoFecha(
			@Param("placaNumero") String placaNumero,
			@Param("empiezaFecha") LocalDateTime empiezaFecha,
			@Param("finFecha") LocalDateTime finFecha
			);
	List<EstacionamientoRegistro> findBySalidaTimeIsNull();

}
