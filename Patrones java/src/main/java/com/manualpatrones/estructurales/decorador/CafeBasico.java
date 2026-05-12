package com.manualpatrones.estructurales.decorador;

public class CafeBasico implements Cafe {
    @Override
    public String descripcion() {
        return "Cafe solo";
    }

    @Override
    public double precio() {
        return 1.20;
    }
}


