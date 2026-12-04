package cajero.observador;

import cajero.modelo.Cuenta;
import cajero.modelo.Transaccion;

/**
 * PATRÓN OBSERVER (comportamiento) - Interfaz "Observer".
 * Define el contrato que deben cumplir todos los interesados en enterarse
 * cuando una cuenta registra un depósito o un retiro.
 * La cuenta (Sujeto) no conoce a sus observadores concretos: solo sabe que
 * cumplen esta interfaz, así se pueden agregar nuevos avisos (SMS, correo,
 * detector de fraude) sin modificar la lógica de la cuenta.
 */
public interface ObservadorTransaccion {

    /**
     * Se invoca una vez que la transacción ya se registró con éxito en la cuenta.
     *
     * @param cuenta      cuenta donde ocurrió el movimiento
     * @param transaccion datos del movimiento recién registrado
     */
    void alOcurrir(Cuenta cuenta, Transaccion transaccion);
}
