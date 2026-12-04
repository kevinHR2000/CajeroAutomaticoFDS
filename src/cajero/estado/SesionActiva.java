package cajero.estado;

import cajero.excepciones.CajeroException;
import cajero.modelo.Cuenta;
import cajero.modelo.Transaccion;
import cajero.util.Validador;

import java.util.List;

/** State concreto: el usuario ya se autenticó y puede operar sobre su cuenta. */
public class SesionActiva implements EstadoCajero {

    @Override
    public String getNombre() {
        return "Sesión activa";
    }

    @Override
    public String getAyuda() {
        return "Ya hay una sesión iniciada. Retire su tarjeta para terminar.";
    }

    @Override
    public double consultarSaldo(CajeroAutomatico cajero) {
        return cuentaDe(cajero).getSaldo();
    }

    @Override
    public Transaccion depositar(CajeroAutomatico cajero, double monto) throws CajeroException {
        return cuentaDe(cajero).depositar(monto);
    }

    @Override
    public Transaccion retirar(CajeroAutomatico cajero, double monto) throws CajeroException {
        Validador.validarMontoRetiro(monto); // reglas del cajero: límite y billetes de 10
        return cuentaDe(cajero).retirar(monto);
    }

    @Override
    public List<Transaccion> verMovimientos(CajeroAutomatico cajero) {
        return cuentaDe(cajero).getHistorial();
    }

    @Override
    public void retirarTarjeta(CajeroAutomatico cajero) {
        cajero.reiniciar();
    }

    private Cuenta cuentaDe(CajeroAutomatico cajero) {
        return cajero.getTarjetaActual().getCuenta();
    }
}
