package negocio.modelo.interfaces;

/**
 * Contrato de comportamiento para vehÃƒÂ­culos susceptibles de cotizaciÃƒÂ³n.
 *
 * <p>La interfaz define quÃƒÂ© debe saber hacer una entidad del dominio, sin
 * indicar cÃƒÂ³mo lo hace. Las subclases concretas de {@code Vehiculo} serÃƒÂ¡n
 * las responsables de implementar el cÃƒÂ¡lculo.</p>
 */
public interface Cotizable {

    /**
     * Calcula el valor comercial estimado del vehÃƒÂ­culo.
     *
     * @return valor comercial estimado, mayor o igual que cero
     */
    double calcularValorComercial();
}


