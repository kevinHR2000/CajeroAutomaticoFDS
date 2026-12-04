package cajero.estado;

import cajero.excepciones.CajeroException;
import cajero.modelo.Tarjeta;
import cajero.modelo.Transaccion;

import java.util.List;

/**
 * Es el "Contexto" del patrón State: mantiene el estado actual y le delega
 * cada operación. No contiene condicionales sobre el estado.
 * Los métodos que cambian el estado son de paquete: solo los estados pueden usarlos.
 */
public class CajeroAutomatico {
    private EstadoCajero estado;
    private Tarjeta tarjetaActual;

    public CajeroAutomatico() {
        reiniciar();
    }

    // ----- operaciones públicas: todas se delegan al estado actual -----

    public void insertarTarjeta(String numeroTarjeta) throws CajeroException {
        estado.insertarTarjeta(this, numeroTarjeta);
    }

    public void ingresarPin(String pin) throws CajeroException {
        estado.ingresarPin(this, pin);
    }

    public double consultarSaldo() throws CajeroException {
        return estado.consultarSaldo(this);
    }

    public Transaccion depositar(double monto) throws CajeroException {
        return estado.depositar(this, monto);
    }

    public Transaccion retirar(double monto) throws CajeroException {
        return estado.retirar(this, monto);
    }

    public List<Transaccion> verMovimientos() throws CajeroException {
        return estado.verMovimientos(this);
    }

    public void retirarTarjeta() throws CajeroException {
        estado.retirarTarjeta(this);
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }

    // ----- acceso restringido a los estados (visibilidad de paquete) -----

    void setEstado(EstadoCajero nuevoEstado) {
        this.estado = nuevoEstado;
    }

    Tarjeta getTarjetaActual() {
        return tarjetaActual;
    }

    void setTarjetaActual(Tarjeta tarjeta) {
        this.tarjetaActual = tarjeta;
    }

    /** Deja el cajero libre: sin tarjeta y listo para un nuevo cliente. */
    void reiniciar() {
        this.tarjetaActual = null;
        this.estado = new EsperandoTarjeta();
    }
}
