package com.manualpatrones.comportamiento.observador;

public class NotificadorAlmacen implements ObservadorPedido {
    @Override
    public void actualizar(String idPedido, String nuevoEstado) {
        System.out.println("Almacen actualizado: pedido " + idPedido + " -> " + nuevoEstado);
    }
}


