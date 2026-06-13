package com.ulp;

import java.util.ArrayList;

public class CajaPedido {
    private int nroCaja;
    private ArrayList<RenglonCaja> renglones;

    public CajaPedido(int nroCaja) {
        this.nroCaja = nroCaja;
        this.renglones = new ArrayList<>();
    }

    public int getNroCaja() {
        return nroCaja;
    }

    public void setNroCaja(int nroCaja) {
        this.nroCaja = nroCaja;
    }

    public ArrayList<RenglonCaja> getReglones() {
        return renglones;
    }

    public void setReglones(ArrayList<RenglonCaja> reglones) {
        this.renglones = reglones;
    }

    public void agregarRenglon(RenglonCaja renglon) {
        this.renglones.add(renglon);
    }

    public double calcularTotalCaja() {
        double total = 0;
        for (RenglonCaja r : this.renglones) {
            total += r.getSubtotal();
        }
        return total;
    }
}
