package com.concesionario.Dao;

import com.concesionario.Conexion.ConexionBD;

import com.concesionario.models.Auto;
import com.concesionario.models.TipoVehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutoDAO {
    //    Método que nos devuelta una lista de los autos.
    public List<Auto> listarAutos() {
        List<Auto> listaAutos = new ArrayList<>();

//      Hacemos la consulta tal cual lo haríamos en el pgAdmin
        String sql = """
                SELECT autos.id AS id_auto,
                       autos.marca AS marca_auto,
                       autos.modelo AS modelo_auto,
                       autos.anio AS anio_auto,
                       autos.precio AS precio_auto,
                       tipo_vehiculo.id AS id_tipo_vehiculo,
                       tipo_vehiculo.nombre AS tipo_vehiculo
                FROM tipo_vehiculo
                JOIN autos ON tipo_vehiculo.id = autos.id_tipo_vehiculo
                """;
//      Usamos el try catch para que java cierre cuando haya hecho la consulta o haya algun error.
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

//      Recorremos el resultado fila por fila
            while (rs.next()) {
                int id = rs.getInt("id_auto");
                String marca = rs.getString("marca_auto");
                String modelo = rs.getString("modelo_auto");
                int anio = rs.getInt("anio_auto");
                double precio = rs.getDouble("precio_auto");
                int idTipoVehiuclo = rs.getInt("id_tipo_vehiculo");
                String nombreTipo = rs.getString("tipo_vehiculo");
                TipoVehiculo tipoVehiculo = new TipoVehiculo(idTipoVehiuclo, nombreTipo);
//          Creamos el objeto pasandole los variables al constructor
                Auto auto = new Auto(id, marca, modelo, anio, precio, tipoVehiculo);
//          Metemos el objeto molde a nuestra lita autos;
                listaAutos.add(auto);

            }

        } catch (SQLException e) {
            System.out.println("Error al listar tipos de vehículo: " + e.getMessage());
        }
        return listaAutos;
    }

    //  Método para consultar autos específicos.
    public Auto obtenerAutoPorId(int idBuscarAuto) {
//      Consulta sql para traer un auto en espeficido
        String sql = """
                SELECT autos.id AS id_auto,
                       autos.marca AS marca_auto,
                       autos.modelo AS modelo_auto,
                       autos.anio AS anio_auto,
                       autos.precio AS precio_auto,
                       tipo_vehiculo.id AS id_tipo_vehiculo,
                       tipo_vehiculo.nombre AS nombre_tipo_vehiculo
                FROM tipo_vehiculo
                INNER JOIN autos ON tipo_vehiculo.id = autos.id_tipo_vehiculo
                WHERE autos.id = ?
                """;
//      Usamos el try catch para que java cierre cuando haya hecho la consulta o haya algun error.
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
//          paramos la unica marca ? de nuestra consulta en este caso el id
            ps.setInt(1, idBuscarAuto);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TipoVehiculo tipo = new TipoVehiculo(rs.getInt("id_tipo_vehiculo"), rs.getString("nombre_tipo_vehiculo"));

                    // Armas y retornas el auto encontrado
                    return new Auto(
                            rs.getInt("id_auto"),
                            rs.getString("marca_auto"),
                            rs.getString("modelo_auto"),
                            rs.getInt("anio_auto"),
                            rs.getDouble("precio_auto"),
                            tipo
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar auto: " + e.getMessage());
        }
        return null;
    }

    //  Método para ingresar o crear más autos:
    public void AgregarAuto(Auto auto) {
        String sql = """
                INSERT INTO autos (marca, modelo, anio, precio, id_tipo_vehiculo)
                VALUES (?, ?, ?, ?, ?)
                """;
        //      Usamos el try catch para que java cierre cuando haya hecho la consulta o haya algun error.
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);) {
            //Aquí le pasamos los datos del auto al SQL (El escudo de ciberseguridad)
            // El primer '?' es la marca (un String)
            ps.setString(1, auto.getMarca());

            // El segundo '?' es el modelo (un String)
            ps.setString(2, auto.getModelo());

            // El tercero '?' es el año (un int)
            ps.setInt(3, auto.getAnio());

            // El cuarto '?' es el precio (un double)
            ps.setDouble(4, auto.getPrecio());

            // El quinto '?' es el ID del tipo de vehículo (un int)
            // Ojo aquí: como el auto tiene adentro un objeto TipoVehiculo, entramos a él para sacar su ID
            ps.setInt(5, auto.getTipo().getId());
            //Ejecutamos la orden
            ps.executeUpdate();
            System.out.println("¡Auto guardado con éxito en la base de datos, loco!");

        } catch (SQLException e) {
            System.out.println("Error al ingresar nuevo auto: " + e.getMessage());
        }

    }

    //    Método para actualizar un auto.
    public void actualizarAuto(Auto auto) {
//      Consulta SQL para actualizar el auto.
        String sql = """
                UPDATE autos
                SET marca = ?, modelo = ?, anio = ?, precio = ?, id_tipo_vehiculo = ?
                where id = ?
                """;
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
//      Pasamos los datos con mediante el ps  en el orden exacto de los signos de interrogación.
            ps.setString(1, auto.getMarca());
            ps.setString(2, auto.getModelo());
            ps.setInt(3, auto.getAnio());
            ps.setDouble(4, auto.getPrecio());
            ps.setInt(5, auto.getTipo().getId());
//      Este último valor es para el id del where.
            ps.setInt(6, auto.getId());

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("¡Auto actualizado con éxito en la base de datos, bro!");
            } else {
                System.out.println("No se encontró ningún auto con el ID: " + auto.getId());
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar el auto: " + e.getMessage());
        }
    }

    //    Método para eliminar los autos.
    public void eliminarAuto(int id) {
//        Consulta SQL que va eliminar un registro en la base de datos mediante el id.
        String sql = "DELETE FROM autos WHERE id= ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

//          Recordar usamos el executeUpdate() para modificar y eliminar y el executeQuery() para leer datos este lo usamos en el método de mostrar autos
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("¡Auto Eliminado con éxito en la base de datos, bro!");
            } else {
                System.out.println("No se encontró ningún auto con el ID: " + id);
            }


        } catch (SQLException e) {
            System.out.println("Error al eliminar el auto: " + e.getMessage());
        }
    }
}
