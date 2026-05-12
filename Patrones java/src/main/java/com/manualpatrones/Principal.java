package com.manualpatrones;

import com.manualpatrones.comportamiento.observador.DemoObservador;
import com.manualpatrones.comportamiento.estrategia.DemoEstrategia;
import com.manualpatrones.creacionales.metodofabrica.DemoMetodoFabrica;
import com.manualpatrones.creacionales.instanciaunica.DemoInstanciaUnica;
import com.manualpatrones.estructurales.adaptador.DemoAdaptador;
import com.manualpatrones.estructurales.decorador.DemoDecorador;

public class Principal {
    public static void main(String[] args) {
        System.out.println("MANUAL DE PATRONES DE DISENO EN JAVA");
        System.out.println("=====================================");

        DemoInstanciaUnica.run();
        DemoMetodoFabrica.run();
        DemoAdaptador.run();
        DemoDecorador.run();
        DemoObservador.run();
        DemoEstrategia.run();
    }
}



