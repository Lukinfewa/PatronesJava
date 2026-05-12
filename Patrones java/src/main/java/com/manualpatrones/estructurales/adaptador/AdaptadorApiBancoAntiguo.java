package com.manualpatrones.estructurales.adaptador;

public class AdaptadorApiBancoAntiguo implements PasarelaPago {
    private final ApiBancoAntiguo ApiBancoAntiguo;

    public AdaptadorApiBancoAntiguo(ApiBancoAntiguo ApiBancoAntiguo) {
        this.ApiBancoAntiguo = ApiBancoAntiguo;
    }

    @Override
    public void pagar(double importe) {
        int centimos = (int) Math.round(importe * 100);
        ApiBancoAntiguo.realizarTransferenciaEnCentimos(centimos);
    }
}


