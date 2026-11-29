package negocio.modelo;

import java.util.Locale;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.util.FormatoTexto;

/**
 * Representa un tipo de carrocería aplicable a automóviles y camionetas.
 *
 * <p>Se distingue por su nombre, que no puede ser nulo ni estar vacío. La
 * igualdad y el código hash se calculan de forma insensible a mayúsculas y
 * minúsculas (y sin espacios periféricos), de modo que dos valores con el
 * mismo nombre en distinta capitalización se consideren duplicados en el
 * catálogo.</p>
 *
 * <p>Es una entidad de valor: su identidad está dada únicamente por el nombre
 * normalizado, por lo que es apta para usarse como elemento de un
 * {@link java.util.Set} y como clave de comparación.</p>
 */
public class Carroceria {

    /** Nombre del tipo de carrocería, ya normalizado a minúsculas. */
    private final String nombre;

    /**
     * Construye una carrocería validando su nombre.
     *
     * @param nombre nombre de la carrocería; no puede ser nulo ni vacío
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o solo contiene espacios
     */
    public Carroceria(String nombre) throws DatoVehiculoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoVehiculoInvalidoException("La carroceria no puede estar vacia.");
        }
        this.nombre = FormatoTexto.aMinusculas(nombre);
    }

    /**
     * Devuelve el nombre de la carrocería.
     *
     * @return nombre recortado y en minúsculas
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la forma normalizada del nombre, usada para comparaciones e
     * igualdad insensible a mayúsculas.
     *
     * @return nombre en minúsculas y sin espacios periféricos
     */
    private String normalizado() {
        return nombre.toLowerCase(Locale.ROOT);
    }

    /**
     * Compara dos carrocerías por su nombre normalizado.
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
     * Código hash coherente con {@link #equals(Object)}.
     *
     * @return código hash del nombre normalizado
     */
    @Override
    public int hashCode() {
        return Objects.hashCode(normalizado());
    }

    /**
     * Devuelve el nombre de la carrocería en mayúsculas, para mostrar en consola.
     *
     * @return nombre en mayúsculas
     */
    @Override
    public String toString() {
        return FormatoTexto.aMayusculas(nombre);
    }
}

