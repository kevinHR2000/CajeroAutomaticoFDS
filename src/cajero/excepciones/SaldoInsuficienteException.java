package cajero.excepciones;

/** Se lanza cuando la cuenta no tiene fondos para cubrir el retiro y su comisión. */
public class SaldoInsuficienteException extends CajeroException {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
