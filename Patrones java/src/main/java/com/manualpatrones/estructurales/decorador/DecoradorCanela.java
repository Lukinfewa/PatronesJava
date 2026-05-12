package com.manualpatrones.estructurales.decorador;

public class DecoradorCanela extends DecoradorCafe {
    public DecoradorCanela(Cafe Cafe) {
        super(Cafe);
    }

    @Override
    public String descripcion() {
        return Cafe.descripcion() + " y canela";
    }

    @Override
    public double precio() {
        return Cafe.precio() + 0.20;
    }
}


