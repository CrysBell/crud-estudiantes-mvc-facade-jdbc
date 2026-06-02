package com.example.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Logger;

import com.example.models.Estudiante;
import com.example.services.EstudianteService;
import com.example.services.EstudianteServiceImpl;

/**
 * Servlet implementation class MainController
 */
@WebServlet("/MainController")
public class MainController extends HttpServlet {
	
	
	private static final long serialVersionUID = 1L;  
	
	private static final Logger LOG = Logger.getLogger("MainController");
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MainController() {
        super();
        // TODO Auto-generated constructor stub
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Conectar con la capa de servicios
		EstudianteService estudianteService = new EstudianteServiceImpl();
		
		List<Estudiante> estudiantes = estudianteService.getEstudiantes();
		
		//El listado hay que enviarlo a la vista como atributo para que sea renderizado
		request.setAttribute("estudiantes", estudiantes);
		
		request.getRequestDispatcher("views/listadoEstudiantes.jsp").forward(request, response);
		
		
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
