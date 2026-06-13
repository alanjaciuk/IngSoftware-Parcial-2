package com.ulp;

public class RenglonCaja {
    private int cantidad;
    private double subtotal;
    private Producto producto;

    public RenglonCaja(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.subtotal = cantidad * producto.getPrecioVenta();
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;

        if (this.producto != null) {
            this.subtotal = cantidad * this.producto.getPrecioVenta();
        }
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
        if (producto != null) {
            this.subtotal = this.cantidad * producto.getPrecioVenta();
        }
    }

}
