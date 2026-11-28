package negocio.modelo;

import java.util.Locale;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.util.FormatoTexto;

/**
 * Representa un estilo comercial de motocicleta.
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
public class EstiloMotocicleta {

    /** Nombre del estilo, ya normalizado a minÃƒÂºsculas. */
    private final String nombre;

    /**
     * Construye un estilo validando su nombre.
     *
     * @param nombre nombre del estilo; no puede ser nulo ni vacÃƒÂ­o
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o solo contiene espacios
     */
    public EstiloMotocicleta(String nombre) throws DatoVehiculoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoVehiculoInvalidoException("El estilo de motocicleta no puede estar vacio.");
        }
        this.nombre = FormatoTexto.aMinusculas(nombre);
    }

    /**
     * Devuelve el nombre del estilo.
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
     * Compara dos estilos por su nombre normalizado.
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
        EstiloMotocicleta otra = (EstiloMotocicleta) obj;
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
     * Devuelve el nombre del estilo en mayÃƒÂºsculas, para mostrar en consola.
     *
     * @return nombre en mayÃƒÂºsculas
     */
    @Override
    public String toString() {
        return FormatoTexto.aMayusculas(nombre);
    }
}

