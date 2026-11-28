package negocio.modelo;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.enums.CondicionVehiculo;
import negocio.modelo.enums.TipoVehiculo;

/**
 * Camioneta (utilitario o vehÃƒÂ­culo de carga liviana).
 *
 * <p>Hereda los atributos comunes de {@link Vehiculo} y agrega el tipo de
 * carrocerÃƒÂ­a, compartido con {@link Auto}.</p>
 */
public class Camioneta extends Vehiculo {

    private Carroceria carroceria;

    /**
     * Construye una camioneta con todos sus atributos.
     *
     * @param identificador   clave de identidad ÃƒÂºnica (patente o cÃƒÂ³digo interno)
     * @param marca           marca comercial
     * @param modelo          modelo comercial
     * @param anio            aÃƒÂ±o de fabricaciÃƒÂ³n
     * @param color           color de la unidad
     * @param condicion       condiciÃƒÂ³n comercial (nuevo/usado)
     * @param kilometraje     kilÃƒÂ³metros recorridos
     * @param valorComercial  valor comercial estimado
     * @param carroceria      tipo de carrocerÃƒÂ­a de la camioneta
     * @throws DatoVehiculoInvalidoException si algÃƒÂºn dato comÃƒÂºn o la carrocerÃƒÂ­a son invÃƒÂ¡lidos
     */
    public Camioneta(String identificador, MarcaVehiculo marca, String modelo, int anio,
                     String color, CondicionVehiculo condicion, int kilometraje,
                     double valorComercial, Carroceria carroceria)
            throws DatoVehiculoInvalidoException {
        super(identificador, marca, modelo, anio, color, condicion, kilometraje, valorComercial);
        validarNoNulo(carroceria, "carroceria");
        this.carroceria = carroceria;
    }

    /**
     * Devuelve el tipo de carrocerÃƒÂ­a.
     *
     * @return carrocerÃƒÂ­a
     */
    public Carroceria getCarroceria() {
        return carroceria;
    }

    /**
     * Asigna el tipo de carrocerÃƒÂ­a.
     *
     * @param carroceria nueva carrocerÃƒÂ­a
     * @throws DatoVehiculoInvalidoException si la carrocerÃƒÂ­a es nula
     */
    public void setCarroceria(Carroceria carroceria) throws DatoVehiculoInvalidoException {
        validarNoNulo(carroceria, "carroceria");
        this.carroceria = carroceria;
    }

    /**
     * Devuelve la ficha tÃƒÂ©cnica completa de la camioneta.
     *
     * @return representaciÃƒÂ³n legible de la camioneta
     */
    @Override
    public String toString() {
        return getTipoVehiculo() + "{" + descripcionComun()
                + ", carroceria=" + carroceria + "}";
    }

    /**
     * Devuelve el tipo de vehÃƒÂ­culo correspondiente a esta subclase.
     *
     * @return {@link TipoVehiculo#CAMIONETA}
     */
    @Override
    public TipoVehiculo getTipoVehiculo() {
        return TipoVehiculo.CAMIONETA;
    }
}


