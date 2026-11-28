package negocio.excepciones;

/**
 * Se lanza cuando se busca o elimina una marca que no existe en el catÃƒÂ¡logo.
 */
public class MarcaNoEncontradaException extends Exception {

    /** VersiÃƒÂ³n de la clase para serializaciÃƒÂ³n. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepciÃƒÂ³n con un mensaje descriptivo.
     *
     * @param mensaje explicaciÃƒÂ³n del error
     */
    public MarcaNoEncontradaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepciÃƒÂ³n con un mensaje y la causa original.
     *
     * @param mensaje explicaciÃƒÂ³n del error
     * @param causa   excepciÃƒÂ³n que originÃƒÂ³ el error
     */
    public MarcaNoEncontradaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

