package com.ulp;

public class Transportista {
    private int nroTransportista;
    private String nombreCompleto;
    private String whatsapp;

    public int getNroTransportista() {
        return nroTransportista;
    }

    public void setNroTransportista(int nroTransportista) {
        this.nroTransportista = nroTransportista;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public Transportista(int nroTransportista, String nombreCompleto, String whatsapp) {
        this.nroTransportista = nroTransportista;
        this.nombreCompleto = nombreCompleto;
        this.whatsapp = whatsapp;
    }

    public void escanearPedido(Pedido p) {
        if (p != null) {
            System.out.println("Escaneando QR del pedido:" + p.getNro());
            System.out.println("Codigo QR Detectado: " + p.getQr());
            System.out.println("Destino de entrega: " + p.getDomicilio());
            System.out.println("Total de cajas a entragar: " + p.getCantidadCajas());
            System.out.println("Estado actual de pago: " + p.getEstadoPago());
        } else {
            System.out.println("Error: No se pudo escanear");
        }
    }
}
