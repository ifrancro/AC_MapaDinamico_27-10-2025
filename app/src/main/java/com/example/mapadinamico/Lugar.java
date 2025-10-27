package com.example.mapadinamico;

public class Lugar {
    private String nombre;
    private String direccion;
    private double lat;
    private double lon;

    public Lugar(String nombre, String direccion, double lat, double lon) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.lat = lat;
        this.lon = lon;
    }

    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public double getLat() { return lat; }
    public double getLon() { return lon; }
}

