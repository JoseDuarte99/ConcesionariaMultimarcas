package negocio.excepciones;

/**
 * Se lanza cuando se intenta eliminar un estilo de motocicleta que todavía está en uso en el stock.
 */
public class EstiloMotocicletaEnUsoException extends Exception {
    private static final long serialVersionUID = 1L;

    public EstiloMotocicletaEnUsoException(String mensaje) {
        super(mensaje);
    }

    public EstiloMotocicletaEnUsoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

