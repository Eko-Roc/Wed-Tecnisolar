package com.tecnisolar.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import com.tecnisolar.model.Usuario;
import com.tecnisolar.util.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void insertarUsuario(String nombre, String apellido, String cedula,
                                String telefono, String correo, String password) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/tecnisolar?useSSL=false&serverTimezone=UTC",
                    "root",
                    ""
            );

            String sql = "INSERT INTO usuario(nombre, apellido, cedula, telefono, correo, password) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setString(3, cedula);
            ps.setString(4, telefono);
            ps.setString(5, correo);
            ps.setString(6, password);

            ps.executeUpdate();

            System.out.println("✔ USUARIO GUARDADO");

            ps.close();
            conn.close();
        } catch (Exception e) {

            System.out.println("❌ ERROR COMPLETO:");
            e.printStackTrace();

        }
   
    }
    
   
    public List<Usuario> listar() {

    List<Usuario> lista = new ArrayList<>();

    String sql = "SELECT * FROM usuario";

    try (Connection con = ConexionDB.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Usuario u = new Usuario();

            u.setId(rs.getInt("id"));
            u.setNombre(rs.getString("nombre"));
            u.setApellido(rs.getString("apellido"));
            u.setCedula(rs.getString("cedula"));
            u.setTelefono(rs.getString("telefono"));
            u.setCorreo(rs.getString("correo"));
            u.setPassword(rs.getString("password"));

            lista.add(u);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
  
    public Usuario obtenerUsuarioPorId(int id) {

    Usuario u = null;

    String sql = "SELECT * FROM usuario WHERE id=?";

    try (Connection con = ConexionDB.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            u = new Usuario();

            u.setId(rs.getInt("id"));
            u.setNombre(rs.getString("nombre"));
            u.setApellido(rs.getString("apellido"));
            u.setCedula(rs.getString("cedula"));
            u.setTelefono(rs.getString("telefono"));
            u.setCorreo(rs.getString("correo"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return u;
}
    
   
   public void actualizarUsuario(int id, String nombre, String apellido,
                              String cedula, String telefono, String correo) {

    String sql = "UPDATE usuario SET nombre=?, apellido=?, cedula=?, telefono=?, correo=? WHERE id=?";

    try (Connection conn = ConexionDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nombre);
        ps.setString(2, apellido);
        ps.setString(3, cedula);
        ps.setString(4, telefono);
        ps.setString(5, correo);
        ps.setInt(6, id);

        ps.executeUpdate();

        System.out.println("✔ USUARIO ACTUALIZADO");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
   
   
   
     public void eliminarUsuario(int id) {

        String sql = "DELETE FROM usuario WHERE id=?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("✔ USUARIO ELIMINADO");

        } catch (Exception e) {
            System.out.println("❌ ERROR AL ELIMINAR");
            e.printStackTrace();
        }
    }
   
     
     
} 


