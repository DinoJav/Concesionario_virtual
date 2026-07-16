package com.concesionario.services;

import java.util.Scanner;
import java.util.List;

import com.concesionario.Dao.AutoDAO;

import com.concesionario.models.Auto;
import com.concesionario.models.TipoVehiculo;

public class AutoService {
    //    Iniciamos el DAO para conectarnos al postgresql y crear más autos.
    private AutoDAO autoDAO = new AutoDAO();
    private Scanner teclado = new Scanner(System.in);

    //  Método para mostrar todos los autos que hay en la base de datos.
    public void mostrarAutos() {
        System.out.println("\n--- 🔍 CARGANDO AUTOS DESDE LA BASE DE DATOS) ---");
        List<Auto> listaAutos = autoDAO.listarAutos();

        System.out.println("\n--- TIPOS DE VEHÍCULOS REGISTRADOS ---");
        for (Auto a : listaAutos) {
            System.out.printf("ID AUTO: %-10d | MARCA: %-10s | MODELO: %-15s | AÑO: %-10s | PRECIO: %-10.2f | TIPO VEHICULO: %-10s%n", a.getId(), a.getMarca(), a.getModelo(), a.getAnio(), a.getPrecio(), a.getTipo().getNombre());
        }
    }

    //  Método para agregar un nuevo Auto
    public void agregarAuto() {
        System.out.println("\n--- FORMULARIO PARA AGREGAR AUTOS) ---");
//      Creamos un variable para comporbar si los datos estan bien
        boolean todoOK = true;

//      Pedimos los datos al usuario para registrar un auto.
//      🛡️ Validación de marca
        System.out.println("Marca del Auto:");
        String marca = teclado.nextLine();
//      usamos el if para comprobar si el usuario coloco espacio o mando un dato vacío.
        if (marca.trim().isEmpty()){
            System.out.println("❌ Error: La marca no puede quedar vacía.");
            todoOK = false;
        }

//      🛡️ Validación de modelo
        String modelo="";
        if (todoOK){
            System.out.println("Modelo del Auto:");
             modelo = teclado.nextLine();
            if(modelo.trim().isEmpty()){
                System.out.println("❌ Error: El modelo no puede quedar vacía.");
                todoOK = false;
            }
        }

//      🛡️ Validación del año
        int anio = 0;
        if (todoOK){
            try {
                System.out.println("Año del Auto (1900 - 2027):");
//              Convertimos el dato ingreaso por el usuario de tipo string a Integer.
                anio =  Integer.parseInt(teclado.nextLine());
                if (anio<1900 || anio>2027) {
                    System.out.println("❌ Error: Año fuera de rango lógico (1900 - 2027).");
                    todoOK = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Debe ingresar un número entero para el año.");
                todoOK = false;
            }
        }

//      🛡️ Validación del Precio
        double precio = 0.0;
        if (todoOK){
            try {
                System.out.println("Precio del Auto (ej: 12500.50):");
                precio = Double.parseDouble(teclado.nextLine());
                if (precio <= 0) {
                    System.out.println("❌ Error: El precio debe ser mayor a 0.");
                    todoOK = false;
                }
                if (precio <= 0) {
                    System.out.println("❌ Error: El precio debe ser mayor a 0.");
                    todoOK = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Ingrese un precio decimal válido (ej: 12500.50).");
                todoOK = false;
            }
        }

//      🛡️Validación del tipo de vehículo.
        int tipo_vehiculo = 0;
        if (todoOK){
            try{
                System.out.println("Tipo del Auto:");
                System.out.println("1.SUV \n 2.Camioneta \n 3.Hatchback");
                tipo_vehiculo = Integer.parseInt(teclado.nextLine());

                if (tipo_vehiculo < 1 || tipo_vehiculo > 3) {
                    System.out.println("❌ Error: Opción de tipo inválida (Elija 1, 2 o 3).");
                    todoOK = false;
                }

            }catch(NumberFormatException e){
                System.out.println("❌ Error: Debe ingresar un número entero.");
                todoOK = false;
            }
        }

//      Si pasa todos los filtros de validación creamos el auto
        if (todoOK){
            TipoVehiculo tipoVehiculo = new TipoVehiculo(tipo_vehiculo, "");
            Auto nuevoAuto = new Auto(0, marca, modelo, anio, precio, tipoVehiculo);
            System.out.println("Intentando guardar el auto... espere");
            autoDAO.AgregarAuto(nuevoAuto);
            System.out.println("Auto guardado exitosamente");
        }else{
            System.out.println("⚠️ Registro cancelado debido a datos incorrectos. Intente de nuevo.");
        }
    }

    //  Método para actualizar un auto existente de la base de datos.
    public void actualizarAuto() {
        System.out.println("\n--- FORMULARIO ACTUALIZAR AUTO) ---");
//      Solicitamos el id del auto al usuario para buscar, actualizar y lo guardamos en una variable id.
        int id = 0;

//      Comprobamos si es un se ingreso un número entero
        try {
            System.out.println("ID del Auto para actualizar:");
            id = Integer.parseInt(teclado.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: El ID debe ser un número entero.");
            return;
        }

//      Buscamos si existe el auto en la base de datos
        Auto autoExiste = autoDAO.obtenerAutoPorId(id);

        if (autoExiste == null) {
            System.out.println("❌ El auto con ID " + id + " no existe en la base de datos.");
            System.out.println("Consulte los autos existente e inténtelo nuevamente");
            return; // Frenamos el método aquí para que no pida los datos para actualizar.
        }

//      Si existe el auto, le mostramos lo que hay guardado actualmente
        System.out.println("\n--- DATOS ACTUALES DEL AUTO ---");
        System.out.printf("Marca: %s | Modelo: %s | Año: %d | Precio: %.2f | Tipo: %s%n",
                autoExiste.getMarca(), autoExiste.getModelo(), autoExiste.getAnio(), autoExiste.getPrecio(), autoExiste.getTipo().getNombre());

        boolean todoOK = true;

//      Pedimos los datos al usuario para actualizar el auto.
        System.out.println("Nueva Marca del Auto:");
        String marca = teclado.nextLine();
        if (marca.trim().isEmpty()) {
            System.out.println("❌ Error: La marca no puede quedar vacía.");
            todoOK = false;
        }

        String modelo = "";
        if (todoOK) {
            System.out.println("Nuevo Modelo del Auto:");
            modelo = teclado.nextLine();
            if (modelo.trim().isEmpty()) {
                System.out.println("❌ Error: El modelo no puede quedar vacío.");
                todoOK = false;
            }
        }

        int anio = 0;
        if (todoOK) {
            try {
                System.out.println("Nuevo Año del Auto:");
                anio = Integer.parseInt(teclado.nextLine());
                if (anio < 1900 || anio > 2027) {
                    System.out.println("❌ Error: Año fuera de rango (1900 - 2027).");
                    todoOK = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: El año debe ser un número entero.");
                todoOK = false;
            }
        }

        double precio = 0.0;
        if (todoOK) {
            try {
                System.out.println("Nuevo Precio del Auto:");
                precio = Double.parseDouble(teclado.nextLine());
                if (precio <= 0) {
                    System.out.println("❌ Error: El precio debe ser mayor a 0.");
                    todoOK = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: El precio debe ser un número decimal válido.");
                todoOK = false;
            }
        }

        int tipo_vehiculo = 0;
        if (todoOK) {
            try {
                System.out.println("Nuevo Tipo del Auto:");
                System.out.println("1. SUV \n2. Camioneta \n3. Hatchback");
                tipo_vehiculo = Integer.parseInt(teclado.nextLine());
                if (tipo_vehiculo < 1 || tipo_vehiculo > 3) {
                    System.out.println("❌ Error: Opción de tipo inválida.");
                    todoOK = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Debe ingresar un número entero.");
                todoOK = false;
            }
        }

        if (todoOK) {
            TipoVehiculo tipoVehiculo = new TipoVehiculo(tipo_vehiculo, "");
            Auto autoActualizado = new Auto(id, marca, modelo, anio, precio, tipoVehiculo);
            autoDAO.actualizarAuto(autoActualizado);
            System.out.println("✅ Auto actualizado exitosamente.");
        } else {
            System.out.println("⚠️ Actualización cancelada por datos inválidos.");
        }

    }

    //  Método para eliminar un auto de la base de datos
    public void eliminarAuto() {
        System.out.println("\n--- ¡ADVERTENCIA! ELIMINACIÓN DE AUTO) ---");
        int id = 0;
        try {
            System.out.println("Ingrese la identificación (ID) del auto que va a borrar:");
            id = Integer.parseInt(teclado.nextLine());
        }catch (NumberFormatException e){
            System.out.println("❌ Error: El ID debe ser un número entero.");
            return;
        }

        // Verificamos si existe antes de preguntar para no trabajar en vano
        Auto autoExiste = autoDAO.obtenerAutoPorId(id);
        if (autoExiste == null) {
            System.out.println("❌ El auto con ID " + id + " no existe.");
            return;
        }

        // Pregunta de seguridad
        System.out.printf("¿Está seguro de eliminar el auto: %s %s? (S/N): ", autoExiste.getMarca(), autoExiste.getModelo());
        String confirmacion = teclado.nextLine();

        if (confirmacion.equalsIgnoreCase("S")) {
            System.out.println("Intentando eliminar auto...");
            autoDAO.eliminarAuto(id);
            System.out.println("✅ Auto eliminado exitosamente.");
        } else {
            System.out.println("❌ Eliminación cancelada por el usuario.");
        }
    }

}