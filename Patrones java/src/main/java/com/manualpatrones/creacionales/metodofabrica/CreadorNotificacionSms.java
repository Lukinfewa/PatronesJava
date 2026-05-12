package com.manualpatrones.creacionales.metodofabrica;

public class CreadorNotificacionSms extends CreadorNotificacion {
    @Override
    protected Notificacion crearNotificacion() {
        return new NotificacionSms();
    }
}


