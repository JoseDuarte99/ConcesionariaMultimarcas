package negocio.excepciones;

/**
 * Se lanza cuando se busca o elimina un estilo de motocicleta que no existe en el catÃƒÂ¡logo.
 */
public class EstiloMotocicletaNoEncontradaException extends Exception {
    private static final long serialVersionUID = 1L;

    public EstiloMotocicletaNoEncontradaException(String mensaje) {
        super(mensaje);
    }

    public EstiloMotocicletaNoEncontradaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

