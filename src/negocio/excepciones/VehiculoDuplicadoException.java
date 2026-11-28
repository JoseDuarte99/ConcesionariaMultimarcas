package negocio.excepciones;

/**
 * Se lanza cuando se intenta incorporar un vehÃƒÂ­culo cuya identidad ya existe.
 *
 * <p>La identidad estÃƒÂ¡ dada por el identificador inmutable del vehÃƒÂ­culo. La
 * capa de servicio serÃƒÂ¡ responsable de detectar la colisiÃƒÂ³n antes de agregar
 * la unidad al stock.</p>
 */
public class VehiculoDuplicadoException extends Exception {

    /** VersiÃƒÂ³n de la clase para serializaciÃƒÂ³n. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepciÃƒÂ³n con un mensaje descriptivo.
     *
     * @param mensaje explicaciÃƒÂ³n del identificador repetido
     */
    public VehiculoDuplicadoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepciÃƒÂ³n con un mensaje y la causa original.
     *
     * @param mensaje explicaciÃƒÂ³n del identificador repetido
     * @param causa   excepciÃƒÂ³n que originÃƒÂ³ el error
     */
    public VehiculoDuplicadoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}


