<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listado de estudiantes</title>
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
</style>
</head>
<body>
	<h1>Bienvenido a la aplicación de gestión de estudiantes</h1>
   
    <div>
   	 <%
   	 //ACTUALIZAR Y ELIMINAR EL MAINCONTROLLER Y TRAER DESDE LA CAPA SERVICIOS, 
	response.sendRedirect("MainController");
	%>	
    </div>
    
   
    
</body>
</html>