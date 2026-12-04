package cajero.modelo;

import cajero.util.Formato;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Registro inmutable de un movimiento realizado en una cuenta. */
public class Transaccion {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final TipoTransaccion tipo;
    private final double monto;
    private final double comision;
    private final double saldoResultante;
    private final LocalDateTime fecha;

    public Transaccion(TipoTransaccion tipo, double monto, double comision, double saldoResultante) {
        this.tipo = tipo;
        this.monto = monto;
        this.comision = comision;
        this.saldoResultante = saldoResultante;
        this.fecha = LocalDateTime.now();
    }

    public TipoTransaccion getTipo() {
        return tipo;
    }

    public double getMonto() {
        return monto;
    }

    public double getComision() {
        return comision;
    }

    public double getSaldoResultante() {
        return saldoResultante;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-8s %s | comisión %s | saldo %s",
                fecha.format(FORMATO_FECHA), tipo, Formato.dinero(monto),
                Formato.dinero(comision), Formato.dinero(saldoResultante));
    }
}
