package com.example.models;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Builder;

@Builder
public record Estudiante(
		int id, 
		String nombre, 
		String primerApellido, 
		String segundoApellido, 
		Genero genero,
		String totalAsignaturas,
		LocalDate fechaNacimiento,
		BigDecimal becaConcedida,
		LocalDate fechaAlta,
		int facultadId ) {

	
}
