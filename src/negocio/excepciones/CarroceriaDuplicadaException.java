package negocio.excepciones;

/**
 * Se lanza cuando se intenta registrar una carrocería que ya existe en el catálogo.
 */
public class CarroceriaDuplicadaException extends Exception {
    private static final long serialVersionUID = 1L;

    public CarroceriaDuplicadaException(String mensaje) {
        super(mensaje);
    }

    public CarroceriaDuplicadaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

