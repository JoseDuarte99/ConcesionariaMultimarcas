package negocio.modelo;

import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.util.FormatoTexto;

/**
 * Representa una marca comercial de vehículos del catálogo de la concesionaria.
 *
 * <p>Se distingue por su nombre, que no puede ser nulo ni estar vacío. La
 * igualdad y el código hash se calculan de forma insensible a mayúsculas y
 * minúsculas (y sin espacios periféricos), de modo que dos marcas con el mismo
 * nombre en distinta capitalización se consideren duplicadas en el catálogo.</p>
 *
 * <p>Es una entidad de valor: su identidad está dada únicamente por el nombre
 * normalizado, por lo que es apta para usarse como elemento de un
 * {@link java.util.Set} y como clave de comparación.</p>
 *
 * <p><b>Patrón POJO / JavaBean parcial:</b> implementa {@link Serializable} y
 * ofrece un constructor sin argumentos. Se omiten setters para mantener la
 * inmutabilidad del valor. La serialización no se utiliza en la práctica:
 * la persistencia se realiza en archivos de texto (data/marcas.txt), por lo
 * que Serializable no cumple ninguna función operativa.</p>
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
     * @param nombre nombre de la marca; no puede ser nulo ni vacío
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o solo contiene espacios
     */
    public MarcaVehiculo(String nombre) throws DatoVehiculoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoVehiculoInvalidoException("La marca no puede estar vacía.");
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
     * igualdad insensible a mayúsculas.
     *
     * @return nombre en minúsculas y sin espacios periféricos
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
     * Código hash coherente con {@link #equals(Object)}.
     *
     * @return código hash del nombre normalizado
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

