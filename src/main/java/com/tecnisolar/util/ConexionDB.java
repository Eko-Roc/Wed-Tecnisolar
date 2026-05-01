package com.tecnisolar.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {

    private static final String URL =
            "jdbc:mysql://localhost:3307/tecnisolar?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {
            System.out.println("❌ ERROR DE CONEXIÓN");
            e.printStackTrace();
        }

        return conn;
    }
    
    
    
    
    
    
}