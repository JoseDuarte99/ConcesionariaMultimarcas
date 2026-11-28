package negocio.servicio;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.excepciones.MarcaDuplicadaException;
import negocio.excepciones.MarcaEnUsoException;
import negocio.excepciones.MarcaNoEncontradaException;
import negocio.modelo.MarcaVehiculo;
import negocio.persistencia.RepositorioMarcas;

/**
 * Gestiona el catÃƒÂ¡logo de marcas de vehÃƒÂ­culos en memoria y en disco.
 *
 * <p>Mantiene un {@link LinkedHashSet} en memoria para evitar duplicados y
 * conservar el orden de inserciÃƒÂ³n. La persistencia se delega en
 * {@link RepositorioMarcas}. No lee ni escribe por consola.</p>
 */
public class MarcaService {

    /** Repositorio de persistencia de las marcas. */
    private final RepositorioMarcas repositorio;

    /** CatÃƒÂ¡logo en memoria, sin duplicados y con orden de inserciÃƒÂ³n. */
    private final Set<MarcaVehiculo> marcas;

    /** Servicio de stock, usado para bloquear el borrado de marcas en uso. */
    private StockService stockService;

    /**
     * Crea el servicio usando la ruta por defecto {@code data/marcas.txt}.
     */
    public MarcaService() {
        this(Path.of("data", "marcas.txt"));
    }

    /**
     * Crea el servicio con una ruta de archivo configurable.
     *
     * @param archivo ruta del archivo de marcas; no puede ser nula
     */
    public MarcaService(Path archivo) {
        this.repositorio = new RepositorioMarcas(archivo);
        this.marcas = new LinkedHashSet<>();
    }

    /**
     * Inyecta el servicio de stock, usado para bloquear el borrado de marcas
     * que todavÃƒÂ­a estÃƒÂ¡n en uso.
     *
     * @param stockService servicio de stock; puede ser nulo para desactivar el bloqueo
     */
    public void setStockService(StockService stockService) {
        this.stockService = stockService;
    }

    /**
     * Carga las marcas desde el archivo a memoria, recreando el catÃƒÂ¡logo.
     *
     * @throws IOException si falla la lectura o la creaciÃƒÂ³n del archivo
     */
    public void cargar() throws IOException {
        repositorio.asegurarArchivo();
        marcas.clear();
        for (MarcaVehiculo marca : repositorio.leerTodos()) {
            marcas.add(marca);
        }
    }

    /**
     * Devuelve una vista no modificable del catÃƒÂ¡logo en memoria.
     *
     * @return conjunto inmodificable de marcas
     */
    public Set<MarcaVehiculo> obtenerMarcas() {
        return Collections.unmodifiableSet(marcas);
    }

    /**
     * Devuelve una copia del catÃƒÂ¡logo como lista, ÃƒÂºtil para menÃƒÂºs numerados.
     *
     * @return lista nueva con las marcas en orden de inserciÃƒÂ³n
     */
    public List<MarcaVehiculo> listarMarcas() {
        return new ArrayList<>(marcas);
    }

    /**
     * Agrega una nueva marca al catÃƒÂ¡logo y la persiste.
     *
     * @param nombre nombre de la marca a agregar
     * @return la marca creada
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o vacÃƒÂ­o
     * @throws MarcaDuplicadaException      si la marca ya existe
     * @throws IOException                  si falla la persistencia
     */
    public MarcaVehiculo agregar(String nombre)
            throws DatoVehiculoInvalidoException, MarcaDuplicadaException, IOException {
        MarcaVehiculo marca = new MarcaVehiculo(nombre);
        if (!marcas.add(marca)) {
            throw new MarcaDuplicadaException("Ya existe la marca " + marca.getNombre() + ".");
        }
        try {
            repositorio.append(marca);
        } catch (IOException causa) {
            marcas.remove(marca);
            throw causa;
        }
        return marca;
    }

    /**
     * Elimina una marca existente del catÃƒÂ¡logo y reescribe el archivo.
     *
     * @param nombre nombre de la marca a eliminar
     * @throws MarcaNoEncontradaException si la marca no existe
     * @throws MarcaEnUsoException      si la marca estÃƒÂ¡ en uso en el stock
     * @throws IOException               si falla la persistencia
     */
    public void eliminar(String nombre) throws MarcaNoEncontradaException, MarcaEnUsoException, IOException {
        MarcaVehiculo buscada;
        try {
            buscada = new MarcaVehiculo(nombre);
        } catch (DatoVehiculoInvalidoException causa) {
            throw new MarcaNoEncontradaException("La marca no es vÃƒÂ¡lida: " + nombre, causa);
        }

        MarcaVehiculo existente = null;
        for (MarcaVehiculo marca : marcas) {
            if (marca.equals(buscada)) {
                existente = marca;
                break;
            }
        }
        if (existente == null) {
            throw new MarcaNoEncontradaException("No existe la marca " + nombre + ".");
        }

        if (stockService != null && stockService.marcaEnUso(existente)) {
            throw new MarcaEnUsoException("La marca " + existente.getNombre()
                    + " esta en uso en el stock y no puede eliminarse.");
        }

        marcas.remove(existente);
        try {
            repositorio.sobrescribir(marcas);
        } catch (IOException causa) {
            marcas.add(existente);
            throw causa;
        }
    }
}

