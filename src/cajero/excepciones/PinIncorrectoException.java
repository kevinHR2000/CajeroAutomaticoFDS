package cajero.excepciones;

/** Se lanza cuando el PIN ingresado no coincide con el de la tarjeta. */
public class PinIncorrectoException extends CajeroException {
    private final int intentosRestantes;

    public PinIncorrectoException(int intentosRestantes) {
        super("PIN incorrecto. Intentos restantes: " + intentosRestantes);
        this.intentosRestantes = intentosRestantes;
    }

    public int getIntentosRestantes() {
        return intentosRestantes;
    }
}
