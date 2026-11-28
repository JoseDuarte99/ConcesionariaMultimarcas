package negocio.modelo.enums;

/**
 * Tipos de vehÃƒÂ­culos comercializados por la concesionaria.
 *
 * <p>Se trata de una categorÃƒÂ­a cerrada: no admite valores nuevos en tiempo de
 * ejecuciÃƒÂ³n. Las subclases concretas de {@code Vehiculo} se corresponden con
 * estas constantes.</p>
 */
public enum TipoVehiculo {

    /** VehÃƒÂ­culo de pasajeros. */
    AUTO,

    /** Utilitario o vehÃƒÂ­culo de carga liviana. */
    CAMIONETA,

    /** VehÃƒÂ­culo de dos ruedas. */
    MOTOCICLETA
}


