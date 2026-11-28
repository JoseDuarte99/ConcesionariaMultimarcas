package negocio.servicio;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import negocio.excepciones.CarroceriaDuplicadaException;
import negocio.excepciones.CarroceriaEnUsoException;
import negocio.excepciones.CarroceriaNoEncontradaException;
import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.Carroceria;
import negocio.persistencia.RepositorioCarrocerias;

/**
 * Gestiona el catÃƒÂ¡logo de carrocerÃƒÂ­as de vehÃƒÂ­culos en memoria y en disco.
 *
 * <p>Mantiene un {@link LinkedHashSet} en memoria para evitar duplicados y
 * conservar el orden de inserciÃƒÂ³n. La persistencia se delega en
 * {@link RepositorioCarrocerias}. No lee ni escribe por consola.</p>
 */
public class CarroceriaService {

    /** Repositorio de persistencia de las carrocerÃƒÂ­as. */
    private final RepositorioCarrocerias repositorio;

    /** CatÃƒÂ¡logo en memoria, sin duplicados y con orden de inserciÃƒÂ³n. */
    private final Set<Carroceria> carrocerias;

    /** Servicio de stock, usado para bloquear el borrado de carrocerÃƒÂ­as en uso. */
    private StockService stockService;

    /**
     * Crea el servicio usando la ruta por defecto {@code data/carroceria.txt}.
     */
    public CarroceriaService() {
        this(Path.of("data", "carroceria.txt"));
    }

    /**
     * Crea el servicio con una ruta de archivo configurable.
     *
     * @param archivo ruta del archivo de carrocerÃƒÂ­as; no puede ser nula
     */
    public CarroceriaService(Path archivo) {
        this.repositorio = new RepositorioCarrocerias(archivo);
        this.carrocerias = new LinkedHashSet<>();
    }

    /**
     * Inyecta el servicio de stock, usado para bloquear el borrado de
     * carrocerÃƒÂ­as que todavÃƒÂ­a estÃƒÂ¡n en uso.
     *
     * @param stockService servicio de stock; puede ser nulo para desactivar el bloqueo
     */
    public void setStockService(StockService stockService) {
        this.stockService = stockService;
    }

    /**
     * Carga las carrocerÃƒÂ­as desde el archivo a memoria, recreando el catÃƒÂ¡logo.
     *
     * @throws IOException si falla la lectura o la creaciÃƒÂ³n del archivo
     */
    public void cargar() throws IOException {
        repositorio.asegurarArchivo();
        carrocerias.clear();
        for (Carroceria valor : repositorio.leerTodos()) {
            carrocerias.add(valor);
        }
    }

    /**
     * Devuelve una vista no modificable del catÃƒÂ¡logo en memoria.
     *
     * @return conjunto inmodificable de carrocerÃƒÂ­as
     */
    public Set<Carroceria> obtenerCarrocerias() {
        return Collections.unmodifiableSet(carrocerias);
    }

    /**
     * Devuelve una copia del catÃƒÂ¡logo como lista, ÃƒÂºtil para menÃƒÂºs numerados.
     *
     * @return lista nueva con las carrocerÃƒÂ­as en orden de inserciÃƒÂ³n
     */
    public List<Carroceria> listarCarrocerias() {
        return new ArrayList<>(carrocerias);
    }

    /**
     * Agrega una nueva carrocerÃƒÂ­a al catÃƒÂ¡logo y la persiste.
     *
     * @param nombre nombre de la carrocerÃƒÂ­a a agregar
     * @return la carrocerÃƒÂ­a creada
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o vacÃƒÂ­o
     * @throws CarroceriaDuplicadaException  si la carrocerÃƒÂ­a ya existe
     * @throws IOException                  si falla la persistencia
     */
    public Carroceria agregar(String nombre)
            throws DatoVehiculoInvalidoException, CarroceriaDuplicadaException, IOException {
        Carroceria valor = new Carroceria(nombre);
        if (!carrocerias.add(valor)) {
            throw new CarroceriaDuplicadaException("Ya existe la carroceria " + valor.getNombre() + ".");
        }
        try {
            repositorio.append(valor);
        } catch (IOException causa) {
            carrocerias.remove(valor);
            throw causa;
        }
        return valor;
    }

    /**
     * Elimina una carrocerÃƒÂ­a existente del catÃƒÂ¡logo y reescribe el archivo.
     *
     * @param nombre nombre de la carrocerÃƒÂ­a a eliminar
     * @throws CarroceriaNoEncontradaException si la carrocerÃƒÂ­a no existe
     * @throws CarroceriaEnUsoException       si la carrocerÃƒÂ­a estÃƒÂ¡ en uso en el stock
     * @throws IOException                    si falla la persistencia
     */
    public void eliminar(String nombre)
            throws CarroceriaNoEncontradaException, CarroceriaEnUsoException, IOException {
        Carroceria buscada;
        try {
            buscada = new Carroceria(nombre);
        } catch (DatoVehiculoInvalidoException causa) {
            throw new CarroceriaNoEncontradaException("La carroceria no es valida: " + nombre, causa);
        }

        Carroceria existente = null;
        for (Carroceria valor : carrocerias) {
            if (valor.equals(buscada)) {
                existente = valor;
                break;
            }
        }
        if (existente == null) {
            throw new CarroceriaNoEncontradaException("No existe la carroceria " + nombre + ".");
        }

        if (stockService != null && stockService.carroceriaEnUso(existente)) {
            throw new CarroceriaEnUsoException("La carroceria " + existente.getNombre()
                    + " esta en uso en el stock y no puede eliminarse.");
        }

        carrocerias.remove(existente);
        try {
            repositorio.sobrescribir(carrocerias);
        } catch (IOException causa) {
            carrocerias.add(existente);
            throw causa;
        }
    }
}

