package com.ulp;

import java.util.ArrayList;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Campana campana6 = new Campana(6, new Date(), new Date(), 80000, true);
        Revendedora rev = new Revendedora(101, "Marta Gomez");

        Producto p1 = new Producto("P1", "labial Rojo", "Cosmetico", 5, 1500, 900);
        Producto p2 = new Producto("P2", "Crema Manos", "Cuidado", 10, 3000, 1800);
        Producto p3 = new Producto("P3", "esmalte Brillo", "Unas", 3, 1200, 700);

        System.out.println("punto a");

        Pedido nuevoPedido = new Pedido(
                555,
                new Date(),
                new Date(),
                new Date(),
                0,
                "Calle 123",
                "QR123",
                0,
                "IMPAGO",
                rev,
                campana6,
                new ArrayList<>());

        CajaPedido caja1 = new CajaPedido(1);

        RenglonCaja r1 = new RenglonCaja(2, p1);
        RenglonCaja r2 = new RenglonCaja(1, p2);
        RenglonCaja r3 = new RenglonCaja(3, p3);

        caja1.agregarRenglon(r1);
        caja1.agregarRenglon(r2);
        caja1.agregarRenglon(r3);

        nuevoPedido.agregarCaja(caja1);
        System.out.println("Productos agregados al pedido de Campana" + campana6.getNroCampana());
        System.out.println();

        System.out.println("punto b");

        Transportista transportista = new Transportista(7, "Carlos el Chofer", "");

        // El transportista ejecuta su método escáner pasándole el pedido que armamos
        // arriba
        transportista.escanearPedido(nuevoPedido);
    }
}
