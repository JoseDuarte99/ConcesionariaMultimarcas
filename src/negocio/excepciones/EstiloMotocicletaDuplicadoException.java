package negocio.excepciones;

/**
 * Se lanza cuando se intenta registrar un estilo de motocicleta que ya existe en el catálogo.
 */
public class EstiloMotocicletaDuplicadoException extends Exception {
    private static final long serialVersionUID = 1L;

    public EstiloMotocicletaDuplicadoException(String mensaje) {
        super(mensaje);
    }

    public EstiloMotocicletaDuplicadoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

