package com.manualpatrones.comportamiento.observador;

public class DemoObservador {
    public static void run() {
        System.out.println("\n5. Observer");

        Pedido Pedido = new Pedido("A-1024");
        Pedido.agregarObservador(new NotificadorCliente());
        Pedido.agregarObservador(new NotificadorAlmacen());

        Pedido.cambiarEstado("Preparando");
        Pedido.cambiarEstado("Enviado");
    }
}


