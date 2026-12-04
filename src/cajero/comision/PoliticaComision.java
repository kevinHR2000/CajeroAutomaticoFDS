package cajero.comision;

/**
 * PATRÓN STRATEGY (comportamiento) - Interfaz "Strategy".
 * Define el algoritmo para calcular la comisión de un retiro.
 * Cada tipo de cuenta aporta su propia implementación.
 */
public interface PoliticaComision {

    /**
     * @param montoRetiro    monto que el cliente desea retirar
     * @param retirosPrevios cantidad de retiros que ya hizo la cuenta
     * @return comisión que se cobrará por este retiro
     */
    double calcular(double montoRetiro, int retirosPrevios);

    /** Nombre del tipo de cuenta asociado a esta política. */
    String getNombre();
}
