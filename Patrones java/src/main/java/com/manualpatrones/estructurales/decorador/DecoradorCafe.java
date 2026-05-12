package com.manualpatrones.estructurales.decorador;

public abstract class DecoradorCafe implements Cafe {
    protected final Cafe Cafe;

    protected DecoradorCafe(Cafe Cafe) {
        this.Cafe = Cafe;
    }
}


