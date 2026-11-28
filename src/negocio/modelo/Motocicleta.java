package negocio.modelo;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.enums.CondicionVehiculo;
import negocio.modelo.enums.TipoVehiculo;

/**
 * Motocicleta.
 *
 * <p>Hereda los atributos comunes de {@link Vehiculo} y agrega el estilo de
 * motocicleta, que es propio de esta categorÃƒÂ­a.</p>
 */
public class Motocicleta extends Vehiculo {

    private EstiloMotocicleta estilo;

    /**
     * Construye una motocicleta con todos sus atributos.
     *
     * @param identificador   clave de identidad ÃƒÂºnica (patente o cÃƒÂ³digo interno)
     * @param marca           marca comercial
     * @param modelo          modelo comercial
     * @param anio            aÃƒÂ±o de fabricaciÃƒÂ³n
     * @param color           color de la unidad
     * @param condicion       condiciÃƒÂ³n comercial (nuevo/usado)
     * @param kilometraje     kilÃƒÂ³metros recorridos
     * @param valorComercial  valor comercial estimado
     * @param estilo          estilo de la motocicleta
     * @throws DatoVehiculoInvalidoException si algÃƒÂºn dato comÃƒÂºn o el estilo son invÃƒÂ¡lidos
     */
    public Motocicleta(String identificador, MarcaVehiculo marca, String modelo, int anio,
                       String color, CondicionVehiculo condicion, int kilometraje,
                       double valorComercial, EstiloMotocicleta estilo)
            throws DatoVehiculoInvalidoException {
        super(identificador, marca, modelo, anio, color, condicion, kilometraje, valorComercial);
        validarNoNulo(estilo, "estilo");
        this.estilo = estilo;
    }

    /**
     * Devuelve el estilo de la motocicleta.
     *
     * @return estilo
     */
    public EstiloMotocicleta getEstilo() {
        return estilo;
    }

    /**
     * Asigna el estilo de la motocicleta.
     *
     * @param estilo nuevo estilo
     * @throws DatoVehiculoInvalidoException si el estilo es nulo
     */
    public void setEstilo(EstiloMotocicleta estilo) throws DatoVehiculoInvalidoException {
        validarNoNulo(estilo, "estilo");
        this.estilo = estilo;
    }

    /**
     * Devuelve la ficha tÃƒÂ©cnica completa de la motocicleta.
     *
     * @return representaciÃƒÂ³n legible de la motocicleta
     */
    @Override
    public String toString() {
        return getTipoVehiculo() + "{" + descripcionComun()
                + ", estilo=" + estilo + "}";
    }

    /**
     * Devuelve el tipo de vehÃƒÂ­culo correspondiente a esta subclase.
     *
     * @return {@link TipoVehiculo#MOTOCICLETA}
     */
    @Override
    public TipoVehiculo getTipoVehiculo() {
        return TipoVehiculo.MOTOCICLETA;
    }
}


