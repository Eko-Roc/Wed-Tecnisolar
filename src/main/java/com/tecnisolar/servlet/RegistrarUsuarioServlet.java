package com.tecnisolar.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.tecnisolar.dao.UsuarioDAO;

@WebServlet("/RegistrarUsuarioServlet")
public class RegistrarUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String nombre = (String) session.getAttribute("nombre");
        String apellido = (String) session.getAttribute("apellido");
        String cedula = (String) session.getAttribute("cedula");
        String telefono = (String) session.getAttribute("telefono");

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        if (nombre == null || cedula == null || correo == null) {
            response.getWriter().println("❌ Datos incompletos en sesión");
            return;
        }
        
    System.out.println("🔥 Entró al servlet FINAL");
    System.out.println("Datos: " + nombre + " - " + correo);
    
        UsuarioDAO dao = new UsuarioDAO();
        dao.insertarUsuario(nombre, apellido, cedula, telefono, correo, password);

        session.invalidate();

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h1>Registro exitoso</h1>");
    }
}