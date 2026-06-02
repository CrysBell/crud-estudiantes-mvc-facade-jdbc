<%@page import="com.example.models.Estudiante"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listado Estudiantes</title>
<style>

    body{
        font-family: Arial, sans-serif;
        background-color: #f4f6f9;
        margin: 0;
        padding: 30px;
    }

    h1{
        text-align: center;
        color: #2c3e50;
        margin-bottom: 30px;
    }

    table{
        width: 100%;
        border-collapse: collapse;
        background-color: white;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        border-radius: 10px;
        overflow: hidden;
    }

    thead{
        background-color: #3498db;
        color: white;
    }

    th{
        padding: 15px;
        text-align: left;
        font-size: 15px;
    }

    td{
        padding: 12px 15px;
        border-bottom: 1px solid #ddd;
    }

    tbody tr:nth-child(even){
        background-color: #f9f9f9;
    }

    tbody tr:hover{
        background-color: #eaf4ff;
        transition: 0.3s;
    }
    a{
        display: inline-block;
        margin-bottom: 20px;
        padding: 10px 20px;
        background-color: #3498db;
        color: white;
        text-decoration: none;
        border-radius: 5px;
    }
    div{
        margin-bottom: 20px;
    }
    

</style>
</head>
<body>
	<%
	List<Estudiante> estudiantes = (List<Estudiante>) request.getAttribute("estudiantes");
	%>
	<h1>Listado de Estudiantes</h1>
	
	<div>
		<a href="AltaController" title="Muestra el formulario de alta/modificación de estudiante" >Alta de Estudiante</a>
	</div>
	
	<table>
		<thead>
		    <tr>
                <th>Nombre</th>
                <th>Primer Apellido</th>
                <th>Segundo Apellido</th>
                <th>Genero</th>
                <th>Total Asignaturas</th>
                <th>Fecha Nacimiento</th>
                <th>Beca Concedida</th>
                <th>Fecha Alta</th>
                <th>Facultad ID</th>

            </tr>
		
		</thead>
		<tbody>
		<%
if(estudiantes == null){
    out.println("La lista de estudiantes es NULL");
}else{
    out.println("Total estudiantes: " + estudiantes.size());
}
%>
			<%
			for (Estudiante estudiante : estudiantes) {
			%>
				<tr>
                    <td><%= estudiante.nombre() %></td>
                    <td><%= estudiante.primerApellido() %></td>
                    <td><%= estudiante.segundoApellido() %></td>
                    <td><%= estudiante.genero() %></td>
                    <td><%= estudiante.totalAsignaturas() %></td>
                    <td><%= estudiante.fechaNacimiento() %> </td>
                    <td><%= estudiante.becaConcedida() %> </td>
                    <td><%= estudiante.fechaAlta() %> </td>
                    <td><%= estudiante.facultadId() %></td>
                    

                </tr>
               <%
			 }
			%>
		</tbody>
	</table>
</body>
</html>