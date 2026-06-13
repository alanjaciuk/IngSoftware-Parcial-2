package com.ulp;

public class Revendedora {
    private int nroRevendedora;
    private String nombre;
    private double saldo;

    public Revendedora(int nroRevendedora, String nombre, double saldo) {
        this.nroRevendedora = nroRevendedora;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public Revendedora(int nroRevendedora, String nombre) {
        this.nroRevendedora = nroRevendedora;
        this.nombre = nombre;
        this.saldo = 0.0;
    }

    public int getNroRevendedora() {
        return nroRevendedora;
    }

    public void setNroRevendedora(int nroRevendedora) {
        this.nroRevendedora = nroRevendedora;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositarDinero(double monto) {
        this.saldo += monto;
    }

    public void retirarDinero(double monto) throws Exception {
        if (monto > this.saldo) {
            throw new Exception("Saldo insuficiente.");
        }
        this.saldo -= monto;
    }

    public void transferirDinero(Revendedora destino, double monto) throws Exception {
        this.retirarDinero(monto);
        destino.depositarDinero(monto);
    }

}
