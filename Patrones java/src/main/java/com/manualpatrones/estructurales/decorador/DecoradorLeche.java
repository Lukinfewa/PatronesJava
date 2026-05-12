package com.manualpatrones.estructurales.decorador;

public class DecoradorLeche extends DecoradorCafe {
    public DecoradorLeche(Cafe Cafe) {
        super(Cafe);
    }

    @Override
    public String descripcion() {
        return Cafe.descripcion() + " con leche";
    }

    @Override
    public double precio() {
        return Cafe.precio() + 0.35;
    }
}


