package com.manualpatrones.creacionales.metodofabrica;

public class NotificacionSms implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("SMS enviado: " + mensaje);
    }
}


