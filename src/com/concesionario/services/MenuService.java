package com.concesionario.services;
//importamos la librería InputMismatchException para manejar los errores si un usuario ingresa algo diferente a las opciones.

import java.util.InputMismatchException;
//importamos el SCANNER para crear un menu interactivo en la terminal.
import java.util.Scanner;

public class MenuService {
    //  Instanciamos el Scanner para que el usuario pueda ingresar datos y el servicio de autos para ejecutar sus métodos;
    private Scanner tecladoMenu = new Scanner(System.in);
    private AutoService autoService = new AutoService();
    private TipoVehiculoService tipoVehiculoService = new TipoVehiculoService();

    //  Método para mostrar el menu principal
    public void mostrarMenuPrincipal() {
        int opcion = 0;
        while (opcion != 5) {
            System.out.println("\n=== 🛠️ MENÚ SISTEMA DE AUTOS EN STOCK ===");
            System.out.println("1. Consultas y reportes");
            System.out.println("2. Agregar nuevo auto");
            System.out.println("3. Modificar auto existente");
            System.out.println("4. Eliminar auto");
            System.out.println("5. Salir del sistema");
            try {
                System.out.print("Seleccione una opción: ");
                opcion = tecladoMenu.nextInt();
                tecladoMenu.nextLine();

                switch (opcion) {
                    case 1:
                        menuConsultas();
                        break;
                    case 2:
                        autoService.agregarAuto();
                        break;
                    case 3:
                        autoService.actualizarAuto();
                        break;
                    case 4:
                        autoService.eliminarAuto();
                        break;
                    case 5:
                        System.out.println("Saliendo... ¡Buen viaje, loco!");
                        break;
                    default:
                        System.out.println("❌ Opción no válida,fFjate bien.");
                }

            } catch (InputMismatchException e) {
                System.out.println("\n❌ ¡ERROR, MI LOCO! Debes ingresar un número válido, no letras.");
                tecladoMenu.nextLine();
            }
        }

    }

    //  Método para mostrar el sub menu
    private void menuConsultas() {
        int opcionSub = 0;
        while (opcionSub != 3) {
            System.out.println("\n--- 📊 SUBMENÚ DE CONSULTAS ---");
            System.out.println("1. Ver Autos en Stock");
            System.out.println("2. Ver Tipos de Vehículos");
            System.out.println("3. Volver al Menú Principal");
            System.out.print("Elija una opción: ");

            try {
                opcionSub = tecladoMenu.nextInt();
                tecladoMenu.nextLine(); // Limpieza de buffer

                switch (opcionSub) {
                    case 1:
                        autoService.mostrarAutos();
                        break;
                    case 2:
                        System.out.println("NUEVO APARTADO");
                        tipoVehiculoService.mostrarTipoVechivulos();

                        break;
                    case 3:
                        System.out.println("Regresando...");
                        break;
                    default:
                        System.out.println("❌ Opción no válida. Fijate bien");
                }

            } catch (InputMismatchException e) {
                System.out.println("\n❌ ¡ERROR, MI LOCO! Debes ingresar un número válido, no letras.");
                tecladoMenu.nextLine();
            }
        }
    }
}
