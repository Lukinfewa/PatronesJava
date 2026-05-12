package com.manualpatrones.creacionales.instanciaunica;

public class DemoInstanciaUnica {
    public static void run() {
        System.out.println("\n1. Singleton");

        ConfiguracionAplicacion configuracionA = ConfiguracionAplicacion.obtenerInstancia();
        ConfiguracionAplicacion configuracionB = ConfiguracionAplicacion.obtenerInstancia();

        System.out.println("Aplicacion: " + configuracionA.obtenerNombreAplicacion());
        System.out.println("Misma instancia compartida: " + (configuracionA == configuracionB));
        System.out.println("Configuracion cargada en: " + configuracionA.obtenerFechaCarga());
    }
}


