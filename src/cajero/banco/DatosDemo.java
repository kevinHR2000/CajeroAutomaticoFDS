package cajero.banco;

import cajero.comision.ComisionAhorro;
import cajero.comision.ComisionCorriente;
import cajero.comision.ComisionPremium;
import cajero.excepciones.DatoInvalidoException;
import cajero.modelo.Cliente;
import cajero.modelo.Cuenta;
import cajero.modelo.Tarjeta;
import cajero.observador.ImpresoraComprobante;
import cajero.observador.ObservadorTransaccion;
import cajero.observador.RegistroArchivo;

/** Carga clientes de prueba (uno por cada tipo de cuenta) para poder demostrar el sistema. */
public final class DatosDemo {
    private DatosDemo() {
    }

    public static void cargar(Banco banco) throws DatoInvalidoException {
        Cuenta ahorro = new Cuenta("AH-0001", new Cliente("Ana Torres", "70123456"), 1500.00, new ComisionAhorro());
        Cuenta corriente = new Cuenta("CO-0001", new Cliente("Luis Mamani", "71234567"), 3000.00, new ComisionCorriente());
        Cuenta premium = new Cuenta("PR-0001", new Cliente("Maria Quispe", "72345678"), 5000.00, new ComisionPremium());

        // Observer: cada cuenta notifica a la impresora de comprobantes y al log en archivo.
        ObservadorTransaccion impresora = new ImpresoraComprobante();
        ObservadorTransaccion registro = new RegistroArchivo("movimientos.txt");
        for (Cuenta cuenta : new Cuenta[]{ahorro, corriente, premium}) {
            cuenta.agregarObservador(impresora);
            cuenta.agregarObservador(registro);
        }

        banco.registrarTarjeta(new Tarjeta("1001", "1234", ahorro));
        banco.registrarTarjeta(new Tarjeta("1002", "4321", corriente));
        banco.registrarTarjeta(new Tarjeta("1003", "1111", premium));
    }
}
