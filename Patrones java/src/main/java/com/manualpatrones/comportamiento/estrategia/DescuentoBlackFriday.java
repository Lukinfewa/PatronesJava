package com.manualpatrones.comportamiento.estrategia;

public class DescuentoBlackFriday implements EstrategiaDescuento {
    @Override
    public double aplicar(double total) {
        return total * 0.70;
    }
}


