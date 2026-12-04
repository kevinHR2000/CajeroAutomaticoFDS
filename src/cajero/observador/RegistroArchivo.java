package cajero.observador;

import cajero.modelo.Cuenta;
import cajero.modelo.Transaccion;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Observer concreto: escribe cada movimiento en un archivo de texto plano,
 * de modo que quede un registro persistente de la operación.
 * Usa únicamente clases estándar de java.io (sin librerías externas).
 */
public class RegistroArchivo implements ObservadorTransaccion {
    private final File archivo;

    public RegistroArchivo(String nombreArchivo) {
        this.archivo = new File(nombreArchivo).getAbsoluteFile();
    }

    @Override
    public void alOcurrir(Cuenta cuenta, Transaccion transaccion) {
        // try-with-resources: cierra el archivo aunque ocurra un error.
        try (PrintWriter escritor = new PrintWriter(new FileWriter(archivo, true))) {
            escritor.println(cuenta.getNumero() + " | " + transaccion);
            System.out.println("[LOG] Movimiento guardado en: " + archivo.getAbsolutePath());
        } catch (IOException e) {
            // No interrumpe la operación del cajero: solo informa que el log falló.
            System.out.println("[AVISO] No se pudo escribir el movimiento en " + archivo.getAbsolutePath());
        }
    }
}
