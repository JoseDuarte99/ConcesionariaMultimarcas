package negocio.excepciones;

/**
 * Se lanza cuando se intenta registrar una marca que ya existe en el catÃƒÂ¡logo.
 */
public class MarcaDuplicadaException extends Exception {

    /** VersiÃƒÂ³n de la clase para serializaciÃƒÂ³n. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepciÃƒÂ³n con un mensaje descriptivo.
     *
     * @param mensaje explicaciÃƒÂ³n del error
     */
    public MarcaDuplicadaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepciÃƒÂ³n con un mensaje y la causa original.
     *
     * @param mensaje explicaciÃƒÂ³n del error
     * @param causa   excepciÃƒÂ³n que originÃƒÂ³ el error
     */
    public MarcaDuplicadaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

