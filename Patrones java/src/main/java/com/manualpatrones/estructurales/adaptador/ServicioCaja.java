package com.manualpatrones.estructurales.adaptador;

public class ServicioCaja {
    private final PasarelaPago pasarelaPago;

    public ServicioCaja(PasarelaPago pasarelaPago) {
        this.pasarelaPago = pasarelaPago;
    }

    public void cobrarPedido(double importe) {
        System.out.println("Caja: cobrando " + importe + " euros.");
        pasarelaPago.pagar(importe);
    }
}


