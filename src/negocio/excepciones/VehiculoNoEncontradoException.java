package negocio.excepciones;

/**
 * Se lanza cuando una bÃƒÂºsqueda o modificaciÃƒÂ³n no encuentra al vehÃƒÂ­culo pedido.
 *
 * <p>La capa de servicio serÃƒÂ¡ responsable de lanzarla al consultar por un
 * identificador inexistente en el stock.</p>
 */
public class VehiculoNoEncontradoException extends Exception {

    /** VersiÃƒÂ³n de la clase para serializaciÃƒÂ³n. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepciÃƒÂ³n con un mensaje descriptivo.
     *
     * @param mensaje explicaciÃƒÂ³n de la bÃƒÂºsqueda fallida
     */
    public VehiculoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepciÃƒÂ³n con un mensaje y la causa original.
     *
     * @param mensaje explicaciÃƒÂ³n de la bÃƒÂºsqueda fallida
     * @param causa   excepciÃƒÂ³n que originÃƒÂ³ el error
     */
    public VehiculoNoEncontradoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}


