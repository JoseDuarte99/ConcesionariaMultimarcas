package negocio.excepciones;

/**
 * Se lanza cuando se busca o elimina una carrocerÃƒÂ­a que no existe en el catÃƒÂ¡logo.
 */
public class CarroceriaNoEncontradaException extends Exception {
    private static final long serialVersionUID = 1L;

    public CarroceriaNoEncontradaException(String mensaje) {
        super(mensaje);
    }

    public CarroceriaNoEncontradaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

