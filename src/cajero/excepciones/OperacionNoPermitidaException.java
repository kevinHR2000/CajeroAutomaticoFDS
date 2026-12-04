package cajero.excepciones;

/** Se lanza cuando una operación no es válida en el estado actual del cajero. */
public class OperacionNoPermitidaException extends CajeroException {
    public OperacionNoPermitidaException(String mensaje) {
        super(mensaje);
    }
}
