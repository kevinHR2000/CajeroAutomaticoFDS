package cajero.comision;

/** Strategy concreta: las cuentas premium no pagan comisión. */
public class ComisionPremium implements PoliticaComision {

    @Override
    public double calcular(double montoRetiro, int retirosPrevios) {
        return 0.0;
    }

    @Override
    public String getNombre() {
        return "Premium";
    }
}
