package com.ulp;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collection;

@RunWith(value = Parameterized.class)
public class parameterRevendedoraTest {

    private double montoActual;
    private Revendedora cRev;
    private double montoEsperado;

    public parameterRevendedoraTest(double montoActual, Revendedora cRev, double montoEsperado) {
        this.montoActual = montoActual;
        this.cRev = cRev;
        this.montoEsperado = montoEsperado;
    }

    @Parameters
    public static Collection<Object[]> tomarDatos() {

        Revendedora rev = new Revendedora(1, 9000.0);

        return Arrays.asList(new Object[][] {
                { 300.5, rev, 3333.0 },
                { 500.0, rev, 8199.5 },
                { 9999.0, rev, 1111.0 }
        });
    }

    @Test
    public void testRetirarDinero() throws Exception {

        double resultado = cRev.retirarDinero(montoActual);

        assertEquals(montoEsperado, resultado, 0.1);
    }
}