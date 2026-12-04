package cajero.excepciones;

/** Excepción base de todos los errores controlados del cajero automático. */
public class CajeroException extends Exception {
    public CajeroException(String mensaje) {
        super(mensaje);
    }
}
