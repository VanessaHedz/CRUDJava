<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page import="java.util.*" %>
<%@ page import="Models.Pelicula" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CRUDJava</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>
    <%
        List<Pelicula> peliculas = (List<Pelicula>) request.getAttribute("peliculas");     
    %>

    <div style="margin-top:30px;" class="container">
    
        <div class="row">
            <h1>BIENVENIDO AL CRUD DE PELÍCULAS EN JAVA</h1>
        </div>

        <div style="margin-top:30px; margin-bottom:30px; margin-right:30px; justify-content: end;" class="row">
            <button id="btnAdd" style="width:100px" class="btn btn-primary"><i class="fa-solid fa-plus"></i></button>
        </div>

        <div class="row">
            <table class="table text-center">
                <thead>
                    <tr>
                        <th>No.</th>
                        <th>Título</th>
                        <th>Año</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                
                <thbody>

                    <c:forEach var="pelicula" items="${peliculas}" varStatus="status">
                        <tr>
                            <td> ${status.index + 1} </td>
                            <td> ${pelicula.titulo} </td>
                            <td> ${pelicula.anio} </td>
                            <td>
                                <button class="btn btn-success btnAction" data-id=${pelicula.id} data-action="read"><i class="fa-solid fa-eye"></i></button> 
                                <button class="btn btn-primary btnAction" data-id=${pelicula.id} data-action="edit"><i class="fa-solid fa-pen"></i></button>
                                <button class="btn btn-danger btnAction" data-id=${pelicula.id} data-action="delete"><i class="fa-solid fa-trash"></i></button>
                            </td>
                        </tr>
                    </c:forEach>
                
                </thbody>

                

            </table>
        </div>

    </div>

    
    <%@ include file="modals.jsp" %>
    <script src="js/jquery-3.7.1.min.js"></script>
    <script src="js/script.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>    
    <script src="https://kit.fontawesome.com/1ba023f67a.js" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>