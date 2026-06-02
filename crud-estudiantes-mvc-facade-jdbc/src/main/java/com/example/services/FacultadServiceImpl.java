package com.example.services;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.example.dao.DBConexion;
import com.example.models.Facultad;

public class FacultadServiceImpl implements FacultadService{
	private static final Logger LOG = Logger.getLogger("FacultadesServiceImpl");
	
	@Override
	public List<Facultad> getFacultades() throws Exception {
		List<Facultad> facultades = new ArrayList<Facultad>();
		
		try (DBConexion dbConexion = new DBConexion("root", "Temp2026");
				
			Connection connection = dbConexion. getConnection()){
			
				ResultSet rs = dbConexion.getFacult(connection);
				
				while (rs.next()) {
					facultades.add(Facultad.builder()
							.id(rs.getInt("id"))
							.nombre(rs.getString("nombre"))
							.build());
				}
			
		} catch (SQLException e) {
			
			LOG.severe("Error recuperando Dptos en la capa de servicio y la causa más probable es:" + e.getMessage());
			e.printStackTrace();
		}
		
		
		return facultades;
	}


}
