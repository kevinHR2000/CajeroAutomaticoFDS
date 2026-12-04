package cajero.ui;

import cajero.estado.CajeroAutomatico;
import cajero.excepciones.CajeroException;
import cajero.excepciones.DatoInvalidoException;
import cajero.excepciones.PinIncorrectoException;
import cajero.modelo.Transaccion;
import cajero.util.Formato;
import cajero.util.Validador;

import java.util.List;
import java.util.Scanner;

/**
 * Interfaz de consola. Solo lee datos y muestra resultados: toda la lógica
 * está en el cajero y sus estados. El menú es siempre el mismo; es el estado
 * del cajero quien decide si cada opción está permitida.
 */
public class MenuConsola {
    private final CajeroAutomatico cajero;
    private final Scanner entrada = new Scanner(System.in);

    public MenuConsola(CajeroAutomatico cajero) {
        this.cajero = cajero;
    }

    public void iniciar() {
        System.out.println("=== CAJERO AUTOMÁTICO ===");
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            try {
                salir = procesarOpcion(leer("Elija una opción: "));
            } catch (CajeroException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
        System.out.println("Gracias por usar el cajero. ¡Hasta pronto!");
    }

    private void mostrarMenu() {
        System.out.println("\nEstado del cajero: " + cajero.getNombreEstado());
        System.out.println("1. Insertar tarjeta");
        System.out.println("2. Consultar saldo");
        System.out.println("3. Depositar");
        System.out.println("4. Retirar");
        System.out.println("5. Ver movimientos");
        System.out.println("6. Retirar tarjeta");
        System.out.println("0. Salir");
    }

    /** @return true si el usuario eligió salir del programa */
    private boolean procesarOpcion(String opcion) throws CajeroException {
        switch (opcion.trim()) {
            case "1":
                cajero.insertarTarjeta(leer("Número de tarjeta (4 dígitos): "));
                pedirPin();
                break;
            case "2":
                System.out.println("Saldo disponible: " + Formato.dinero(cajero.consultarSaldo()));
                break;
            case "3":
                mostrar("Depósito realizado", cajero.depositar(leerMonto("Monto a depositar: ")));
                break;
            case "4":
                mostrar("Retiro realizado", cajero.retirar(leerMonto("Monto a retirar: ")));
                break;
            case "5":
                mostrarMovimientos(cajero.verMovimientos());
                break;
            case "6":
                cajero.retirarTarjeta();
                System.out.println("Tarjeta retirada. Sesión finalizada.");
                break;
            case "0":
                return true;
            default:
                throw new DatoInvalidoException("Opción no válida. Elija un número del menú.");
        }
        return false;
    }

    /** Tras insertar la tarjeta se pide el PIN enseguida, hasta acertar, cancelar o bloquear la tarjeta. */
    private void pedirPin() throws CajeroException {
        System.out.println("Tarjeta aceptada.");
        while (true) {
            String pin = leer("PIN (4 dígitos, 0 para cancelar): ");
            if (pin.trim().equals("0")) {
                cajero.retirarTarjeta();
                System.out.println("Operación cancelada. Tarjeta retirada.");
                return;
            }
            try {
                cajero.ingresarPin(pin);
                System.out.println("Acceso concedido.");
                return;
            } catch (PinIncorrectoException | DatoInvalidoException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private double leerMonto(String mensaje) throws DatoInvalidoException {
        return Validador.convertirMonto(leer(mensaje));
    }

    private void mostrar(String titulo, Transaccion transaccion) {
        System.out.println(titulo + ": " + transaccion);
    }

    private void mostrarMovimientos(List<Transaccion> movimientos) {
        if (movimientos.isEmpty()) {
            System.out.println("Aún no hay movimientos en esta cuenta.");
            return;
        }
        movimientos.forEach(System.out::println);
    }

    /** Lee una línea; si la entrada termina, devuelve "0" para cerrar el programa sin errores. */
    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.hasNextLine() ? entrada.nextLine() : "0";
    }
}
