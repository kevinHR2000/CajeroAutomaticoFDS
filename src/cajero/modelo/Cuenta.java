package cajero.modelo;

import cajero.comision.PoliticaComision;
import cajero.excepciones.CajeroException;
import cajero.excepciones.DatoInvalidoException;
import cajero.excepciones.SaldoInsuficienteException;
import cajero.observador.ObservadorTransaccion;
import cajero.util.Formato;
import cajero.util.Validador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Cuenta bancaria. Cumple dos roles de diseño:
 *  - "Contexto" del patrón Strategy: delega el cálculo de la comisión en la
 *    política que recibe al ser creada.
 *  - "Sujeto" del patrón Observer: mantiene una lista de observadores a los
 *    que avisa cada vez que se registra un movimiento (depósito o retiro).
 * El saldo es privado: solo cambia mediante depositar() y retirar().
 */
public class Cuenta {
    private final String numero;
    private final Cliente titular;
    private final PoliticaComision politicaComision;
    private final List<Transaccion> historial = new ArrayList<>();
    private final List<ObservadorTransaccion> observadores = new ArrayList<>();
    private double saldo;
    private int retirosRealizados;

    public Cuenta(String numero, Cliente titular, double saldoInicial, PoliticaComision politicaComision)
            throws DatoInvalidoException {
        this.numero = Validador.validarTextoNoVacio(numero, "número de cuenta");
        if (titular == null) {
            throw new DatoInvalidoException("La cuenta debe tener un titular.");
        }
        if (politicaComision == null) {
            throw new DatoInvalidoException("La cuenta debe tener una política de comisión.");
        }
        if (saldoInicial < 0) {
            throw new DatoInvalidoException("El saldo inicial no puede ser negativo.");
        }
        this.titular = titular;
        this.politicaComision = politicaComision;
        this.saldo = saldoInicial;
    }

    public String getNumero() {
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTipo() {
        return politicaComision.getNombre();
    }

    /** Devuelve una vista de solo lectura para que nadie modifique el historial desde fuera. */
    public List<Transaccion> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    /** Observer: suscribe un observador que será avisado tras cada movimiento. */
    public void agregarObservador(ObservadorTransaccion observador) {
        if (observador != null) {
            observadores.add(observador);
        }
    }

    public Transaccion depositar(double monto) throws DatoInvalidoException {
        Validador.validarMontoPositivo(monto);
        saldo += monto;
        return registrar(TipoTransaccion.DEPOSITO, monto, 0.0);
    }

    public Transaccion retirar(double monto) throws CajeroException {
        Validador.validarMontoPositivo(monto);
        double comision = politicaComision.calcular(monto, retirosRealizados);
        double totalADebitar = monto + comision;
        if (totalADebitar > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Disponible: " + Formato.dinero(saldo)
                    + " | Necesario (incluye comisión): " + Formato.dinero(totalADebitar));
        }
        saldo -= totalADebitar;
        retirosRealizados++;
        return registrar(TipoTransaccion.RETIRO, monto, comision);
    }

    private Transaccion registrar(TipoTransaccion tipo, double monto, double comision) {
        Transaccion transaccion = new Transaccion(tipo, monto, comision, saldo);
        historial.add(transaccion);
        // Observer: avisa a todos los suscriptores después de registrar el movimiento.
        for (ObservadorTransaccion observador : observadores) {
            observador.alOcurrir(this, transaccion);
        }
        return transaccion;
    }
}
