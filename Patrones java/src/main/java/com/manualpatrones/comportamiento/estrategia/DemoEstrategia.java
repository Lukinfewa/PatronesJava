package com.manualpatrones.comportamiento.estrategia;

public class DemoEstrategia {
    public static void run() {
        System.out.println("\n6. Strategy");

        CarritoCompra carrito = new CarritoCompra(new SinDescuento());
        double subtotal = 100.0;

        System.out.printf("Sin descuento: %.2f euros%n", carrito.calcularTotal(subtotal));

        carrito.cambiarEstrategiaDescuento(new DescuentoEstudiante());
        System.out.printf("Descuento estudiante: %.2f euros%n", carrito.calcularTotal(subtotal));

        carrito.cambiarEstrategiaDescuento(new DescuentoBlackFriday());
        System.out.printf("Black Friday: %.2f euros%n", carrito.calcularTotal(subtotal));
    }
}


