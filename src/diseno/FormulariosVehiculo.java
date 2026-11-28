package diseno;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.Auto;
import negocio.modelo.Camioneta;
import negocio.modelo.Carroceria;
import negocio.modelo.enums.CondicionVehiculo;
import negocio.modelo.EstiloMotocicleta;
import negocio.util.FormatoTexto;
import negocio.modelo.MarcaVehiculo;
import negocio.modelo.Motocicleta;
import negocio.modelo.Vehiculo;
import negocio.servicio.CarroceriaService;
import negocio.servicio.EstiloMotocicletaService;
import negocio.servicio.MarcaService;

/**
 * Formularios por consola para construir vehÃƒÂ­culos del stock.
 *
 * <p>Cada mÃƒÂ©todo solicita un ÃƒÂºnico dato por vez y devuelve una instancia
 * concreta como {@link Vehiculo}, aplicando polimorfismo: el servicio no
 * necesita conocer la subclase. Esta clase no guarda ni persiste nada; solo
 * concentra la captura y delega la validaciÃƒÂ³n definitiva de invariantes en el
 * constructor de cada entidad del modelo.</p>
 *
 * <p>Los rangos que se validan al leer (aÃƒÂ±o mayor a cero, kilometraje mayor a
 * cero, valor no negativo) son controles de formato para reintentar sin perder
 * el formulario. La invariante de dominio sigue viviendo en el modelo.</p>
 */
public class FormulariosVehiculo {

    /** Entrada compartida con el menÃƒÂº principal. */
    private final EntradaConsola entrada;

    /** Servicio de marcas disponible para seleccionar la marca del vehÃƒÂ­culo. */
    private final MarcaService marcaService;

    /** Servicio de carrocerÃƒÂ­as disponible para seleccionar la carrocerÃƒÂ­a. */
    private final CarroceriaService carroceriaService;

    /** Servicio de estilos disponible para seleccionar el estilo. */
    private final EstiloMotocicletaService estiloService;

    /**
     * Crea los formularios usando una entrada de consola y los servicios de
     * catÃƒÂ¡logos.
     *
     * @param entrada            lector de consola; no puede ser nulo
     * @param marcaService       servicio de marcas; no puede ser nulo
     * @param carroceriaService  servicio de carrocerÃƒÂ­as; no puede ser nulo
     * @param estiloService      servicio de estilos; no puede ser nulo
     * @throws NullPointerException si algÃƒÂºn argumento es nulo
     */
    public FormulariosVehiculo(EntradaConsola entrada, MarcaService marcaService,
            CarroceriaService carroceriaService, EstiloMotocicletaService estiloService) {
        this.entrada = Objects.requireNonNull(entrada, "La entrada de consola es obligatoria.");
        this.marcaService = Objects.requireNonNull(marcaService, "El servicio de marcas es obligatorio.");
        this.carroceriaService = Objects.requireNonNull(carroceriaService, "El servicio de carrocerias es obligatorio.");
        this.estiloService = Objects.requireNonNull(estiloService, "El servicio de estilos es obligatorio.");
    }

    /**
     * Solicita los datos y construye un {@link Auto}.
     *
     * @return automÃƒÂ³vil listo para dar de alta
     * @throws DatoVehiculoInvalidoException si un dato no respeta una invariante del dominio
     */
    public Vehiculo solicitarAuto() throws DatoVehiculoInvalidoException {
        System.out.println(EstiloConsola.campo("Tipo de vehiculo", "Auto"));
        DatosComunes datos = solicitarDatosComunes();
        Carroceria carroceria = seleccionarCarroceria();
        System.out.println(EstiloConsola.separador());
        return new Auto(datos.identificador, datos.marca, datos.modelo, datos.anio,
                datos.color, datos.condicion, datos.kilometraje, datos.valorComercial, carroceria);
    }

    /**
     * Solicita los datos y construye una {@link Camioneta}.
     *
     * @return camioneta lista para dar de alta
     * @throws DatoVehiculoInvalidoException si un dato no respeta una invariante del dominio
     */
    public Vehiculo solicitarCamioneta() throws DatoVehiculoInvalidoException {
        System.out.println(EstiloConsola.campo("Tipo de vehiculo", "Camioneta"));
        DatosComunes datos = solicitarDatosComunes();
        Carroceria carroceria = seleccionarCarroceria();
        System.out.println(EstiloConsola.separador());
        return new Camioneta(datos.identificador, datos.marca, datos.modelo, datos.anio,
                datos.color, datos.condicion, datos.kilometraje, datos.valorComercial, carroceria);
    }

    /**
     * Solicita los datos y construye una {@link Motocicleta}.
     *
     * @return motocicleta lista para dar de alta
     * @throws DatoVehiculoInvalidoException si un dato no respeta una invariante del dominio
     */
    public Vehiculo solicitarMotocicleta() throws DatoVehiculoInvalidoException {
        System.out.println(EstiloConsola.campo("Tipo de vehiculo", "Motocicleta"));
        DatosComunes datos = solicitarDatosComunes();
        EstiloMotocicleta estilo = seleccionarEstilo();
        System.out.println(EstiloConsola.separador());
        return new Motocicleta(datos.identificador, datos.marca, datos.modelo, datos.anio,
                datos.color, datos.condicion, datos.kilometraje, datos.valorComercial, estilo);
    }

    /**
     * Lee los atributos comunes a las tres subclases.
     *
     * <p>Si la condiciÃƒÂ³n es {@link CondicionVehiculo#NUEVO}, el kilometraje se
     * fija en cero y no se pide; para {@link CondicionVehiculo#USADO} se solicita
     * y el modelo valida que sea mayor que cero.</p>
     *
     * @return datos comunes ya validados sintÃƒÂ¡cticamente
     * @throws DatoVehiculoInvalidoException si no hay marcas cargadas
     */
    private DatosComunes solicitarDatosComunes() throws DatoVehiculoInvalidoException {
        String identificador = entrada.leerTexto(" Identificador (patente o codigo): ");
        MarcaVehiculo marca = seleccionarMarca();
        String modelo = entrada.leerTexto(" Modelo: ");
        int anio = entrada.leerEntero(" Anio (mayor a 0): ", 1);
        String color = entrada.leerTexto(" Color (ej. Blanco): ");
        CondicionVehiculo condicion = entrada.pedirCondicion();

        int kilometraje;
        if (condicion == CondicionVehiculo.NUEVO) {
            kilometraje = 0;
            System.out.println(EstiloConsola.INFO
                    + "Unidad 0 km: kilometraje fijado en 0.");
        } else {
            kilometraje = entrada.leerEntero(" Kilometraje (mayor a 0): ", 1);
        }

        double valorComercial = entrada.leerDecimal(
                " Valor comercial (ej. 21500000.00): ", 0.0);
        return new DatosComunes(identificador, marca, modelo, anio, color,
                condicion, kilometraje, valorComercial);
    }

    /**
     * Muestra el catÃƒÂ¡logo de marcas y devuelve la seleccionada.
     *
     * @return marca elegida
     * @throws DatoVehiculoInvalidoException si el catÃƒÂ¡logo estÃƒÂ¡ vacÃƒÂ­o
     */
    private MarcaVehiculo seleccionarMarca() throws DatoVehiculoInvalidoException {
        List<MarcaVehiculo> marcasDisponibles = marcaService.listarMarcas();
        if (marcasDisponibles.isEmpty()) {
            throw new DatoVehiculoInvalidoException(
                    "No hay marcas cargadas. Registre una marca antes de dar de alta un vehiculo.");
        }
        List<String> nombres = new ArrayList<>();
        for (MarcaVehiculo marca : marcasDisponibles) {
            nombres.add(FormatoTexto.aMayusculas(marca.getNombre()));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("SELECCION DE MARCA"));
        System.out.println(EstiloConsola.separador());
        System.out.print(EstiloConsola.catalogo(nombres));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione una marca (1-" + marcasDisponibles.size() + "): ",
                1, marcasDisponibles.size());
        return marcasDisponibles.get(opcion - 1);
    }

    /**
     * Muestra el catÃƒÂ¡logo de carrocerÃƒÂ­as y devuelve la seleccionada.
     *
     * @return carrocerÃƒÂ­a elegida
     * @throws DatoVehiculoInvalidoException si el catÃƒÂ¡logo estÃƒÂ¡ vacÃƒÂ­o
     */
    private Carroceria seleccionarCarroceria() throws DatoVehiculoInvalidoException {
        List<Carroceria> disponibles = carroceriaService.listarCarrocerias();
        if (disponibles.isEmpty()) {
            throw new DatoVehiculoInvalidoException(
                    "No hay carrocerias cargadas. Registre una carroceria antes de dar de alta un vehiculo.");
        }
        List<String> nombres = new ArrayList<>();
        for (Carroceria valor : disponibles) {
            nombres.add(FormatoTexto.aMayusculas(valor.getNombre()));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("SELECCION DE CARROCERIA"));
        System.out.println(EstiloConsola.separador());
        System.out.print(EstiloConsola.catalogo(nombres));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione una carroceria (1-" + disponibles.size() + "): ",
                1, disponibles.size());
        return disponibles.get(opcion - 1);
    }

    /**
     * Muestra el catÃƒÂ¡logo de estilos y devuelve el seleccionado.
     *
     * @return estilo de motocicleta elegido
     * @throws DatoVehiculoInvalidoException si el catÃƒÂ¡logo estÃƒÂ¡ vacÃƒÂ­o
     */
    private EstiloMotocicleta seleccionarEstilo() throws DatoVehiculoInvalidoException {
        List<EstiloMotocicleta> disponibles = estiloService.listarEstilos();
        if (disponibles.isEmpty()) {
            throw new DatoVehiculoInvalidoException(
                    "No hay estilos cargados. Registre un estilo antes de dar de alta un vehiculo.");
        }
        List<String> nombres = new ArrayList<>();
        for (EstiloMotocicleta valor : disponibles) {
            nombres.add(FormatoTexto.aMayusculas(valor.getNombre()));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("SELECCION DE ESTILO"));
        System.out.println(EstiloConsola.separador());
        System.out.print(EstiloConsola.catalogo(nombres));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione un estilo (1-" + disponibles.size() + "): ",
                1, disponibles.size());
        return disponibles.get(opcion - 1);
    }

    /**
     * Transporte interno de los atributos compartidos por las tres subclases.
     */
    private static final class DatosComunes {

        private final String identificador;
        private final MarcaVehiculo marca;
        private final String modelo;
        private final int anio;
        private final String color;
        private final CondicionVehiculo condicion;
        private final int kilometraje;
        private final double valorComercial;

        private DatosComunes(String identificador, MarcaVehiculo marca, String modelo, int anio,
                             String color, CondicionVehiculo condicion, int kilometraje,
                             double valorComercial) {
            this.identificador = identificador;
            this.marca = marca;
            this.modelo = modelo;
            this.anio = anio;
            this.color = color;
            this.condicion = condicion;
            this.kilometraje = kilometraje;
            this.valorComercial = valorComercial;
        }
    }
}


