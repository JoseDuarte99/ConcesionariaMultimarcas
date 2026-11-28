package negocio.excepciones;

/**
 * Se lanza cuando un dato de un vehÃƒÂ­culo no respeta una invariante del dominio.
 *
 * <p>Ejemplos: identificador vacÃƒÂ­o, aÃƒÂ±o invÃƒÂ¡lido, kilometraje incompatible con
 * la condiciÃƒÂ³n o valor comercial negativo. Se lanza desde el modelo o el
 * servicio y se traduce a un mensaje claro en la capa DiseÃƒÂ±o.</p>
 */
public class DatoVehiculoInvalidoException extends Exception {

    /** VersiÃƒÂ³n de la clase para serializaciÃƒÂ³n. */
    private static final long serialVersionUID = 1L;

    /**
     * Construye la excepciÃƒÂ³n con un mensaje descriptivo.
     *
     * @param mensaje explicaciÃƒÂ³n del dato invÃƒÂ¡lido
     */
    public DatoVehiculoInvalidoException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye la excepciÃƒÂ³n con un mensaje y la causa original.
     *
     * @param mensaje explicaciÃƒÂ³n del dato invÃƒÂ¡lido
     * @param causa   excepciÃƒÂ³n que originÃƒÂ³ el error, por ejemplo un fallo de parseo
     */
    public DatoVehiculoInvalidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}


