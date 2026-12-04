package cajero.comision;

/** Strategy concreta: los 3 primeros retiros son gratis; luego se cobra una tarifa fija. */
public class ComisionAhorro implements PoliticaComision {
    private static final int RETIROS_GRATIS = 3;
    private static final double TARIFA_FIJA = 2.00;

    @Override
    public double calcular(double montoRetiro, int retirosPrevios) {
        return retirosPrevios < RETIROS_GRATIS ? 0.0 : TARIFA_FIJA;
    }

    @Override
    public String getNombre() {
        return "Ahorro";
    }
}
