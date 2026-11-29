package negocio.excepciones;

/**
 * Se lanza cuando se intenta registrar una marca que ya existe en el catálogo.
 */
public class MarcaDuplicadaException extends Exception {

    /** Versión de la clase para serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción con un mensaje descriptivo.
     *
     * @param mensaje explicación del error
     */
    public MarcaDuplicadaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepción con un mensaje y la causa original.
     *
     * @param mensaje explicación del error
     * @param causa   excepción que originó el error
     */
    public MarcaDuplicadaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

