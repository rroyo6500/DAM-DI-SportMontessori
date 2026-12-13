package net.rroyo.sportmontessori.model;

public class Actividad {

    private final String nombre;
    private final int aforoMaximo;

    public Actividad(String nombre, int aforoMaximo) {
        this.nombre = nombre;
        this.aforoMaximo = aforoMaximo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAforoMaximo() {
        return aforoMaximo;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
