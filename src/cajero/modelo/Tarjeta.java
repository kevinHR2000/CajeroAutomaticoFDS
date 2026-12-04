package cajero.modelo;

import cajero.excepciones.CajeroException;
import cajero.excepciones.DatoInvalidoException;
import cajero.excepciones.PinIncorrectoException;
import cajero.excepciones.TarjetaBloqueadaException;
import cajero.util.Validador;

/**
 * Tarjeta de débito asociada a una cuenta.
 * El PIN es privado y no tiene getter: solo se puede verificar con validarPin().
 */
public class Tarjeta {
    private static final int MAX_INTENTOS = 3;

    private final String numero;
    private final String pin;
    private final Cuenta cuenta;
    private int intentosFallidos;
    private boolean bloqueada;

    public Tarjeta(String numero, String pin, Cuenta cuenta) throws DatoInvalidoException {
        this.numero = Validador.validarNumeroTarjeta(numero);
        this.pin = Validador.validarPin(pin);
        if (cuenta == null) {
            throw new DatoInvalidoException("La tarjeta debe estar asociada a una cuenta.");
        }
        this.cuenta = cuenta;
    }

    public String getNumero() {
        return numero;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public boolean estaBloqueada() {
        return bloqueada;
    }

    /** Verifica el PIN. Tras 3 fallos consecutivos la tarjeta se bloquea. */
    public void validarPin(String pinIngresado) throws CajeroException {
        if (bloqueada) {
            throw new TarjetaBloqueadaException("La tarjeta está bloqueada. Comuníquese con su banco.");
        }
        String candidato = Validador.validarPin(pinIngresado);
        if (pin.equals(candidato)) {
            intentosFallidos = 0;
            return;
        }
        intentosFallidos++;
        if (intentosFallidos >= MAX_INTENTOS) {
            bloqueada = true;
            throw new TarjetaBloqueadaException("PIN incorrecto 3 veces. La tarjeta ha sido bloqueada.");
        }
        throw new PinIncorrectoException(MAX_INTENTOS - intentosFallidos);
    }
}
