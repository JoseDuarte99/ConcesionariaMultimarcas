package negocio.modelo;

import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.util.FormatoTexto;

/**
 * Representa una marca comercial de vehÃƒÂ­culos del catÃƒÂ¡logo de la concesionaria.
 *
 * <p>Se distingue por su nombre, que no puede ser nulo ni estar vacÃƒÂ­o. La
 * igualdad y el cÃƒÂ³digo hash se calculan de forma insensible a mayÃƒÂºsculas y
 * minÃƒÂºsculas (y sin espacios perifÃƒÂ©ricos), de modo que dos marcas con el mismo
 * nombre en distinta capitalizaciÃƒÂ³n se consideren duplicadas en el catÃƒÂ¡logo.</p>
 *
 * <p>Es una entidad de valor: su identidad estÃƒÂ¡ dada ÃƒÂºnicamente por el nombre
 * normalizado, por lo que es apta para usarse como elemento de un
 * {@link java.util.Set} y como clave de comparaciÃƒÂ³n.</p>
 *
 * <p><b>PatrÃƒÂ³n POJO / JavaBean parcial:</b> implementa {@link Serializable} y
 * ofrece un constructor sin argumentos. Se omiten setters para mantener la
 * inmutabilidad del valor. La serializaciÃƒÂ³n no se utiliza en la prÃƒÂ¡ctica:
 * la persistencia se realiza en archivos de texto (data/marcas.txt), por lo
 * que Serializable no cumple ninguna funciÃƒÂ³n operativa.</p>
 */
public class MarcaVehiculo implements Serializable {

    /** Versión de la clase para serialización. */
    private static final long serialVersionUID = 1L;

    /** Nombre comercial de la marca, ya recortado. */
    private final String nombre;

    /**
     * Constructor sin argumentos requerido por el contrato JavaBean.
     *
     * <p>Inicializa el nombre con cadena vacía. No usar para crear marcas
     * válidas; usar {@link #MarcaVehiculo(String)}. Se incluye únicamente para
     * cumplir el contrato formal JavaBean; la serialización no se utiliza en la
     * práctica porque la persistencia se realiza en archivos de texto.</p>
     */
    public MarcaVehiculo() {
        this.nombre = "";
    }

    /**
     * Construye una marca validando su nombre.
     *
     * @param nombre nombre de la marca; no puede ser nulo ni vacÃƒÂ­o
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o solo contiene espacios
     */
    public MarcaVehiculo(String nombre) throws DatoVehiculoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoVehiculoInvalidoException("La marca no puede estar vacÃƒÂ­a.");
        }
        this.nombre = FormatoTexto.aMinusculas(nombre);
    }

    /**
     * Devuelve el nombre comercial de la marca.
     *
     * @return nombre recortado
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la forma normalizada del nombre, usada para comparaciones e
     * igualdad insensible a mayÃƒÂºsculas.
     *
     * @return nombre en minÃƒÂºsculas y sin espacios perifÃƒÂ©ricos
     */
    private String normalizado() {
        return nombre.toLowerCase(Locale.ROOT);
    }

    /**
     * Compara dos marcas por su nombre normalizado.
     *
     * @param obj objeto a comparar
     * @return {@code true} si ambos tienen el mismo nombre normalizado
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MarcaVehiculo otra = (MarcaVehiculo) obj;
        return Objects.equals(normalizado(), otra.normalizado());
    }

    /**
     * CÃƒÂ³digo hash coherente con {@link #equals(Object)}.
     *
     * @return cÃƒÂ³digo hash del nombre normalizado
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(normalizado());
    }

    /**
     * Devuelve el nombre comercial de la marca.
     *
     * @return nombre de la marca
     */
    @Override
    public String toString() {
        return FormatoTexto.aMayusculas(nombre);
    }
}

