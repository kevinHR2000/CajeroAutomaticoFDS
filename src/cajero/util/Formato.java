package cajero.util;

import java.util.Locale;

/** Utilidad de formato para mostrar dinero siempre de la misma manera. */
public final class Formato {
    private Formato() {
    }

    public static String dinero(double monto) {
        return String.format(Locale.US, "S/ %.2f", monto);
    }
}
