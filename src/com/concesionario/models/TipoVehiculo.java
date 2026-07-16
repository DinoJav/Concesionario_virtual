package com.concesionario.models;

public class TipoVehiculo {
    private int id;
    private String nombre;

    //  constrcutor
    public TipoVehiculo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    //  getters de la clase
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    // setters de la clase.
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
