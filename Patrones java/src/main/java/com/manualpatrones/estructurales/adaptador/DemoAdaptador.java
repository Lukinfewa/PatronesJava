package com.manualpatrones.estructurales.adaptador;

public class DemoAdaptador {
    public static void run() {
        System.out.println("\n3. Adapter");

        ApiBancoAntiguo ApiBancoAntiguo = new ApiBancoAntiguo();
        PasarelaPago pasarela = new AdaptadorApiBancoAntiguo(ApiBancoAntiguo);
        ServicioCaja caja = new ServicioCaja(pasarela);

        caja.cobrarPedido(19.95);
    }
}


