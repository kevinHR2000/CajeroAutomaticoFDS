package cajero.banco;

import cajero.excepciones.DatoInvalidoException;
import cajero.modelo.Tarjeta;
import cajero.util.Validador;

import java.util.HashMap;
import java.util.Map;

/**
 * PATRÓN SINGLETON (creacional).
 * Solo debe existir UN banco con el registro de tarjetas; si hubiera varias
 * instancias, el cajero podría consultar datos distintos e inconsistentes.
 */
public final class Banco {
    // Instancia única, creada al cargar la clase (segura ante hilos).
    private static final Banco INSTANCIA = new Banco();

    private final Map<String, Tarjeta> tarjetas = new HashMap<>();

    // Constructor privado: nadie fuera de la clase puede hacer "new Banco()".
    private Banco() {
    }

    public static Banco getInstancia() {
        return INSTANCIA;
    }

    public void registrarTarjeta(Tarjeta tarjeta) throws DatoInvalidoException {
        if (tarjeta == null) {
            throw new DatoInvalidoException("No se puede registrar una tarjeta nula.");
        }
        if (tarjetas.containsKey(tarjeta.getNumero())) {
            throw new DatoInvalidoException("La tarjeta " + tarjeta.getNumero() + " ya está registrada.");
        }
        tarjetas.put(tarjeta.getNumero(), tarjeta);
    }

    public Tarjeta buscarTarjeta(String numero) throws DatoInvalidoException {
        String numeroValido = Validador.validarNumeroTarjeta(numero);
        Tarjeta tarjeta = tarjetas.get(numeroValido);
        if (tarjeta == null) {
            throw new DatoInvalidoException("La tarjeta no está registrada en el banco.");
        }
        return tarjeta;
    }
}
