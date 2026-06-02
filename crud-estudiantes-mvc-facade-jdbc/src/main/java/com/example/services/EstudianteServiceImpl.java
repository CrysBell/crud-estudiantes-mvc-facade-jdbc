package com.example.services;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.example.dao.DBConexion;
import com.example.models.Estudiante;
import com.example.models.Genero;

public class EstudianteServiceImpl implements EstudianteService{

	@Override
	public boolean isConnectionOk() throws SQLException {
		
		DBConexion dbConexion = new DBConexion("root", "Temp2026");
		
		boolean connectionOk = false;
		Connection connection = null;
		
		try {
			connection = dbConexion.getConnection();
			if(connection != null)
				connectionOk = true;
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if (connection != null)
				connection.close();
		}
		 
		return connectionOk;
	}

	@Override
	public List<Estudiante> getEstudiantes(){
		
		List<Estudiante> estudiantes = new ArrayList<Estudiante>();
		try (DBConexion dbConexion = new DBConexion("root", "Temp2026");
				Connection connection = dbConexion.getConnection()) {
			
			ResultSet rs = dbConexion.getEstudiantes(connection);
			
			while (rs.next()) {
				
				estudiantes.add(
						Estudiante.builder()
						.id(rs.getInt("idestudiantes"))
						.nombre(rs.getString("nombre"))
						.primerApellido(rs.getString("primerApellido"))
						.segundoApellido(rs.getString("segundoApellido"))
						.genero(Genero.valueOf(rs.getString("genero")))
						.totalAsignaturas(rs.getString("totalAsignaturas"))
						.fechaNacimiento(rs.getDate("fechaNacimiento").toLocalDate())
						.becaConcedida(new BigDecimal(rs.getDouble("becaConcedida")))
						.fechaAlta(rs.getDate("fechaAlta").toLocalDate())
						.facultadId(rs.getInt("facultadId"))
						.build()
						);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		return estudiantes;
	}

	@Override
	public void altaEstudiante (Estudiante estudiante, 
			List<String> emails, 
			List<String> nTelefonos) throws SQLException {
		// TODO Auto-generated method stub
		 try (DBConexion dbConexion = new DBConexion("root", "Temp2026"); 
				 Connection connection = dbConexion.getConnection()) {
			 
			 dbConexion.altaEstudiante(estudiante, emails, nTelefonos, connection);
			 
			 System.out.println("Estudiante dado de alta correctamente");
			
		} catch (Exception e) {
			
		}
	}
	
}
	


