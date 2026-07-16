package com.concesionario.models;

import com.concesionario.Interfaces.Persistente;

public class Auto implements Persistente {
    private int id;
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    private TipoVehiculo tipo;

    //  constructor para crear un auto con estos datos
    public Auto(int id, String marca, String modelo, int anio, double precio, TipoVehiculo tipo) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.tipo = tipo;
    }


    // creamos sus respectivos getters y setter para modificar o mostrar los datos

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public void setTipo(TipoVehiculo tipo) {
        this.tipo = tipo;
    }

    //  cumplimos con el contraTo de la interface PERSISTENTE
    @Override
    public String convertirALineaTexto() {
        return marca + "," + modelo + "," + anio + "," + precio;
    }

//  método para mostrar la informacion

    public void mostrarInfo(int index) {
        System.out.printf("[%d] %s %s | Año: %d | Precio: %.2f\n", index, marca, modelo, anio, precio);
    }
}
