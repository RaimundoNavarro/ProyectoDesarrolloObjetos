package com.example.fotolumen.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {
    private static final String URL =
            "jdbc:mysql://localhost:3306/fotolumen";

    private static final String USUARIO =
            "fotolumen_app";

    private static final String clave =
            "duoc2026";

    public static Connection abrir() throws SQLException{


        return DriverManager.getConnection(
                URL, USUARIO, clave);

    }
}
