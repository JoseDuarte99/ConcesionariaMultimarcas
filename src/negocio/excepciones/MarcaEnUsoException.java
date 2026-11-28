package negocio.excepciones;

/**
 * Se lanza cuando se intenta eliminar una marca que todavÃƒÂ­a estÃƒÂ¡ en uso en el stock.
 */
public class MarcaEnUsoException extends Exception {
    private static final long serialVersionUID = 1L;

    public MarcaEnUsoException(String mensaje) {
        super(mensaje);
    }

    public MarcaEnUsoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

