package negocio.excepciones;

/**
 * Se lanza cuando se busca o elimina una marca que no existe en el catálogo.
 */
public class MarcaNoEncontradaException extends Exception {

    /** Versión de la clase para serialización. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepción con un mensaje descriptivo.
     *
     * @param mensaje explicación del error
     */
    public MarcaNoEncontradaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepción con un mensaje y la causa original.
     *
     * @param mensaje explicación del error
     * @param causa   excepción que originó el error
     */
    public MarcaNoEncontradaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

