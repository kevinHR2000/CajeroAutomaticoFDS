package cajero.excepciones;

/** Se lanza cuando se intenta usar una tarjeta bloqueada o esta se bloquea por PIN erróneo. */
public class TarjetaBloqueadaException extends CajeroException {
    public TarjetaBloqueadaException(String mensaje) {
        super(mensaje);
    }
}
