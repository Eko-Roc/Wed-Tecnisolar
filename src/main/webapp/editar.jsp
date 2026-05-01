<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.tecnisolar.model.Usuario"%>

<%
    Usuario u = (Usuario) request.getAttribute("usuario");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Usuario</title>
</head>
<body>

<h1>Editar Usuario</h1>

<form action="actualizarUsuario" method="post">

    <input type="hidden" name="id" value="<%= u.getId() %>">

    Nombre:
    <input type="text" name="nombre" value="<%= u.getNombre() %>"><br><br>

    Apellido:
    <input type="text" name="apellido" value="<%= u.getApellido() %>"><br><br>

    Cedula:
    <input type="text" name="cedula" value="<%= u.getCedula() %>"><br><br>

    Telefono:
    <input type="text" name="telefono" value="<%= u.getTelefono() %>"><br><br>

    Correo:
    <input type="text" name="correo" value="<%= u.getCorreo() %>"><br><br>

    <button type="submit">Actualizar</button>

</form>

</body>
</html>