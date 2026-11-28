package negocio.modelo.enums;

/**
 * CondiciÃƒÂ³n comercial de un vehÃƒÂ­culo dentro del stock.
 *
 * <p>Permite expresar de forma explÃƒÂ­cita si la unidad es nueva o usada, sin
 * depender de convenciones implÃƒÂ­citas sobre el kilometraje.</p>
 */
public enum CondicionVehiculo {

    /** Unidad nueva, sin kilometraje de uso. */
    NUEVO,

    /** Unidad usada, con kilometraje de uso mayor que cero. */
    USADO
}


