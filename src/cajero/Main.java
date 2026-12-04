package cajero;

import cajero.banco.Banco;
import cajero.banco.DatosDemo;
import cajero.estado.CajeroAutomatico;
import cajero.excepciones.DatoInvalidoException;
import cajero.ui.MenuConsola;

/** Punto de entrada del programa: carga los datos de prueba y abre el menú. */
public class Main {
    public static void main(String[] args) {
        try {
            DatosDemo.cargar(Banco.getInstancia());
        } catch (DatoInvalidoException e) {
            System.out.println("No se pudieron cargar los datos iniciales: " + e.getMessage());
            return;
        }
        new MenuConsola(new CajeroAutomatico()).iniciar();
    }
}
