package com.manualpatrones.comportamiento.estrategia;

public class SinDescuento implements EstrategiaDescuento {
    @Override
    public double aplicar(double total) {
        return total;
    }
}


