package com.manualpatrones.comportamiento.observador;

public class NotificadorCliente implements ObservadorPedido {
    @Override
    public void actualizar(String idPedido, String nuevoEstado) {
        System.out.println("Cliente avisado: pedido " + idPedido + " -> " + nuevoEstado);
    }
}


