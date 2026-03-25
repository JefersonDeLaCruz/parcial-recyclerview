package com.pdm.parcial_1_dv23003.models;

public class Venta {

    private Producto producto;

    private int cantidad;
     private double subTotal;

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public Venta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.subTotal = producto.getPrecio() * cantidad;
    }

    public Venta() {
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }


    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder(this.producto.toString());
        sb.append(" Cantidad: ").append(this.cantidad).append(" Subtotal: $").append(this.subTotal);
        return sb.toString();
    }


}
