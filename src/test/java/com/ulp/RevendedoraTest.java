package com.ulp;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDate;
import java.time.Month;

public class RevendedoraTest {

    private static int i = 0;
    private Revendedora revCuenta;
    private Revendedora rev3;

    @BeforeClass
    public static void setUpBeforeClass() {
        LocalDate fecha = LocalDate.of(2024, Month.JUNE, 8);
        System.out.println("Fecha de transaccion y la fechaLocal" + fecha);
    }

    @AfterClass
    public static void tearDownAfterClass() {
        System.out.println("Fin de la transaccion");
    }

    @Before
    public void setUp() {

        revCuenta = new Revendedora(1, 9000.0);
        rev3 = new Revendedora(3, 0.0);
    }

    @After
    public void tearDown() {
        i++;
        System.out.println("Transaccion" + i + "El monto en cuenta es " + revCuenta.getSaldo());
    }

    @Test(expected = Exception.class)
    public void testRetirarFallo() throws Exception {

        revCuenta.retirarDinero(88000.0);
    }

    @Test
    public void testRetirarExito() throws Exception {
        revCuenta.retirarDinero(4000.0);

        assertEquals(5000.0, revCuenta.getSaldo(), 0.01);
    }

    @Test
    public void testDepositarDinero() {

        Revendedora cuentaNula = null;
        assertNull(cuentaNula);

        revCuenta.depositarDinero(2000.0);

        assertEquals(11000.0, revCuenta.getSaldo(), 0.002);
    }

    @Test
    public void testTransferirCuentaNoNula() throws Exception {

        Revendedora temporal = null;
        assertNull(temporal);

        Revendedora rev2 = new Revendedora(2, 5000.0);

        revCuenta.transferirDinero(rev2, 3000.0);

        assertEquals(8000.0, rev2.getSaldo(), 0.01);
    }

    @Test
    public void testSiempreFalla() {
        fail("Este test fallo");
    }

    @Test
    public void testDolarMEP1() {

        double resultado = revCuenta.convertirMoneda("1300");

        assertEquals(6.923, resultado, 0.01);
    }

    @Test
    public void testDolarMEP2() {

        revCuenta.convertirMoneda("1300 U$S");
    }

    @Test
    public void testMismaRevendedora() {

        assertSame("Las cuentas son diferentes", revCuenta, rev3);
    }

    @Test(timeout = 60)
    public void testPagoDemorado() {

        revCuenta.PagoDemorado(100);
    }
}
