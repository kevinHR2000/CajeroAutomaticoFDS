package cajero.observador;

import cajero.modelo.Cuenta;
import cajero.modelo.Transaccion;

/**
 * Observer concreto: imprime por consola el comprobante del movimiento.
 * Simula el papel que entregaría un cajero físico al cliente.
 */
public class ImpresoraComprobante implements ObservadorTransaccion {

    @Override
    public void alOcurrir(Cuenta cuenta, Transaccion transaccion) {
        System.out.println("---- COMPROBANTE ----");
        System.out.println("Cuenta : " + cuenta.getNumero() + " (" + cuenta.getTipo() + ")");
        System.out.println("Titular: " + cuenta.getTitular().getNombre());
        System.out.println(transaccion);
        System.out.println("---------------------");
    }
}
