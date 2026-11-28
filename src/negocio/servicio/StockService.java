package negocio.servicio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.excepciones.VehiculoDuplicadoException;
import negocio.excepciones.VehiculoNoEncontradoException;
import negocio.modelo.Auto;
import negocio.modelo.Camioneta;
import negocio.modelo.Carroceria;
import negocio.modelo.enums.CondicionVehiculo;
import negocio.modelo.EstiloMotocicleta;
import negocio.util.FormatoTexto;
import negocio.modelo.MarcaVehiculo;
import negocio.modelo.Motocicleta;
import negocio.modelo.enums.TipoVehiculo;
import negocio.modelo.Vehiculo;
import negocio.persistencia.RepositorioGenerico;
import negocio.persistencia.RepositorioVehiculos;

/**
 * Centraliza la lÃƒÂ³gica de negocio y la gestiÃƒÂ³n del stock de la concesionaria.
 *
 * <p>Opera sobre colecciones tipadas en memoria ({@link List} y {@link Map}) y
 * delega la persistencia en un {@link RepositorioGenerico}. No lee ni escribe
 * por consola: recibe parÃƒÂ¡metros, devuelve resultados o lanza excepciones.</p>
 */
public class StockService {

    /** Repositorio encargado de la persistencia del stock. */
    private final RepositorioGenerico<Vehiculo, String> repositorio;

    /** ColecciÃƒÂ³n de trabajo con todo el stock en memoria. */
    private final List<Vehiculo> stock;

    /** ÃƒÂndice por identificador para acceso rÃƒÂ¡pido y detecciÃƒÂ³n de duplicados. */
    private final Map<String, Vehiculo> indice;

    /**
     * Crea el servicio usando el repositorio por defecto (archivo
     * {@code data/stock.txt}).
     */
    public StockService() {
        this(new RepositorioVehiculos());
    }

    /**
     * Crea el servicio con un repositorio inyectado, ÃƒÂºtil para pruebas o para
     * configurar una ruta de archivo distinta.
     *
     * @param repositorio repositorio de persistencia; no puede ser nulo
     * @throws IllegalArgumentException si el repositorio es nulo
     */
    public StockService(RepositorioGenerico<Vehiculo, String> repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("El repositorio es obligatorio.");
        }
        this.repositorio = repositorio;
        this.stock = new ArrayList<>();
        this.indice = new HashMap<>();
    }

    /**
     * Carga el stock desde el repositorio, reconstruyendo las colecciones en
     * memoria. Si el archivo no existe, se crea vacÃƒÂ­o antes de leer.
     *
     * @throws IOException si falla la creaciÃƒÂ³n o la lectura del archivo
     */
    public void cargar() throws IOException {
        repositorio.asegurarArchivo();
        stock.clear();
        indice.clear();
        for (Vehiculo vehiculo : repositorio.listarTodos()) {
            stock.add(vehiculo);
            indice.put(vehiculo.getIdentificador(), vehiculo);
        }
    }

    /**
     * Recarga el stock desde el repositorio. Equivalente a {@link #cargar()}.
     *
     * @throws IOException si falla la lectura del archivo
     */
    public void recargar() throws IOException {
        cargar();
    }

    /**
     * Da de alta un vehÃƒÂ­culo en el stock.
     *
     * @param vehiculo vehÃƒÂ­culo a incorporar
     * @throws DatoVehiculoInvalidoException si el vehÃƒÂ­culo es nulo
     * @throws VehiculoDuplicadoException    si ya existe un vehÃƒÂ­culo con el mismo identificador
     * @throws IOException                   si falla la persistencia
     */
    public void alta(Vehiculo vehiculo)
            throws DatoVehiculoInvalidoException, VehiculoDuplicadoException, IOException {
        if (vehiculo == null) {
            throw new DatoVehiculoInvalidoException("El vehÃƒÂ­culo es obligatorio.");
        }
        if (indice.containsKey(vehiculo.getIdentificador())) {
            throw new VehiculoDuplicadoException(
                    "Ya existe un vehÃƒÂ­culo con el identificador " + vehiculo.getIdentificador() + ".");
        }
        repositorio.guardar(vehiculo);
        stock.add(vehiculo);
        indice.put(vehiculo.getIdentificador(), vehiculo);
    }

    /**
     * Da de baja un vehÃƒÂ­culo por su identificador.
     *
     * @param id identificador del vehÃƒÂ­culo a eliminar
     * @throws VehiculoNoEncontradoException si no existe un vehÃƒÂ­culo con ese identificador
     * @throws IOException                  si falla la persistencia
     */
    public void baja(String id) throws VehiculoNoEncontradoException, IOException {
        String idNormalizado = FormatoTexto.aMinusculas(id);
        repositorio.eliminar(idNormalizado);
        indice.remove(idNormalizado);
        stock.removeIf(vehiculo -> Objects.equals(vehiculo.getIdentificador(), idNormalizado));
    }

    /**
     * Busca un vehÃƒÂ­culo por su identificador.
     *
     * @param id identificador buscado
     * @return el vehÃƒÂ­culo encontrado
     * @throws VehiculoNoEncontradoException si no existe un vehÃƒÂ­culo con ese identificador
     * @throws IOException                  si falla la lectura del repositorio
     */
    public Vehiculo buscarPorId(String id) throws VehiculoNoEncontradoException, IOException {
        String idNormalizado = FormatoTexto.aMinusculas(id);
        Vehiculo enMemoria = indice.get(idNormalizado);
        if (enMemoria != null) {
            return enMemoria;
        }
        Vehiculo encontrado = repositorio.buscarPorId(idNormalizado);
        stock.add(encontrado);
        indice.put(encontrado.getIdentificador(), encontrado);
        return encontrado;
    }

    /**
     * Devuelve una copia defensiva de todo el stock.
     *
     * @return lista nueva con todos los vehÃƒÂ­culos
     */
    public List<Vehiculo> listarTodos() {
        return new ArrayList<>(stock);
    }

    /**
     * Modifica el valor comercial de un vehÃƒÂ­culo existente.
     *
     * @param id             identificador del vehÃƒÂ­culo
     * @param nuevoValor     nuevo valor comercial
     * @throws VehiculoNoEncontradoException  si no existe un vehÃƒÂ­culo con ese identificador
     * @throws DatoVehiculoInvalidoException  si el nuevo valor es invÃƒÂ¡lido
     * @throws VehiculoDuplicadoException     si falla la persistencia por colisiÃƒÂ³n de identidad
     * @throws IOException                   si falla la persistencia
     */
    public void modificarValorComercial(String id, double nuevoValor)
            throws VehiculoNoEncontradoException, DatoVehiculoInvalidoException,
            VehiculoDuplicadoException, IOException {
        String idNormalizado = FormatoTexto.aMinusculas(id);
        Vehiculo vehiculo = buscarPorId(idNormalizado);
        vehiculo.setValorComercial(nuevoValor);
        repositorio.eliminar(idNormalizado);
        repositorio.guardar(vehiculo);
    }

    /**
     * Modifica el kilometraje de un vehÃƒÂ­culo existente.
     *
     * @param id           identificador del vehÃƒÂ­culo
     * @param nuevoKm      nuevo kilometraje
     * @throws VehiculoNoEncontradoException  si no existe un vehÃƒÂ­culo con ese identificador
     * @throws DatoVehiculoInvalidoException  si el nuevo kilometraje es invÃƒÂ¡lido
     * @throws VehiculoDuplicadoException     si falla la persistencia por colisiÃƒÂ³n de identidad
     * @throws IOException                   si falla la persistencia
     */
    public void modificarKilometraje(String id, int nuevoKm)
            throws VehiculoNoEncontradoException, DatoVehiculoInvalidoException,
            VehiculoDuplicadoException, IOException {
        String idNormalizado = FormatoTexto.aMinusculas(id);
        Vehiculo vehiculo = buscarPorId(idNormalizado);
        vehiculo.setKilometraje(nuevoKm);
        repositorio.eliminar(idNormalizado);
        repositorio.guardar(vehiculo);
    }

    /**
     * Filtra el stock por marca (coincidencia exacta, ignorando mayÃƒÂºsculas).
     *
     * @param marca marca buscada
     * @return lista nueva con los vehÃƒÂ­culos de esa marca
     */
    public List<Vehiculo> filtrarPorMarca(MarcaVehiculo marca) {
        List<Vehiculo> resultado = new ArrayList<>();
        if (marca == null) {
            return resultado;
        }
        for (Vehiculo vehiculo : stock) {
            if (marca.equals(vehiculo.getMarca())) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    /**
     * Filtra el stock por condiciÃƒÂ³n comercial.
     *
     * @param condicion condiciÃƒÂ³n buscada
     * @return lista nueva con los vehÃƒÂ­culos de esa condiciÃƒÂ³n
     */
    public List<Vehiculo> filtrarPorCondicion(CondicionVehiculo condicion) {
        List<Vehiculo> resultado = new ArrayList<>();
        if (condicion == null) {
            return resultado;
        }
        for (Vehiculo vehiculo : stock) {
            if (vehiculo.getCondicion() == condicion) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    /**
     * Filtra el stock por tipo de vehÃƒÂ­culo.
     *
     * @param tipo tipo buscado
     * @return lista nueva con los vehÃƒÂ­culos de ese tipo
     */
    public List<Vehiculo> filtrarPorTipo(TipoVehiculo tipo) {
        List<Vehiculo> resultado = new ArrayList<>();
        if (tipo == null) {
            return resultado;
        }
        for (Vehiculo vehiculo : stock) {
            if (vehiculo.getTipoVehiculo() == tipo) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    /**
     * Filtra el stock por rango de valor comercial (inclusivo en ambos extremos).
     *
     * @param minimo valor mÃƒÂ­nimo
     * @param maximo valor mÃƒÂ¡ximo
     * @return lista nueva con los vehÃƒÂ­culos dentro del rango
     */
    public List<Vehiculo> filtrarPorRangoPrecio(double minimo, double maximo) {
        List<Vehiculo> resultado = new ArrayList<>();
        double menor = Math.min(minimo, maximo);
        double mayor = Math.max(minimo, maximo);
        for (Vehiculo vehiculo : stock) {
            double valor = vehiculo.getValorComercial();
            if (valor >= menor && valor <= mayor) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    /**
     * Indica si una marca estÃƒÂ¡ en uso en el stock.
     *
     * @param marca marca a consultar
     * @return {@code true} si algÃƒÂºn vehÃƒÂ­culo del stock la utiliza
     */
    public boolean marcaEnUso(MarcaVehiculo marca) {
        if (marca == null) {
            return false;
        }
        for (Vehiculo vehiculo : stock) {
            if (marca.equals(vehiculo.getMarca())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Indica si una carrocerÃƒÂ­a estÃƒÂ¡ en uso en el stock.
     *
     * @param carroceria carrocerÃƒÂ­a a consultar
     * @return {@code true} si algÃƒÂºn vehÃƒÂ­culo del stock la utiliza
     */
    public boolean carroceriaEnUso(Carroceria carroceria) {
        if (carroceria == null) {
            return false;
        }
        for (Vehiculo vehiculo : stock) {
            if (vehiculo instanceof Auto) {
                if (carroceria.equals(((Auto) vehiculo).getCarroceria())) {
                    return true;
                }
            } else if (vehiculo instanceof Camioneta) {
                if (carroceria.equals(((Camioneta) vehiculo).getCarroceria())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Indica si un estilo de motocicleta estÃƒÂ¡ en uso en el stock.
     *
     * @param estilo estilo a consultar
     * @return {@code true} si algÃƒÂºn vehÃƒÂ­culo del stock lo utiliza
     */
    public boolean estiloEnUso(EstiloMotocicleta estilo) {
        if (estilo == null) {
            return false;
        }
        for (Vehiculo vehiculo : stock) {
            if (vehiculo instanceof Motocicleta) {
                if (estilo.equals(((Motocicleta) vehiculo).getEstilo())) {
                    return true;
                }
            }
        }
        return false;
    }
}


