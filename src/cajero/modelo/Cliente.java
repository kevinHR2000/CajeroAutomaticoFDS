package cajero.modelo;

import cajero.excepciones.DatoInvalidoException;
import cajero.util.Validador;

/** Representa a la persona titular de una cuenta bancaria. */
public class Cliente {
    private final String nombre;
    private final String dni;

    public Cliente(String nombre, String dni) throws DatoInvalidoException {
        this.nombre = Validador.validarTextoNoVacio(nombre, "nombre");
        this.dni = Validador.validarDni(dni);
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }
}
