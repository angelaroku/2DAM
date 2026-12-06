package RA2_hilos;

public class Fichero {
    private String nombre;

    public Fichero(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Fichero [nombre=" + nombre + "]";
    }
}