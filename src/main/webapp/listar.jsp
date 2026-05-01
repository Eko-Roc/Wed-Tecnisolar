<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.tecnisolar.model.Usuario"%>

<!DOCTYPE html>
<html>
<head>
    <style>

body{
    font-family: Arial, sans-serif;
    background-color: #f4f4f4;
    padding: 30px;
}

h1{
    color: #333;
    text-align: center;
}

table{
    width: 100%;
    border-collapse: collapse;
    background: white;
}

th{
    background-color: #0b7dda;
    color: white;
    padding: 12px;
}

td{
    padding: 10px;
    border-bottom: 1px solid #ccc;
    text-align: center;
}

tr:hover{
    background-color: #f1f1f1;
}

a{
    text-decoration: none;
    color: #0b7dda;
    font-weight: bold;
}

a:hover{
    color: #084d85;
}

.btn-editar{
    background-color: #28a745;
    color: white;
    padding: 6px 12px;
    border-radius: 5px;
}

.btn-editar:hover{
    background-color: #1e7e34;
}

.btn-eliminar{
    background-color: #dc3545;
    color: white;
    padding: 6px 12px;
    border-radius: 5px;
}

.btn-eliminar:hover{
    background-color: #a71d2a;
}

</style>
    <meta charset="UTF-8">
    <title>Lista de Usuarios</title>
</head>
<body>

    <h1>Usuarios Registrados</h1>

    <table border="1">

        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Apellido</th>
            <th>Cédula</th>
            <th>Teléfono</th>
            <th>Correo</th>
            <th>Acciones</th>
        </tr>

        <%
            List<Usuario> usuarios =
                    (List<Usuario>) request.getAttribute("usuarios");

            if (usuarios != null) {

                for (Usuario u : usuarios) {
        %>

        <tr>
            <td><%= u.getId() %></td>
            <td><%= u.getNombre() %></td>
            <td><%= u.getApellido() %></td>
            <td><%= u.getCedula() %></td>
            <td><%= u.getTelefono() %></td>
            <td><%= u.getCorreo() %></td>
            <td>
 <a class="btn-editar"
   href="editarUsuario?id=<%= u.getId() %>">
    Editar
</a>
        <br><br>

<a class="btn-eliminar"
   href="editarUsuario?id=<%= u.getId() %>">
    Editar
</a>
        
</td>
        </tr>

        <%
                }
            }
        %>

    </table>

</body>
</html>