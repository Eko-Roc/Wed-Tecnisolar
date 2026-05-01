package com.tecnisolar.servlet;

import com.tecnisolar.dao.UsuarioDAO;
import com.tecnisolar.model.Usuario;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/listarUsuarios")
public class ListarUsuariosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        UsuarioDAO dao = new UsuarioDAO();

        List<Usuario> lista = dao.listar();

        request.setAttribute("usuarios", lista);

        request.getRequestDispatcher("listar.jsp").forward(request, response);
    }
}
