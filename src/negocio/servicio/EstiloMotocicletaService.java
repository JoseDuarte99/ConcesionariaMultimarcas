package negocio.servicio;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.excepciones.EstiloMotocicletaDuplicadoException;
import negocio.excepciones.EstiloMotocicletaEnUsoException;
import negocio.excepciones.EstiloMotocicletaNoEncontradaException;
import negocio.modelo.EstiloMotocicleta;
import negocio.persistencia.RepositorioEstilosMotocicleta;

/**
 * Gestiona el catÃƒÂ¡logo de estilos de motocicleta en memoria y en disco.
 *
 * <p>Mantiene un {@link LinkedHashSet} en memoria para evitar duplicados y
 * conservar el orden de inserciÃƒÂ³n. La persistencia se delega en
 * {@link RepositorioEstilosMotocicleta}. No lee ni escribe por consola.</p>
 */
public class EstiloMotocicletaService {

    /** Repositorio de persistencia de los estilos. */
    private final RepositorioEstilosMotocicleta repositorio;

    /** CatÃƒÂ¡logo en memoria, sin duplicados y con orden de inserciÃƒÂ³n. */
    private final Set<EstiloMotocicleta> estilos;

    /** Servicio de stock, usado para bloquear el borrado de estilos en uso. */
    private StockService stockService;

    /**
     * Crea el servicio usando la ruta por defecto {@code data/estiloMotocicleta.txt}.
     */
    public EstiloMotocicletaService() {
        this(Path.of("data", "estiloMotocicleta.txt"));
    }

    /**
     * Crea el servicio con una ruta de archivo configurable.
     *
     * @param archivo ruta del archivo de estilos; no puede ser nula
     */
    public EstiloMotocicletaService(Path archivo) {
        this.repositorio = new RepositorioEstilosMotocicleta(archivo);
        this.estilos = new LinkedHashSet<>();
    }

    /**
     * Inyecta el servicio de stock, usado para bloquear el borrado de estilos
     * que todavÃƒÂ­a estÃƒÂ¡n en uso.
     *
     * @param stockService servicio de stock; puede ser nulo para desactivar el bloqueo
     */
    public void setStockService(StockService stockService) {
        this.stockService = stockService;
    }

    /**
     * Carga los estilos desde el archivo a memoria, recreando el catÃƒÂ¡logo.
     *
     * @throws IOException si falla la lectura o la creaciÃƒÂ³n del archivo
     */
    public void cargar() throws IOException {
        repositorio.asegurarArchivo();
        estilos.clear();
        for (EstiloMotocicleta valor : repositorio.leerTodos()) {
            estilos.add(valor);
        }
    }

    /**
     * Devuelve una vista no modificable del catÃƒÂ¡logo en memoria.
     *
     * @return conjunto inmodificable de estilos
     */
    public Set<EstiloMotocicleta> obtenerEstilos() {
        return Collections.unmodifiableSet(estilos);
    }

    /**
     * Devuelve una copia del catÃƒÂ¡logo como lista, ÃƒÂºtil para menÃƒÂºs numerados.
     *
     * @return lista nueva con los estilos en orden de inserciÃƒÂ³n
     */
    public List<EstiloMotocicleta> listarEstilos() {
        return new ArrayList<>(estilos);
    }

    /**
     * Agrega un nuevo estilo al catÃƒÂ¡logo y lo persiste.
     *
     * @param nombre nombre del estilo a agregar
     * @return el estilo creado
     * @throws DatoVehiculoInvalidoException si el nombre es nulo o vacÃƒÂ­o
     * @throws EstiloMotocicletaDuplicadoException si el estilo ya existe
     * @throws IOException                  si falla la persistencia
     */
    public EstiloMotocicleta agregar(String nombre)
            throws DatoVehiculoInvalidoException, EstiloMotocicletaDuplicadoException, IOException {
        EstiloMotocicleta valor = new EstiloMotocicleta(nombre);
        if (!estilos.add(valor)) {
            throw new EstiloMotocicletaDuplicadoException("Ya existe el estilo " + valor.getNombre() + ".");
        }
        try {
            repositorio.append(valor);
        } catch (IOException causa) {
            estilos.remove(valor);
            throw causa;
        }
        return valor;
    }

    /**
     * Elimina un estilo existente del catÃƒÂ¡logo y reescribe el archivo.
     *
     * @param nombre nombre del estilo a eliminar
     * @throws EstiloMotocicletaNoEncontradaException si el estilo no existe
     * @throws EstiloMotocicletaEnUsoException       si el estilo estÃƒÂ¡ en uso en el stock
     * @throws IOException                          si falla la persistencia
     */
    public void eliminar(String nombre)
            throws EstiloMotocicletaNoEncontradaException, EstiloMotocicletaEnUsoException, IOException {
        EstiloMotocicleta buscada;
        try {
            buscada = new EstiloMotocicleta(nombre);
        } catch (DatoVehiculoInvalidoException causa) {
            throw new EstiloMotocicletaNoEncontradaException("El estilo no es valido: " + nombre, causa);
        }

        EstiloMotocicleta existente = null;
        for (EstiloMotocicleta valor : estilos) {
            if (valor.equals(buscada)) {
                existente = valor;
                break;
            }
        }
        if (existente == null) {
            throw new EstiloMotocicletaNoEncontradaException("No existe el estilo " + nombre + ".");
        }

        if (stockService != null && stockService.estiloEnUso(existente)) {
            throw new EstiloMotocicletaEnUsoException("El estilo " + existente.getNombre()
                    + " esta en uso en el stock y no puede eliminarse.");
        }

        estilos.remove(existente);
        try {
            repositorio.sobrescribir(estilos);
        } catch (IOException causa) {
            estilos.add(existente);
            throw causa;
        }
    }
}

