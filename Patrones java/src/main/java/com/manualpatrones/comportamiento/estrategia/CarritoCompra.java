package com.manualpatrones.comportamiento.estrategia;

public class CarritoCompra {
    private EstrategiaDescuento estrategiaDescuento;

    public CarritoCompra(EstrategiaDescuento estrategiaDescuento) {
        this.estrategiaDescuento = estrategiaDescuento;
    }

    public void cambiarEstrategiaDescuento(EstrategiaDescuento estrategiaDescuento) {
        this.estrategiaDescuento = estrategiaDescuento;
    }

    public double calcularTotal(double subtotal) {
        return estrategiaDescuento.aplicar(subtotal);
    }
}


