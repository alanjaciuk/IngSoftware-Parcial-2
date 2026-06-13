package com.ulp;

public class Revendedora {
    private int nroRevendedora;
    private String nombre;
    private double saldo;

    public Revendedora(int nroRevendedora, double saldo) {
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

    public double retirarDinero(double monto) throws Exception {
        if (monto > this.saldo) {
            throw new Exception("Su cuenta no tiene saldo");
        }
        this.saldo -= monto;
        return this.saldo;
    }

    public void transferirDinero(Revendedora destino, double monto) throws Exception {
        this.retirarDinero(monto);
        destino.depositarDinero(monto);
    }

    public double convertirMoneda(String monto) {
        int numero = Integer.parseInt(monto);
        double resultado = this.saldo / numero;
        return resultado;
    }

    public void PagoDemorado(long milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
