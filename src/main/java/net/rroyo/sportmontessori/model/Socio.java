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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCuotaType(CuotaTypes cuotaType) {
        this.cuotaType = cuotaType;
    }

    public Object[] toArray() {
        Object[] o = new Object[6];
        o[0] = id;
        o[1] = nombre;
        o[2] = apellidos;
        o[3] = telefono;
        o[4] = edad;
        o[5] = cuotaType;
        return o;
    }


    @Override
    public String toString() {
        return nombre + ' ' + apellidos;
    }
}
