package com.manualpatrones.creacionales.metodofabrica;

public class DemoMetodoFabrica {
    public static void run() {
        System.out.println("\n2. Factory Method");

        CreadorNotificacion creadorEmail = new CreadorNotificacionEmail();
        CreadorNotificacion creadorSms = new CreadorNotificacionSms();

        creadorEmail.notificarUsuario("Tu pedido ha salido del almacen.");
        creadorSms.notificarUsuario("Tu pedido llega hoy.");
    }
}


