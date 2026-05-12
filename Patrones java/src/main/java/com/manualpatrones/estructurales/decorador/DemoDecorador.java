package com.manualpatrones.estructurales.decorador;

public class DemoDecorador {
    public static void run() {
        System.out.println("\n4. Decorator");

        Cafe Cafe = new CafeBasico();
        Cafe = new DecoradorLeche(Cafe);
        Cafe = new DecoradorCanela(Cafe);

        System.out.println(Cafe.descripcion());
        System.out.printf("Precio final: %.2f euros%n", Cafe.precio());
    }
}


