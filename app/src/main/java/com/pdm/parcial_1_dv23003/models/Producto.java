package com.pdm.parcial_1_dv23003.models;

public class Producto {

    private String nombre;
    private double precio;
    private String categoria;

    private  int imagen;


    public Producto(String nombre, double precio, String categoria, int imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.imagen = imagen;
    }

    public Producto() {
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder(this.nombre);
        sb.append(" ").append(this.precio).append(" ").append(this.categoria).append(" ");
        return sb.toString();
    }
}
