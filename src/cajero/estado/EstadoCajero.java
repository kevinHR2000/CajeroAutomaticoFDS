package cajero.estado;

import cajero.excepciones.CajeroException;
import cajero.excepciones.OperacionNoPermitidaException;
import cajero.modelo.Transaccion;

import java.util.List;

/**
 * PATRÓN STATE (comportamiento) - Interfaz "State".
 * Cada estado del cajero decide qué operaciones permite y cuáles rechaza.
 * Por defecto TODAS se rechazan; cada estado concreto sobrescribe solo las que permite.
 * Así se evita llenar el cajero de if/else del tipo "si hay tarjeta... si hay sesión...".
 */
public interface EstadoCajero {

    String getNombre();

    /** Mensaje que orienta al usuario sobre qué debe hacer en este estado. */
    String getAyuda();

    default void insertarTarjeta(CajeroAutomatico cajero, String numeroTarjeta) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }

    default void ingresarPin(CajeroAutomatico cajero, String pin) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }

    default double consultarSaldo(CajeroAutomatico cajero) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }

    default Transaccion depositar(CajeroAutomatico cajero, double monto) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }

    default Transaccion retirar(CajeroAutomatico cajero, double monto) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }

    default List<Transaccion> verMovimientos(CajeroAutomatico cajero) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }

    default void retirarTarjeta(CajeroAutomatico cajero) throws CajeroException {
        throw new OperacionNoPermitidaException(getAyuda());
    }
}
