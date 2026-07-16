package com.concesionario.services;

import com.concesionario.Dao.TipoVehiculoDAO;
import com.concesionario.models.TipoVehiculo;

import java.util.List;

public class TipoVehiculoService {
//    Instacias para usar los métodos de otros archivos
    private TipoVehiculoDAO tipoVehiculoDAO = new TipoVehiculoDAO();
//    Método para mostrar los tipos de vehículos que existen en la base de datos.
    public void mostrarTipoVechivulos(){
        System.out.println("\n--- 🔍 CARGANDO TIPOS DE VEHICULOS DESDE LA BASE DE DATOS) ---");
        List<TipoVehiculo> tipoVehiculos = tipoVehiculoDAO.listarTipos();

        System.out.println("\n--- TIPOS DE VEHÍCULOS REGISTRADOS ---");
        for(TipoVehiculo tipoVehiculo : tipoVehiculos){
            System.out.printf("ID TIPO VEHICULO: %-10d | NOMBRE: %-10s%n", tipoVehiculo.getId(), tipoVehiculo.getNombre());
        }
    }
}
