package com.tecnisolar.servlet;

import com.tecnisolar.dao.UsuarioDAO;
import com.tecnisolar.model.Usuario;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/editarUsuario")
public class EditarUsuarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = dao.obtenerUsuarioPorId(id);

        request.setAttribute("usuario", usuario);

        request.getRequestDispatcher("editar.jsp").forward(request, response);
    }
}