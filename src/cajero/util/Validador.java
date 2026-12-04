package cajero.util;

import cajero.excepciones.DatoInvalidoException;

/**
 * Concentra TODAS las validaciones de datos de entrada del sistema.
 * Evita repetir las mismas comprobaciones en cada clase (reutilización).
 */
public final class Validador {
    public static final double LIMITE_RETIRO = 1000.0;
    public static final int DENOMINACION_MINIMA = 10;

    private Validador() {
    }

    public static String validarTextoNoVacio(String valor, String campo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede estar vacío.");
        }
        return valor.trim();
    }

    public static String validarNumeroTarjeta(String numero) throws DatoInvalidoException {
        String limpio = validarTextoNoVacio(numero, "número de tarjeta");
        if (!limpio.matches("\\d{4}")) {
            throw new DatoInvalidoException("El número de tarjeta debe tener exactamente 4 dígitos.");
        }
        return limpio;
    }

    public static String validarPin(String pin) throws DatoInvalidoException {
        String limpio = validarTextoNoVacio(pin, "PIN");
        if (!limpio.matches("\\d{4}")) {
            throw new DatoInvalidoException("El PIN debe tener exactamente 4 dígitos.");
        }
        return limpio;
    }

    public static String validarDni(String dni) throws DatoInvalidoException {
        String limpio = validarTextoNoVacio(dni, "DNI");
        if (!limpio.matches("\\d{8}")) {
            throw new DatoInvalidoException("El DNI debe tener exactamente 8 dígitos.");
        }
        return limpio;
    }

    /** Convierte el texto ingresado por el usuario en un monto numérico válido. */
    public static double convertirMonto(String texto) throws DatoInvalidoException {
        String limpio = validarTextoNoVacio(texto, "monto");
        try {
            double monto = Double.parseDouble(limpio);
            if (!Double.isFinite(monto)) {
                throw new DatoInvalidoException("El monto ingresado no es un número válido.");
            }
            return monto;
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El monto debe ser un número (ejemplo: 150 o 150.50).");
        }
    }

    public static void validarMontoPositivo(double monto) throws DatoInvalidoException {
        if (monto <= 0) {
            throw new DatoInvalidoException("El monto debe ser mayor a cero.");
        }
    }

    /** Reglas propias de un retiro en cajero: máximo por operación y billetes múltiplos de 10. */
    public static void validarMontoRetiro(double monto) throws DatoInvalidoException {
        validarMontoPositivo(monto);
        if (monto > LIMITE_RETIRO) {
            throw new DatoInvalidoException("El monto máximo por retiro es " + Formato.dinero(LIMITE_RETIRO) + ".");
        }
        if (monto % DENOMINACION_MINIMA != 0) {
            throw new DatoInvalidoException("El monto debe ser múltiplo de S/ " + DENOMINACION_MINIMA + ".");
        }
    }
}
