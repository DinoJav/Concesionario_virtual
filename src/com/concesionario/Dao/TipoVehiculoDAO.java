package com.concesionario.Dao;

import com.concesionario.Conexion.ConexionBD; // Ojo a las mayúsculas de tus carpetas

import com.concesionario.Dao.TipoVehiculoDAO;

import com.concesionario.models.TipoVehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoVehiculoDAO {

    // Este método devuelve una lista con todos los tipos
    public List<TipoVehiculo> listarTipos() {
        List<TipoVehiculo> lista = new ArrayList<>();

        // 1. Escribimos el SQL tal cual lo harías en pgAdmin
        String sql = "SELECT id, nombre FROM tipo_vehiculo";

        // Usamos try-with-resources para que Java cierre la conexión solita al terminar
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // 2. Recorremos el resultado fila por fila
            while (rs.next()) {
                // 1. Jalas los datos directo de las columnas de la BD
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");

                // 2. Creas el objeto YA LLENO pasándole las variables al constructor
                TipoVehiculo tipo = new TipoVehiculo(id, nombre); // Jala el texto de la columna 'nombre'

                // Metemos el molde lleno a nuestra lista
                lista.add(tipo);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar tipos de vehículo: " + e.getMessage());
        }

        return lista; // Devolvemos la lista llena de objetos
    }
}