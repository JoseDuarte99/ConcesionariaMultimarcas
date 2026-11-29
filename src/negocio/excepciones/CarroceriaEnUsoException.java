package negocio.excepciones;

/**
 * Se lanza cuando se intenta eliminar una carrocería que todavía está en uso en el stock.
 */
public class CarroceriaEnUsoException extends Exception {
    private static final long serialVersionUID = 1L;

    public CarroceriaEnUsoException(String mensaje) {
        super(mensaje);
    }

    public CarroceriaEnUsoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

