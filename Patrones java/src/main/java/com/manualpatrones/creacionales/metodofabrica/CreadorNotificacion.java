package com.manualpatrones.creacionales.metodofabrica;

public abstract class CreadorNotificacion {
    public void notificarUsuario(String mensaje) {
        Notificacion notificacion = crearNotificacion();
        notificacion.enviar(mensaje);
    }

    protected abstract Notificacion crearNotificacion();
}


