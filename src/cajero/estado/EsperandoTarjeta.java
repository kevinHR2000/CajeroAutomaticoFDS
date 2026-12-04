package cajero.estado;

import cajero.banco.Banco;
import cajero.excepciones.CajeroException;
import cajero.excepciones.TarjetaBloqueadaException;
import cajero.modelo.Tarjeta;

/** State concreto: el cajero está libre y solo acepta que se inserte una tarjeta. */
public class EsperandoTarjeta implements EstadoCajero {

    @Override
    public String getNombre() {
        return "Esperando tarjeta";
    }

    @Override
    public String getAyuda() {
        return "Primero debe insertar su tarjeta.";
    }

    @Override
    public void insertarTarjeta(CajeroAutomatico cajero, String numeroTarjeta) throws CajeroException {
        Tarjeta tarjeta = Banco.getInstancia().buscarTarjeta(numeroTarjeta); // <- Singleton
        if (tarjeta.estaBloqueada()) {
            throw new TarjetaBloqueadaException("La tarjeta está bloqueada. Comuníquese con su banco.");
        }
        cajero.setTarjetaActual(tarjeta);
        cajero.setEstado(new EsperandoPin());
    }
}
