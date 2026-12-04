package cajero.comision;

/** Strategy concreta: se cobra el 1% del monto retirado, con un mínimo de S/ 1.50. */
public class ComisionCorriente implements PoliticaComision {
    private static final double PORCENTAJE = 0.01;
    private static final double MINIMO = 1.50;

    @Override
    public double calcular(double montoRetiro, int retirosPrevios) {
        double comision = montoRetiro * PORCENTAJE;
        comision = Math.max(comision, MINIMO);
        return Math.round(comision * 100.0) / 100.0;
    }

    @Override
    public String getNombre() {
        return "Corriente";
    }
}
