package com.concesionario.Conexion;
//conexion a la base o puente con el archivo postgresql.jar
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // Aquí pones la dirección de tu base de datos local
    // Cambia "tu_base_de_datos" por el nombre real que le pusiste en pgAdmin
    private static final String URL = "jdbc:postgresql://localhost:5432/concesionario_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234"; // La que usas para entrar a pgAdmin

    public static Connection conectar() {
        Connection conexion = null;
        try {
            // El puente intenta abrir la puerta
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            //System.out.println("¡Conexión exitosa a PostgreSQL, loco! 😎");
        } catch (SQLException e) {
            System.out.println("Chuta, hubo un error al conectar: " + e.getMessage());
        }
        return conexion;
    }
}