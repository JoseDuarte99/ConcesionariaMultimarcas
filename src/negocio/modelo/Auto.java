package negocio.modelo;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.enums.CondicionVehiculo;
import negocio.modelo.enums.TipoVehiculo;

/**
 * AutomÃƒÂ³vil de pasajeros.
 *
 * <p>Hereda los atributos comunes de {@link Vehiculo} y agrega el tipo de
 * carrocerÃƒÂ­a, que es propio de esta categorÃƒÂ­a.</p>
 */
public class Auto extends Vehiculo {

    private Carroceria carroceria;

    /**
     * Construye un automÃƒÂ³vil con todos sus atributos.
     *
     * @param identificador   clave de identidad ÃƒÂºnica (patente o cÃƒÂ³digo interno)
     * @param marca           marca comercial
     * @param modelo          modelo comercial
     * @param anio            aÃƒÂ±o de fabricaciÃƒÂ³n
     * @param color           color de la unidad
     * @param condicion       condiciÃƒÂ³n comercial (nuevo/usado)
     * @param kilometraje     kilÃƒÂ³metros recorridos
     * @param valorComercial  valor comercial estimado
     * @param carroceria      tipo de carrocerÃƒÂ­a del automÃƒÂ³vil
     * @throws DatoVehiculoInvalidoException si algÃƒÂºn dato comÃƒÂºn o la carrocerÃƒÂ­a son invÃƒÂ¡lidos
     */
    public Auto(String identificador, MarcaVehiculo marca, String modelo, int anio,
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
     * Devuelve la ficha tÃƒÂ©cnica completa del automÃƒÂ³vil.
     *
     * @return representaciÃƒÂ³n legible del automÃƒÂ³vil
     */
    @Override
    public String toString() {
        return getTipoVehiculo() + "{" + descripcionComun()
                + ", carroceria=" + carroceria + "}";
    }

    /**
     * Devuelve el tipo de vehÃƒÂ­culo correspondiente a esta subclase.
     *
     * @return {@link TipoVehiculo#AUTO}
     */
    @Override
    public TipoVehiculo getTipoVehiculo() {
        return TipoVehiculo.AUTO;
    }
}


