package net.rroyo.sportmontessori.model;

public class Reserva {

    private final int id;
    private final Socio socio;
    private final Actividad actividad;
    private final String dia;
    private final int plazas;

    public Reserva(int id, Socio socio, Actividad actividad, String dia, int plazas) {
        this.id = id;
        this.socio = socio;
        this.actividad = actividad;
        this.dia = dia;
        this.plazas = plazas;
    }

    public int getId() {
        return id;
    }

    public Socio getSocio() {
        return socio;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public String getDia() {
        return dia;
    }

    public int getPlazas() {
        return plazas;
    }

}
