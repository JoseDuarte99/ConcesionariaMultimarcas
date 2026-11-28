package negocio.modelo;

import java.util.Locale;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.util.FormatoTexto;

/**
 * Representa un tipo de carrocerÃƒÂ­a aplicable a automÃƒÂ³viles y camionetas.
 *
 * <p>Se distingue por su nombre, que no puede ser nulo ni estar vacÃƒÂ­o. La
 * igualdad y el cÃƒÂ³digo hash se calculan de forma insensible a mayÃƒÂºsculas y
 * minÃƒÂºsculas (y sin espacios perifÃƒÂ©ricos), de modo que dos valores con el
 * mismo nombre en distinta capitalizaciÃƒÂ³n se consideren duplicados en el
 * catÃƒÂ¡logo.</p>
 *
 * <p>Es una entidad de valor: su identidad estÃƒÂ¡ dada ÃƒÂºnicamente por el nombre
 * normalizado, por lo que es apta para usarse como elemento de un
 * {@link java.util.Set} y como clave de comparaciÃƒÂ³n.</p>
 */
public class Carroceria {

    /** Nombre del tipo de carrocerÃƒÂ­a, ya normalizado a minÃƒÂºsculas. */
    private final String nombre;

    /**
     * Construye una carrocerÃƒÂ­a validando su nombre.
     *
     * @param nombre nombre de la carrocerÃƒÂ­a; no puede ser nulo ni vacÃƒÂ­o
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o solo contiene espacios
     */
    public Carroceria(String nombre) throws DatoVehiculoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoVehiculoInvalidoException("La carroceria no puede estar vacia.");
        }
        this.nombre = FormatoTexto.aMinusculas(nombre);
    }

    /**
     * Devuelve el nombre de la carrocerÃƒÂ­a.
     *
     * @return nombre recortado y en minÃƒÂºsculas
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
     * Compara dos carrocerÃƒÂ­as por su nombre normalizado.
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
        Carroceria otra = (Carroceria) obj;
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
     * Devuelve el nombre de la carrocerÃƒÂ­a en mayÃƒÂºsculas, para mostrar en consola.
     *
     * @return nombre en mayÃƒÂºsculas
     */
    @Override
    public String toString() {
        return FormatoTexto.aMayusculas(nombre);
    }
}

