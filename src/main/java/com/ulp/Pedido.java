package com.ulp;

import java.util.ArrayList;
import java.util.Date;

public class Pedido {
    private int nro;
    private Date fechaIngreso;
    private Date fechaEntrega;
    private Date fechaPago;
    private int cantidadCajas;
    private String domicilio;
    private String qr;
    private double importe;
    private String estadoPago;
    private Revendedora revendedora;
    private Campana campana;
    private ArrayList<CajaPedido> cajas;

    public int getNro() {
        return nro;
    }

    public void setNro(int nro) {
        this.nro = nro;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public int getCantidadCajas() {
        return cantidadCajas;
    }

    public void setCantidadCajas(int cantidadCajas) {
        this.cantidadCajas = cantidadCajas;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getQr() {
        return qr;
    }

    public void setQr(String qr) {
        this.qr = qr;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    public Revendedora getRevendedora() {
        return revendedora;
    }

    public void setRevendedora(Revendedora revendedora) {
        this.revendedora = revendedora;
    }

    public Campana getCampana() {
        return campana;
    }

    public void setCampana(Campana campana) {
        this.campana = campana;
    }

    public ArrayList<CajaPedido> getCajas() {
        return cajas;
    }

    public void setCajas(ArrayList<CajaPedido> cajas) {
        this.cajas = cajas;
    }

    public Pedido(int nro,
            Date fechaIngreso,
            Date fechaEntrega,
            Date fechaPago,
            int cantidadCajas,
            String domicilio,
            String qr,
            double importe,
            String estadoPago,
            Revendedora revendedora,
            Campana campana,
            ArrayList<CajaPedido> cajas) {
        this.nro = nro;
        this.fechaIngreso = fechaIngreso;
        this.fechaEntrega = fechaEntrega;
        this.fechaPago = fechaPago;
        this.cantidadCajas = cantidadCajas;
        this.domicilio = domicilio;
        this.qr = qr;
        this.importe = importe;
        this.estadoPago = estadoPago;
        this.revendedora = revendedora;
        this.campana = campana;
        this.cajas = new ArrayList<>();
    }

    public void agregarCaja(CajaPedido caja) {
        this.cajas.add(caja);

        this.importe += caja.calcularTotalCaja();
        this.cantidadCajas = this.cajas.size();
    }

    public boolean hayPedido(Campana c) {

        if (this.campana != null && this.campana.getNroCampana() == c.getNroCampana()) {
            return true;
        }
        return false;
    }

    public void listarPedidos(Revendedora r) {

        if (this.revendedora != null && this.revendedora.getNroRevendedora() == r.getNroRevendedora()) {
            System.out.println("Detalle del Pedido:");
            System.out.println("Pedido Nro: " + this.nro);
            System.out.println("Fecha Ingreso: " + this.fechaIngreso);
            System.out.println("Domicilio de Entrega: " + this.domicilio);
            System.out.println("Estado de Pago: " + this.estadoPago);
            System.out.println("Importe Total: $" + this.importe);
            System.out.println("Cantidad de Cajas: " + this.cantidadCajas);
            System.out.println("Campana Asociada: " + this.campana.getNroCampana());
        }
    }
}
