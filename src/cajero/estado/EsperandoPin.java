package cajero.estado;

import cajero.excepciones.CajeroException;
import cajero.excepciones.TarjetaBloqueadaException;

/** State concreto: hay una tarjeta insertada y se espera que el usuario ingrese su PIN. */
public class EsperandoPin implements EstadoCajero {

    @Override
    public String getNombre() {
        return "Esperando PIN";
    }

    @Override
    public String getAyuda() {
        return "Debe ingresar el PIN de su tarjeta para continuar.";
    }

    @Override
    public void ingresarPin(CajeroAutomatico cajero, String pin) throws CajeroException {
        try {
            cajero.getTarjetaActual().validarPin(pin);
            cajero.setEstado(new SesionActiva());
        } catch (TarjetaBloqueadaException e) {
            cajero.reiniciar(); // la tarjeta se bloqueó: el cajero la retiene y vuelve al inicio
            throw e;
        }
    }

    @Override
    public void retirarTarjeta(CajeroAutomatico cajero) {
        cajero.reiniciar();
    }
}
