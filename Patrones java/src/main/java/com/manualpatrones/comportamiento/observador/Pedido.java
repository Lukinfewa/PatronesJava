package com.manualpatrones.comportamiento.observador;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final String id;
    private final List<ObservadorPedido> observadores = new ArrayList<>();
    private String estado;

    public Pedido(String id) {
        this.id = id;
        this.estado = "Creado";
    }

    public void agregarObservador(ObservadorPedido observador) {
        observadores.add(observador);
    }

    public void cambiarEstado(String estado) {
        this.estado = estado;
        notificarObservadores();
    }

    public String obtenerEstado() {
        return estado;
    }

    private void notificarObservadores() {
        for (ObservadorPedido observador : observadores) {
            observador.actualizar(id, estado);
        }
    }
}


