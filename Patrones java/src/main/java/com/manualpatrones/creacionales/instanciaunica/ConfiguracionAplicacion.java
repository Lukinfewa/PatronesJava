package com.manualpatrones.creacionales.instanciaunica;

import java.time.LocalDateTime;

public final class ConfiguracionAplicacion {
    private static ConfiguracionAplicacion instancia;

    private final String nombreAplicacion;
    private final LocalDateTime fechaCarga;

    private ConfiguracionAplicacion() {
        this.nombreAplicacion = "Tienda escolar";
        this.fechaCarga = LocalDateTime.now();
    }

    public static synchronized ConfiguracionAplicacion obtenerInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionAplicacion();
        }
        return instancia;
    }

    public String obtenerNombreAplicacion() {
        return nombreAplicacion;
    }

    public LocalDateTime obtenerFechaCarga() {
        return fechaCarga;
    }
}


