package com.manualpatrones.comportamiento.estrategia;

public class DescuentoEstudiante implements EstrategiaDescuento {
    @Override
    public double aplicar(double total) {
        return total * 0.85;
    }
}


