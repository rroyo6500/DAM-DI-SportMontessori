package net.rroyo.sportmontessori.model;

import net.rroyo.sportmontessori.enums.CuotaTypes;

public class Socio {

    private final int id;
    private String nombre;
    private String apellidos;
    private String telefono;
    private int edad;
    private CuotaTypes cuotaType;

    public Socio(int id, String nombre, String apellidos, String telefono, int edad, CuotaTypes cuotaType) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.edad = edad;
        this.cuotaType = cuotaType;
    }

    public void update(String nombre, String apellidos, String telefono, int edad, CuotaTypes cuotaType) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.edad = edad;
        this.cuotaType = cuotaType;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getEdad() {
        return edad;
    }

    public CuotaTypes getCuotaType() {
        return cuotaType;
    }

    @Override
    public String toString() {
        return nombre + ' ' + apellidos;
    }
}
