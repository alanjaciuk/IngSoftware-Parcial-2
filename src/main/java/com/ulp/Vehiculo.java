package com.ulp;

import java.util.ArrayList;

public class Vehiculo {
    private String patente;
    private String modelo;
    private ArrayList<Pedido> pedidosCargados;

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public ArrayList<Pedido> getPedidosCargados() {
        return pedidosCargados;
    }

    public void setPedidosCargados(ArrayList<Pedido> pedidosCargados) {
        this.pedidosCargados = pedidosCargados;
    }

    public Vehiculo(String patente, String modelo) {
        this.patente = patente;
        this.modelo = modelo;
        this.pedidosCargados = new ArrayList<>();
    }

    public void seguirVehiculo() {
        System.out.println("Transmitiendo coordenadas Modelo: " + this.modelo + " - Patente: " + this.patente);
    }

    public void cargarPedido(Pedido p) {
        if (p != null) {
            this.pedidosCargados.add(p);
            System.out.println("Pedido Nro " + p.getNro() + " subido con éxito al vehículo " + this.modelo);
        } else {
            System.out.println("Error: No se pudo cargar el pedido");
        }
    }

    public void descargarPedido(Pedido p) {
        if (p != null && this.pedidosCargados.contains(p)) {
            this.pedidosCargados.remove(p);
            System.out.println("Pedido Nro " + p.getNro() + " descargado del vehiculo para su entrega final");
        } else {
            System.out.println("Error: El pedido no se encuentra cargado en este vehiculo");
        }
    }
}
