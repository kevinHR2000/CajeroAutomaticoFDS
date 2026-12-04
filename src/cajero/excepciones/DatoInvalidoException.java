package cajero.excepciones;

/** Se lanza cuando un dato ingresado está vacío, mal formado o fuera de rango. */
public class DatoInvalidoException extends CajeroException {
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
