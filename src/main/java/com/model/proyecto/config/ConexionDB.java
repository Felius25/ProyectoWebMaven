/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model.proyecto.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL_DB = "jdbc:mysql://localhost:3306/modulo_sena_db?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO_DB = "root";
    private static final String CLAVE_DB = "";

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver JDBC de MySQL en el proyecto.", e);
        }
        return DriverManager.getConnection(URL_DB, USUARIO_DB, CLAVE_DB);
    }
}
