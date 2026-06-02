package com.example.services;

import java.sql.SQLException;
import java.util.List;

import com.example.models.Estudiante;

public interface EstudianteService {
	
	boolean isConnectionOk() throws SQLException;
	List<Estudiante> getEstudiantes();
	void altaEstudiante(Estudiante estudiante, 
			List<String> emails, 
			List<String> nTelefonos) throws SQLException;
	
	
}
