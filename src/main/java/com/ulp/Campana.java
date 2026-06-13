package com.ulp;

import java.util.Date;

public class Campana {
    private int nroCampana;
    private Date fechaInicio;
    private Date fechaFin;
    private double monto;
    private boolean activa;

    public int getNroCampana() {
        return nroCampana;
    }

    public void setNroCampana(int nroCampana) {
        this.nroCampana = nroCampana;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public Campana(int nroCampana, Date fechaInicio, Date fechaFin, double monto, boolean activa) {
        this.nroCampana = nroCampana;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.monto = monto;
        this.activa = activa;
    }
}
