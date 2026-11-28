package negocio.modelo;

import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.enums.CondicionVehiculo;
import negocio.modelo.enums.TipoVehiculo;
import negocio.modelo.interfaces.Cotizable;
import negocio.util.FormatoTexto;

/**
 * RepresentaciÃƒÂ³n abstracta de un vehÃƒÂ­culo del stock de la concesionaria.
 *
 * <p>Concentra los atributos comunes a todas las unidades (identificador,
 * marca, modelo, aÃƒÂ±o, color, condiciÃƒÂ³n, kilometraje y valor comercial) y
 * define el contrato polimÃƒÂ³rfico que deben cumplir las subclases concretas.</p>
 *
 * <p>Implementa {@link Cotizable}: el valor comercial base es el almacenado
 * en {@code valorComercial}; las subclases pueden sobrescribir
 * {@link #calcularValorComercial()} si aplican reglas especÃƒÂ­ficas (por ejemplo,
 * depreciaciÃƒÂ³n segÃƒÂºn la condiciÃƒÂ³n).</p>
 *
 * <p>La identidad del vehÃƒÂ­culo estÃƒÂ¡ dada por su {@code identificador}
 * (patente o cÃƒÂ³digo interno), que es inmutable una vez creado el objeto y
 * servirÃƒÂ¡ de clave de igualdad en la Issue #4.</p>
 *
 * <p>Las invariantes de dominio (kilometraje coherente con la condiciÃƒÂ³n,
 * valores no negativos, identificador no vacÃƒÂ­o, etc.) se validan en el
 * constructor y en los mutadores. Un estado invÃƒÂ¡lido se informa lanzando
 * {@link DatoVehiculoInvalidoException}, nunca con un valor centinela.</p>
 */
public abstract class Vehiculo implements Cotizable {

    /** Identificador ÃƒÂºnico del vehÃƒÂ­culo (patente o cÃƒÂ³digo interno). Inmutable. */
    private final String identificador;

    private MarcaVehiculo marca;
    private String modelo;
    private int anio;
    private String color;
    private CondicionVehiculo condicion;
    private int kilometraje;
    private double valorComercial;

    /**
     * Construye un vehÃƒÂ­culo con todos sus atributos comunes.
     *
     * @param identificador   clave de identidad ÃƒÂºnica (patente o cÃƒÂ³digo interno)
     * @param marca           marca comercial
     * @param modelo          modelo comercial
     * @param anio            aÃƒÂ±o de fabricaciÃƒÂ³n
     * @param color           color de la unidad
     * @param condicion       condiciÃƒÂ³n comercial (nuevo/usado)
     * @param kilometraje     kilÃƒÂ³metros recorridos
     * @param valorComercial  valor comercial estimado
     * @throws DatoVehiculoInvalidoException si alguno de los datos viola una invariante del dominio
     */
    protected Vehiculo(String identificador, MarcaVehiculo marca, String modelo, int anio,
                       String color, CondicionVehiculo condicion, int kilometraje,
                       double valorComercial) throws DatoVehiculoInvalidoException {
        validarTextoNoVacio(identificador, "identificador");
        validarNoNulo(marca, "marca");
        validarTextoNoVacio(modelo, "modelo");
        validarAnio(anio);
        validarTextoNoVacio(color, "color");
        validarCondicion(condicion);
        validarKilometraje(condicion, kilometraje);
        validarValorComercial(valorComercial);

        this.identificador = FormatoTexto.aMinusculas(identificador);
        this.marca = marca;
        this.modelo = FormatoTexto.aMinusculas(modelo);
        this.anio = anio;
        this.color = FormatoTexto.aMinusculas(color);
        this.condicion = condicion;
        this.kilometraje = kilometraje;
        this.valorComercial = valorComercial;
    }

    /**
     * Devuelve el identificador ÃƒÂºnico del vehÃƒÂ­culo.
     *
     * @return patente o cÃƒÂ³digo interno
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Devuelve la marca comercial.
     *
     * @return marca
     */
    public MarcaVehiculo getMarca() {
        return marca;
    }

    /**
     * Asigna la marca comercial.
     *
     * @param marca nueva marca
     * @throws DatoVehiculoInvalidoException si la marca es nula o estÃƒÂ¡ vacÃƒÂ­a
     */
    public void setMarca(MarcaVehiculo marca) throws DatoVehiculoInvalidoException {
        validarNoNulo(marca, "marca");
        this.marca = marca;
    }

    /**
     * Devuelve el modelo comercial.
     *
     * @return modelo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Asigna el modelo comercial.
     *
     * @param modelo nuevo modelo
     * @throws DatoVehiculoInvalidoException si el modelo es nulo o estÃƒÂ¡ vacÃƒÂ­o
     */
    public void setModelo(String modelo) throws DatoVehiculoInvalidoException {
        validarTextoNoVacio(modelo, "modelo");
        this.modelo = FormatoTexto.aMinusculas(modelo);
    }

    /**
     * Devuelve el aÃƒÂ±o de fabricaciÃƒÂ³n.
     *
     * @return aÃƒÂ±o
     */
    public int getAnio() {
        return anio;
    }

    /**
     * Asigna el aÃƒÂ±o de fabricaciÃƒÂ³n.
     *
     * @param anio nuevo aÃƒÂ±o
     * @throws DatoVehiculoInvalidoException si el aÃƒÂ±o no es positivo
     */
    public void setAnio(int anio) throws DatoVehiculoInvalidoException {
        validarAnio(anio);
        this.anio = anio;
    }

    /**
     * Devuelve el color de la unidad.
     *
     * @return color
     */
    public String getColor() {
        return color;
    }

    /**
     * Asigna el color de la unidad.
     *
     * @param color nuevo color
     * @throws DatoVehiculoInvalidoException si el color es nulo o estÃƒÂ¡ vacÃƒÂ­o
     */
    public void setColor(String color) throws DatoVehiculoInvalidoException {
        validarTextoNoVacio(color, "color");
        this.color = FormatoTexto.aMinusculas(color);
    }

    /**
     * Devuelve la condiciÃƒÂ³n comercial.
     *
     * @return condiciÃƒÂ³n (nuevo/usado)
     */
    public CondicionVehiculo getCondicion() {
        return condicion;
    }

    /**
     * Asigna la condiciÃƒÂ³n comercial.
     *
     * <p>Si la condiciÃƒÂ³n cambia, se revalida el kilometraje actual para no
     * dejar una unidad NUEVO con kilÃƒÂ³metros o una USADO sin ellos.</p>
     *
     * @param condicion nueva condiciÃƒÂ³n
     * @throws DatoVehiculoInvalidoException si la condiciÃƒÂ³n es nula o el kilometraje actual es incompatible
     */
    public void setCondicion(CondicionVehiculo condicion) throws DatoVehiculoInvalidoException {
        validarCondicion(condicion);
        validarKilometraje(condicion, this.kilometraje);
        this.condicion = condicion;
    }

    /**
     * Devuelve los kilÃƒÂ³metros recorridos.
     *
     * @return kilometraje
     */
    public int getKilometraje() {
        return kilometraje;
    }

    /**
     * Asigna los kilÃƒÂ³metros recorridos.
     *
     * @param kilometraje nuevo kilometraje
     * @throws DatoVehiculoInvalidoException si es negativo o incompatible con la condiciÃƒÂ³n actual
     */
    public void setKilometraje(int kilometraje) throws DatoVehiculoInvalidoException {
        validarKilometraje(this.condicion, kilometraje);
        this.kilometraje = kilometraje;
    }

    /**
     * Devuelve el valor comercial estimado.
     *
     * @return valor comercial
     */
    public double getValorComercial() {
        return valorComercial;
    }

    /**
     * Asigna el valor comercial estimado.
     *
     * @param valorComercial nuevo valor comercial
     * @throws DatoVehiculoInvalidoException si es negativo, NaN o infinito
     */
    public void setValorComercial(double valorComercial) throws DatoVehiculoInvalidoException {
        validarValorComercial(valorComercial);
        this.valorComercial = valorComercial;
    }

    /**
     * Compara dos vehÃƒÂ­culos por su identidad de negocio.
     *
     * <p>Dos vehÃƒÂ­culos son iguales si y solo si son del mismo tipo concreto y
     * comparten el mismo {@code identificador} (patente o cÃƒÂ³digo interno). La
     * comparaciÃƒÂ³n es estricta por clase: un {@code Auto} y una
     * {@code Camioneta} con la misma patente no se consideran iguales.</p>
     *
     * @param obj objeto a comparar
     * @return {@code true} si ambos vehÃƒÂ­culos tienen la misma identidad
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Vehiculo otro = (Vehiculo) obj;
        return Objects.equals(identificador, otro.identificador);
    }

    /**
     * CÃƒÂ³digo hash coherente con {@link #equals(Object)}.
     *
     * <p>Se basa ÃƒÂºnicamente en el {@code identificador}, que es la clave de
     * igualdad.</p>
     *
     * @return cÃƒÂ³digo hash del vehÃƒÂ­culo
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    /**
     * Tipo de vehÃƒÂ­culo segÃƒÂºn la jerarquÃƒÂ­a concreta.
     *
     * @return constante de {@link TipoVehiculo} correspondiente a la subclase
     */
    public abstract TipoVehiculo getTipoVehiculo();

    /**
     * Calcula el valor comercial estimado del vehÃƒÂ­culo.
     *
     * <p>ImplementaciÃƒÂ³n base: devuelve el {@code valorComercial} almacenado.
     * Las subclases pueden sobrescribir este mÃƒÂ©todo para aplicar reglas
     * especÃƒÂ­ficas (por ejemplo, depreciaciÃƒÂ³n por condiciÃƒÂ³n).</p>
     *
     * @return valor comercial estimado, mayor o igual que cero
     */
    @Override
    public double calcularValorComercial() {
        return valorComercial;
    }

    /**
     * Arma la descripciÃƒÂ³n comÃƒÂºn de los atributos compartidos por todas las
     * subclases, para reutilizarla en {@link #toString()} sin duplicar cÃƒÂ³digo.
     *
     * @return texto con los campos comunes del vehÃƒÂ­culo
     */
    protected String descripcionComun() {
        return "identificador=" + FormatoTexto.capitalizarPalabras(identificador)
                + ", marca=" + marca
                + ", modelo=" + FormatoTexto.capitalizarPrimera(modelo)
                + ", anio=" + anio
                + ", color=" + FormatoTexto.capitalizarPrimera(color)
                + ", condicion=" + condicion
                + ", kilometraje=" + kilometraje
                + ", valorComercial=" + FormatoTexto.formatearValor(valorComercial);
    }

    /**
     * Devuelve la ficha tÃƒÂ©cnica completa del vehÃƒÂ­culo.
     *
     * <p>Incluye todos los atributos comunes y se sobrescribe en cada subclase
     * para agregar el campo especÃƒÂ­fico (carrocerÃƒÂ­a o estilo).</p>
     *
     * @return representaciÃƒÂ³n legible del vehÃƒÂ­culo
     */
    @Override
    public String toString() {
        return getTipoVehiculo() + "{" + descripcionComun() + "}";
    }

    /**
     * Verifica que un dato obligatorio no sea nulo.
     *
     * @param valor       dato a validar
     * @param nombreCampo nombre del campo, usado en el mensaje de error
     * @throws DatoVehiculoInvalidoException si el dato es nulo
     */
    protected static void validarNoNulo(Object valor, String nombreCampo)
            throws DatoVehiculoInvalidoException {
        if (valor == null) {
            throw new DatoVehiculoInvalidoException(
                    "El campo " + nombreCampo + " es obligatorio.");
        }
    }

    /**
     * Verifica que un campo de texto tenga contenido significativo.
     *
     * @param valor       texto a validar
     * @param nombreCampo nombre del campo, usado en el mensaje de error
     * @throws DatoVehiculoInvalidoException si el texto es nulo o solo contiene espacios
     */
    private static void validarTextoNoVacio(String valor, String nombreCampo)
            throws DatoVehiculoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoVehiculoInvalidoException(
                    "El campo " + nombreCampo + " no puede estar vacÃƒÂ­o.");
        }
    }

    /**
     * Verifica que el aÃƒÂ±o de fabricaciÃƒÂ³n sea positivo.
     *
     * @param anio aÃƒÂ±o a validar
     * @throws DatoVehiculoInvalidoException si el aÃƒÂ±o no es positivo
     */
    private static void validarAnio(int anio) throws DatoVehiculoInvalidoException {
        if (anio <= 0) {
            throw new DatoVehiculoInvalidoException("El aÃƒÂ±o de fabricaciÃƒÂ³n debe ser positivo.");
        }
    }

    /**
     * Verifica que la condiciÃƒÂ³n comercial estÃƒÂ© presente.
     *
     * @param condicion condiciÃƒÂ³n a validar
     * @throws DatoVehiculoInvalidoException si la condiciÃƒÂ³n es nula
     */
    private static void validarCondicion(CondicionVehiculo condicion)
            throws DatoVehiculoInvalidoException {
        if (condicion == null) {
            throw new DatoVehiculoInvalidoException("La condiciÃƒÂ³n del vehÃƒÂ­culo es obligatoria.");
        }
    }

    /**
     * Verifica la coherencia entre condiciÃƒÂ³n y kilometraje.
     *
     * <p>Una unidad NUEVO debe tener exactamente 0 km; una USADO debe tener
     * kilometraje mayor que cero.</p>
     *
     * @param condicion   condiciÃƒÂ³n comercial vigente
     * @param kilometraje kilÃƒÂ³metros a validar
     * @throws DatoVehiculoInvalidoException si el kilometraje es negativo o no coincide con la condiciÃƒÂ³n
     */
    private static void validarKilometraje(CondicionVehiculo condicion, int kilometraje)
            throws DatoVehiculoInvalidoException {
        if (kilometraje < 0) {
            throw new DatoVehiculoInvalidoException("El kilometraje no puede ser negativo.");
        }
        if (condicion == CondicionVehiculo.NUEVO && kilometraje != 0) {
            throw new DatoVehiculoInvalidoException(
                    "Un vehÃƒÂ­culo NUEVO no puede tener kilometraje mayor que cero.");
        }
        if (condicion == CondicionVehiculo.USADO && kilometraje == 0) {
            throw new DatoVehiculoInvalidoException(
                    "Un vehÃƒÂ­culo USADO debe tener kilometraje mayor que cero.");
        }
    }

    /**
     * Verifica que el valor comercial sea un nÃƒÂºmero finito y no negativo.
     *
     * @param valorComercial valor a validar
     * @throws DatoVehiculoInvalidoException si es negativo, NaN o infinito
     */
    private static void validarValorComercial(double valorComercial)
            throws DatoVehiculoInvalidoException {
        if (Double.isNaN(valorComercial) || Double.isInfinite(valorComercial)
                || valorComercial < 0) {
            throw new DatoVehiculoInvalidoException(
                    "El valor comercial debe ser un nÃƒÂºmero finito mayor o igual que cero.");
        }
    }
}


