
package com.tecnisolar.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/PasoCedula")
public class PasoCedula extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cedula = request.getParameter("cedula");
        String telefono = request.getParameter("telefono");

        HttpSession session = request.getSession();
        session.setAttribute("cedula", cedula);
        session.setAttribute("telefono", telefono);

        response.sendRedirect("correo.html");
    }
}
