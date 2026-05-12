package com.manualpatrones.creacionales.metodofabrica;

public class CreadorNotificacionEmail extends CreadorNotificacion {
    @Override
    protected Notificacion crearNotificacion() {
        return new NotificacionEmail();
    }
}


