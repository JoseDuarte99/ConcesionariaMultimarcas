package diseno;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

import negocio.excepciones.CarroceriaDuplicadaException;
import negocio.excepciones.CarroceriaEnUsoException;
import negocio.excepciones.CarroceriaNoEncontradaException;
import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.excepciones.EstiloMotocicletaDuplicadoException;
import negocio.excepciones.EstiloMotocicletaEnUsoException;
import negocio.excepciones.EstiloMotocicletaNoEncontradaException;
import negocio.excepciones.MarcaDuplicadaException;
import negocio.excepciones.MarcaEnUsoException;
import negocio.excepciones.MarcaNoEncontradaException;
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
import negocio.servicio.CarroceriaService;
import negocio.servicio.EstiloMotocicletaService;
import negocio.servicio.MarcaService;
import negocio.servicio.StockService;

/**
 * Punto de entrada de la aplicaciÃƒÂ³n de consola.
 *
 * <p>Expone un menÃƒÂº con las operaciones: dar de alta un vehÃƒÂ­culo, modificarlo,
 * consultar/listar el stock con filtros y dar de baja, ademÃƒÂ¡s de gestionar el
 * catÃƒÂ¡logo de marcas, hasta que el usuario elige salir. Toda decisiÃƒÂ³n de
 * negocio se delega en {@link StockService} y {@link MarcaService};
 * esta clase solo compone pantallas, traduce excepciones a mensajes y mantiene
 * la navegaciÃƒÂ³n continua.</p>
 */
public final class Main {

    /** Salto de lÃƒÂ­nea dependiente de la plataforma. */
    private static final String LS = System.lineSeparator();

    /** Servicio que coordina el stock y la persistencia. */
    private final StockService stockService;

    /** Servicio que gestiona el catÃƒÂ¡logo de marcas. */
    private final MarcaService marcaService;

    /** Servicio que gestiona el catÃƒÂ¡logo de carrocerÃƒÂ­as. */
    private final CarroceriaService carroceriaService;

    /** Servicio que gestiona el catÃƒÂ¡logo de estilos de motocicleta. */
    private final EstiloMotocicletaService estiloService;

    /** Entrada de consola compartida por el menÃƒÂº y los formularios. */
    private final EntradaConsola entrada;

    /** Formularios de alta de los tres tipos de vehÃƒÂ­culo. */
    private final FormulariosVehiculo formularios;

    /**
     * Crea la aplicaciÃƒÂ³n con sus dependencias ya construidas.
     *
     * @param stockService       servicio de stock
     * @param marcaService       servicio de marcas
     * @param carroceriaService  servicio de carrocerÃƒÂ­as
     * @param estiloService      servicio de estilos
     * @param entrada            lector de consola
     */
    private Main(StockService stockService, MarcaService marcaService,
            CarroceriaService carroceriaService, EstiloMotocicletaService estiloService,
            EntradaConsola entrada) {
        this.stockService = stockService;
        this.marcaService = marcaService;
        this.carroceriaService = carroceriaService;
        this.estiloService = estiloService;
        this.entrada = entrada;
        this.formularios = new FormulariosVehiculo(entrada, marcaService, carroceriaService, estiloService);
    }

    /**
     * Inicia la aplicaciÃƒÂ³n y cierra el lector al finalizar.
     *
     * @param args argumentos de lÃƒÂ­nea de comandos; no se utilizan
     */
    public static void main(String[] args) {
        try (EntradaConsola entrada = new EntradaConsola()) {
            StockService stockService = new StockService();
            MarcaService marcaService = new MarcaService();
            CarroceriaService carroceriaService = new CarroceriaService();
            EstiloMotocicletaService estiloService = new EstiloMotocicletaService();
            marcaService.setStockService(stockService);
            carroceriaService.setStockService(stockService);
            estiloService.setStockService(stockService);
            new Main(stockService, marcaService, carroceriaService, estiloService, entrada).ejecutar();
        } catch (NoSuchElementException causa) {
            // El aviso de fin de entrada ya se mostrÃƒÂ³ en EntradaConsola.
        } catch (RuntimeException causa) {
            System.out.println();
            System.out.println(EstiloConsola.ERROR
                    + "Ocurrio un problema inesperado. Vuelva al menu.");
        }
    }

    /**
     * Muestra el encabezado, carga los datos y atiende el menÃƒÂº hasta que el
     * usuario elige salir.
     *
     * <p>El encabezado se imprime antes de leer los archivos para que la
     * consola muestre actividad de inmediato. El estado inicial solo se muestra
     * cuando la lectura terminÃƒÂ³ bien; si falla, se informa el error y se pide
     * un Enter de cierre en lugar del Enter de ingreso.</p>
     */
    private void ejecutar() {
        mostrarEncabezadoBienvenida();

        if (!cargarDatos()) {
            return;
        }

        mostrarEstadoInicial();
        System.out.println();
        entrada.esperarEnter(" Presione Enter para ingresar al sistema... ");
        System.out.println();

        boolean continuar = true;
        while (continuar) {
            try {
                mostrarMenuPrincipal();
                int opcion = entrada.leerOpcion(" Seleccione una opcion (0-7): ", 0, 7);
                continuar = procesarOpcion(opcion);
            } catch (NoSuchElementException causa) {
                throw causa;
            } catch (RuntimeException causa) {
                System.out.println();
                System.out.println(EstiloConsola.ERROR
                        + "Ocurrio un problema inesperado. Vuelva al menu.");
                entrada.pausar();
            }
        }
        System.out.println(EstiloConsola.INFO + "Hasta luego.");
    }

    /**
     * Imprime el marco y el tÃƒÂ­tulo de la bienvenida, sin datos del stock.
     */
    private void mostrarEncabezadoBienvenida() {
        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.cierre()).append(LS);
        sb.append(EstiloConsola.centrar("CONCESIONARIA MULTIMARCAS")).append(LS);
        sb.append(EstiloConsola.centrar("Sistema de Gestion de Stock - v1.0")).append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    /**
     * Carga el catÃƒÂ¡logo de marcas y el stock.
     *
     * <p>Si alguna lectura falla, informa el error dentro de la pantalla de
     * bienvenida, cierra el marco y espera un Enter de cierre para que el
     * mensaje pueda leerse. No se permite ingresar al sistema con datos
     * incompletos.</p>
     *
     * @return {@code true} si ambos archivos se leyeron; {@code false} si hubo error
     */
    private boolean cargarDatos() {
        try {
            marcaService.cargar();
        } catch (IOException causa) {
            informarErrorDeCarga("No se pudo cargar el catalogo de marcas.");
            return false;
        }

        try {
            carroceriaService.cargar();
        } catch (IOException causa) {
            informarErrorDeCarga("No se pudo cargar el catalogo de carrocerias.");
            return false;
        }

        try {
            estiloService.cargar();
        } catch (IOException causa) {
            informarErrorDeCarga("No se pudo cargar el catalogo de estilos.");
            return false;
        }

        try {
            stockService.cargar();
        } catch (IOException causa) {
            informarErrorDeCarga("No se pudo cargar el stock.");
            return false;
        }
        return true;
    }

    /**
     * Cierra la pantalla de bienvenida con un error de lectura y espera un
     * Enter de cierre.
     *
     * @param mensaje descripciÃƒÂ³n accionable del archivo que no se pudo leer
     */
    private void informarErrorDeCarga(String mensaje) {
        System.out.println(EstiloConsola.ERROR + mensaje + " Revise el archivo de datos.");
        System.out.println(EstiloConsola.AVISO
                + "La aplicacion se detiene para no sobrescribir datos existentes.");
        System.out.println(EstiloConsola.cierre());
        System.out.println();
        entrada.esperarEnter(" Presione Enter para cerrar... ");
    }

    /**
     * Muestra el estado inicial del stock ya cargado.
     */
    private void mostrarEstadoInicial() {
        List<Vehiculo> stock = stockService.listarTodos();
        int nuevos = 0;
        int usados = 0;
        for (Vehiculo vehiculo : stock) {
            if (vehiculo.getCondicion() == CondicionVehiculo.NUEVO) {
                nuevos++;
            } else {
                usados++;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.campo("Estado inicial",
                stock.size() + " vehiculos en stock")).append(LS);
        sb.append(EstiloConsola.campo("Condiciones",
                nuevos + " nuevos (0 km) / " + usados + " usados")).append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    /**
     * Muestra el menÃƒÂº principal.
     */
    private void mostrarMenuPrincipal() {
        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.titulo("MENU PRINCIPAL")).append(LS);
        sb.append(" [1] Alta de vehiculo").append(LS);
        sb.append(" [2] Modificar vehiculo").append(LS);
        sb.append(" [3] Consultar / listar stock").append(LS);
        sb.append(" [4] Baja de vehiculo").append(LS);
        sb.append(" [5] Gestion de marcas").append(LS);
        sb.append(" [6] Gestion de carrocerias").append(LS);
        sb.append(" [7] Gestion de estilos").append(LS);
        sb.append(" [0] Salir").append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    /**
     * Ejecuta la opciÃƒÂ³n seleccionada del menÃƒÂº principal.
     *
     * @param opcion opciÃƒÂ³n vÃƒÂ¡lida del menÃƒÂº
     * @return {@code true} para seguir en el menÃƒÂº, {@code false} para salir
     */
    private boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 0:
                return false;
            case 1:
                darDeAlta();
                return true;
            case 2:
                modificar();
                return true;
            case 3:
                consultar();
                return true;
            case 4:
                bajar();
                return true;
            case 5:
                gestionarMarcas();
                return true;
            case 6:
                gestionarCarrocerias();
                return true;
            case 7:
                gestionarEstilos();
                return true;
            default:
                return true;
        }
    }

    /**
     * Solicita el tipo de vehÃƒÂ­culo, completa el formulario correspondiente y
     * da de alta la unidad a travÃƒÂ©s del servicio.
     */
    private void darDeAlta() {
        mostrarTitulo("ALTA DE VEHICULO");

        if (marcaService.listarMarcas().isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay marcas cargadas.");
            System.out.println(EstiloConsola.INFO
                    + "Registre una marca antes de dar de alta un vehiculo.");
            System.out.println(EstiloConsola.cierre());
            entrada.pausar();
            return;
        }

        List<String> tipos = new ArrayList<>();
        tipos.add("Auto");
        tipos.add("Camioneta");
        tipos.add("Motocicleta");
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("SELECCION DE TIPO"));
        System.out.println(EstiloConsola.separador());
        System.out.print(EstiloConsola.catalogo(tipos));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione un tipo de vehiculo (1-3): ", 1, 3);

        try {
            Vehiculo vehiculo = solicitarVehiculo(opcion);
            stockService.alta(vehiculo);
            System.out.println(EstiloConsola.OK
                    + "Vehiculo registrado correctamente. ID: "
                    + EstiloConsola.aAscii(FormatoTexto.aMayusculas(vehiculo.getIdentificador())) + ".");
        } catch (DatoVehiculoInvalidoException | VehiculoDuplicadoException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo guardar el stock. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * Delega la captura al formulario del tipo elegido.
     *
     * @param tipo opciÃƒÂ³n de tipo: 1 auto, 2 camioneta, 3 motocicleta
     * @return vehÃƒÂ­culo construido
     * @throws DatoVehiculoInvalidoException si una entrada es invÃƒÂ¡lida
     */
    private Vehiculo solicitarVehiculo(int tipo) throws DatoVehiculoInvalidoException {
        switch (tipo) {
            case 1:
                return formularios.solicitarAuto();
            case 2:
                return formularios.solicitarCamioneta();
            case 3:
                return formularios.solicitarMotocicleta();
            default:
                throw new IllegalStateException("Tipo no contemplado: " + tipo);
        }
    }

    /**
     * Busca un vehÃƒÂ­culo por identificador y modifica uno de sus campos
     * editables mediante los mÃƒÂ©todos existentes del servicio.
     */
    private void modificar() {
        mostrarTitulo("MODIFICAR VEHICULO");
        try {
            String id = entrada.leerTexto(" Identificador del vehiculo a modificar: ");
            Vehiculo vehiculo = stockService.buscarPorId(id);
            mostrarDetalleVehiculo(vehiculo);
            System.out.println(EstiloConsola.separador());

            List<String> campos = new ArrayList<>();
            campos.add("Valor comercial");
            campos.add("Kilometraje");
            System.out.print(EstiloConsola.catalogo(campos));
            System.out.println(EstiloConsola.separador());
            int campo = entrada.leerOpcion(
                    " Seleccione el campo a modificar (1-2): ", 1, 2);

            if (campo == 1) {
                System.out.println(EstiloConsola.campo("Valor actual",
                        EstiloConsola.formatearMoneda(vehiculo.getValorComercial())));
                double valor = entrada.leerDecimal(
                        " Nuevo valor comercial (ej. 21500000.00): ", 0.0);
                stockService.modificarValorComercial(id, valor);
            } else {
                System.out.println(EstiloConsola.campo("Kilometraje actual",
                        String.valueOf(vehiculo.getKilometraje())));
                int kilometraje = entrada.leerEntero(
                        " Nuevo kilometraje (mayor a 0): ", 1);
                stockService.modificarKilometraje(id, kilometraje);
            }
            System.out.println(EstiloConsola.OK + "Vehiculo modificado correctamente.");
        } catch (VehiculoNoEncontradoException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (DatoVehiculoInvalidoException | VehiculoDuplicadoException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo guardar el cambio. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * SubmenÃƒÂº de consultas y listados del stock.
     */
    private void consultar() {
        boolean volver = false;
        while (!volver) {
            mostrarMenuConsultas();
            int opcion = entrada.leerOpcion(" Seleccione una opcion (0-6): ", 0, 6);
            switch (opcion) {
                case 0:
                    volver = true;
                    break;
                case 1:
                    mostrarListado(stockService.listarTodos(), "LISTADO DE STOCK",
                            "No hay vehiculos cargados en el stock.");
                    break;
                case 2:
                    filtrarPorMarca();
                    break;
                case 3:
                    filtrarPorCondicion();
                    break;
                case 4:
                    filtrarPorTipo();
                    break;
                case 5:
                    filtrarPorRango();
                    break;
                case 6:
                    buscarPorPatente();
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Muestra el submenÃƒÂº de consultas.
     */
    private void mostrarMenuConsultas() {
        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.titulo("MENU PRINCIPAL > CONSULTAS")).append(LS);
        sb.append(" [1] Listar todo el stock").append(LS);
        sb.append(" [2] Filtrar por marca").append(LS);
        sb.append(" [3] Filtrar por condicion (N / U)").append(LS);
        sb.append(" [4] Filtrar por tipo de vehiculo").append(LS);
        sb.append(" [5] Filtrar por rango de precios").append(LS);
        sb.append(" [6] Buscar por patente (ficha tecnica)").append(LS);
        sb.append(" [0] Volver").append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    /**
     * Pide una marca del catÃƒÂ¡logo y muestra el stock filtrado.
     */
    private void filtrarPorMarca() {
        List<MarcaVehiculo> marcas = marcaService.listarMarcas();
        if (marcas.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay marcas cargadas.");
            entrada.pausar();
            return;
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("SELECCION DE MARCA"));
        System.out.println(EstiloConsola.separador());
        System.out.print(EstiloConsola.catalogo(nombresDeMarcas(marcas)));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione una marca (1-" + marcas.size() + "): ", 1, marcas.size());
        MarcaVehiculo marca = marcas.get(opcion - 1);
        mostrarListado(stockService.filtrarPorMarca(marca),
                "STOCK DE " + FormatoTexto.aMayusculas(marca.getNombre()),
                "No hay vehiculos de la marca seleccionada.");
    }

    /**
     * Pide la condiciÃƒÂ³n {@code N}/{@code U} y muestra el stock filtrado.
     */
    private void filtrarPorCondicion() {
        CondicionVehiculo condicion = entrada.pedirCondicion();
        String etiqueta = condicion == CondicionVehiculo.NUEVO ? "NUEVOS" : "USADOS";
        String mensaje = condicion == CondicionVehiculo.NUEVO
                ? "No hay vehiculos nuevos en el stock."
                : "No hay vehiculos usados en el stock.";
        mostrarListado(stockService.filtrarPorCondicion(condicion), "STOCK " + etiqueta, mensaje);
    }

    /**
     * Pide un tipo del catÃƒÂ¡logo y muestra el stock filtrado.
     */
    private void filtrarPorTipo() {
        TipoVehiculo[] valores = TipoVehiculo.values();
        List<String> nombres = new ArrayList<>();
        for (TipoVehiculo valor : valores) {
            nombres.add(FormatoTexto.capitalizarPalabras(valor.name()));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("SELECCION DE TIPO"));
        System.out.println(EstiloConsola.separador());
        System.out.print(EstiloConsola.catalogo(nombres));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione un tipo (1-" + valores.length + "): ", 1, valores.length);
        TipoVehiculo tipo = valores[opcion - 1];
        mostrarListado(stockService.filtrarPorTipo(tipo), "STOCK DE " + tipo.name(),
                "No hay vehiculos de ese tipo.");
    }

    /**
     * Pide un rango de precios y muestra el stock filtrado.
     */
    private void filtrarPorRango() {
        System.out.println(EstiloConsola.separador());
        System.out.println(EstiloConsola.centrar("FILTRO POR RANGO DE PRECIOS"));
        System.out.println(EstiloConsola.separador());
        double minimo = entrada.leerDecimal(" Precio minimo (ej. 0): ", 0.0);
        double maximo = entrada.leerDecimal(" Precio maximo (ej. 50000000): ", 0.0);
        if (minimo > maximo) {
            System.out.println(EstiloConsola.INFO
                    + "Rango invertido: se usara "
                    + EstiloConsola.formatearMoneda(maximo) + " como minimo y "
                    + EstiloConsola.formatearMoneda(minimo) + " como maximo.");
        }
        mostrarListado(stockService.filtrarPorRangoPrecio(minimo, maximo),
                "STOCK EN RANGO DE PRECIOS",
                "No hay vehiculos en ese rango de precios.");
    }

    /**
     * Busca un vehÃƒÂ­culo por su patente/identificador y muestra su ficha tÃƒÂ©cnica.
     */
    private void buscarPorPatente() {
        mostrarTitulo("BUSCAR VEHICULO POR PATENTE");
        try {
            String id = entrada.leerTexto(" Patente / identificador: ");
            Vehiculo vehiculo = stockService.buscarPorId(id);
            mostrarDetalleVehiculo(vehiculo);
        } catch (VehiculoNoEncontradoException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo leer el stock. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * Da de baja un vehÃƒÂ­culo por identificador, con confirmaciÃƒÂ³n previa.
     */
    private void bajar() {
        mostrarTitulo("BAJA DE VEHICULO");
        try {
            String id = entrada.leerTexto(" Identificador del vehiculo a dar de baja: ");
            Vehiculo vehiculo = stockService.buscarPorId(id);
            mostrarDetalleVehiculo(vehiculo);
            System.out.println(EstiloConsola.separador());

            boolean confirmado = entrada.confirmar(" Confirma la eliminacion? [S/N]: ");
            if (!confirmado) {
                System.out.println(EstiloConsola.INFO + "Operacion cancelada.");
            } else {
                stockService.baja(id);
                System.out.println(EstiloConsola.OK + "Vehiculo "
                        + EstiloConsola.aAscii(FormatoTexto.aMayusculas(vehiculo.getIdentificador()))
                        + " eliminado del stock.");
            }
        } catch (VehiculoNoEncontradoException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo guardar la baja. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * SubmenÃƒÂº de gestiÃƒÂ³n del catÃƒÂ¡logo de marcas.
     */
    private void gestionarMarcas() {
        boolean volver = false;
        while (!volver) {
            mostrarMenuMarcas();
            int opcion = entrada.leerOpcion(" Seleccione una opcion (0-3): ", 0, 3);
            switch (opcion) {
                case 0:
                    volver = true;
                    break;
                case 1:
                    listarMarcas();
                    break;
                case 2:
                    agregarMarca();
                    break;
                case 3:
                    eliminarMarca();
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Muestra el submenÃƒÂº de marcas.
     */
    private void mostrarMenuMarcas() {
        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.titulo("MENU PRINCIPAL > GESTION DE MARCAS")).append(LS);
        sb.append(" [1] Listar marcas").append(LS);
        sb.append(" [2] Agregar marca").append(LS);
        sb.append(" [3] Eliminar marca").append(LS);
        sb.append(" [0] Volver").append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    /**
     * Lista el catÃƒÂ¡logo de marcas en formato de catÃƒÂ¡logo numerado.
     */
    private void listarMarcas() {
        List<MarcaVehiculo> marcas = marcaService.listarMarcas();
        String cantidad = marcas.size() == 1 ? "1 unidad" : marcas.size() + " unidades";
        mostrarTitulo("MARCAS REGISTRADAS (" + cantidad + ")");
        if (marcas.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay marcas cargadas.");
        } else {
            System.out.print(EstiloConsola.catalogo(nombresDeMarcas(marcas)));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(" Total de registros mostrados: " + marcas.size());
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * Pide el nombre de una marca y la agrega al catÃƒÂ¡logo.
     */
    private void agregarMarca() {
        mostrarTitulo("AGREGAR MARCA");
        try {
            String nombre = entrada.leerTexto(" Nombre de la nueva marca: ");
            MarcaVehiculo marca = marcaService.agregar(nombre);
            System.out.println(EstiloConsola.OK + "Marca agregada: "
                    + EstiloConsola.aAscii(FormatoTexto.aMayusculas(marca.getNombre()))
                    + ".");
        } catch (DatoVehiculoInvalidoException | MarcaDuplicadaException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo guardar el catalogo de marcas. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * Pide una marca del catÃƒÂ¡logo, confirma y la elimina.
     */
    private void eliminarMarca() {
        List<MarcaVehiculo> marcas = marcaService.listarMarcas();
        mostrarTitulo("ELIMINAR MARCA");
        if (marcas.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay marcas cargadas.");
            System.out.println(EstiloConsola.cierre());
            entrada.pausar();
            return;
        }

        System.out.print(EstiloConsola.catalogo(nombresDeMarcas(marcas)));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione la marca a eliminar (1-" + marcas.size() + "): ",
                1, marcas.size());
        MarcaVehiculo marca = marcas.get(opcion - 1);
        System.out.println(EstiloConsola.campo("Marca",
                FormatoTexto.aMayusculas(marca.getNombre())));
        System.out.println(EstiloConsola.separador());

        boolean confirmado = entrada.confirmar(" Confirma la eliminacion? [S/N]: ");
        if (!confirmado) {
            System.out.println(EstiloConsola.INFO + "Operacion cancelada.");
        } else {
            try {
                marcaService.eliminar(marca.getNombre());
                System.out.println(EstiloConsola.OK + "Marca "
                        + EstiloConsola.aAscii(FormatoTexto.aMayusculas(marca.getNombre()))
                        + " eliminada.");
            } catch (MarcaNoEncontradaException | MarcaEnUsoException causa) {
                System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
            } catch (IOException causa) {
                System.out.println(EstiloConsola.ERROR
                        + "No se pudo guardar la eliminacion. Revise el archivo de datos.");
            }
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /* ================= GESTION DE CARROCERIAS ================= */

    private void gestionarCarrocerias() {
        boolean volver = false;
        while (!volver) {
            mostrarMenuCarrocerias();
            int opcion = entrada.leerOpcion(" Seleccione una opcion (0-3): ", 0, 3);
            switch (opcion) {
                case 0:
                    volver = true;
                    break;
                case 1:
                    listarCarrocerias();
                    break;
                case 2:
                    agregarCarroceria();
                    break;
                case 3:
                    eliminarCarroceria();
                    break;
                default:
                    break;
            }
        }
    }

    private void mostrarMenuCarrocerias() {
        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.titulo("MENU PRINCIPAL > GESTION DE CARROCERIAS")).append(LS);
        sb.append(" [1] Listar carrocerias").append(LS);
        sb.append(" [2] Agregar carroceria").append(LS);
        sb.append(" [3] Eliminar carroceria").append(LS);
        sb.append(" [0] Volver").append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    private void listarCarrocerias() {
        List<Carroceria> valores = carroceriaService.listarCarrocerias();
        String cantidad = valores.size() == 1 ? "1 unidad" : valores.size() + " unidades";
        mostrarTitulo("CARROCERIAS REGISTRADAS (" + cantidad + ")");
        if (valores.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay carrocerias cargadas.");
        } else {
            List<String> nombres = new ArrayList<>();
            for (Carroceria v : valores) {
                nombres.add(FormatoTexto.aMayusculas(v.getNombre()));
            }
            System.out.print(EstiloConsola.catalogo(nombres));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(" Total de registros mostrados: " + valores.size());
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    private void agregarCarroceria() {
        mostrarTitulo("AGREGAR CARROCERIA");
        try {
            String nombre = entrada.leerTexto(" Nombre de la nueva carroceria: ");
            Carroceria valor = carroceriaService.agregar(nombre);
            System.out.println(EstiloConsola.OK + "Carroceria agregada: "
                    + EstiloConsola.aAscii(FormatoTexto.aMayusculas(valor.getNombre()))
                    + ".");
        } catch (DatoVehiculoInvalidoException | CarroceriaDuplicadaException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo guardar el catalogo de carrocerias. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    private void eliminarCarroceria() {
        List<Carroceria> valores = carroceriaService.listarCarrocerias();
        mostrarTitulo("ELIMINAR CARROCERIA");
        if (valores.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay carrocerias cargadas.");
            System.out.println(EstiloConsola.cierre());
            entrada.pausar();
            return;
        }

        List<String> nombres = new ArrayList<>();
        for (Carroceria v : valores) {
            nombres.add(FormatoTexto.aMayusculas(v.getNombre()));
        }
        System.out.print(EstiloConsola.catalogo(nombres));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione la carroceria a eliminar (1-" + valores.size() + "): ",
                1, valores.size());
        Carroceria valor = valores.get(opcion - 1);
        System.out.println(EstiloConsola.campo("Carroceria",
                FormatoTexto.aMayusculas(valor.getNombre())));
        System.out.println(EstiloConsola.separador());

        boolean confirmado = entrada.confirmar(" Confirma la eliminacion? [S/N]: ");
        if (!confirmado) {
            System.out.println(EstiloConsola.INFO + "Operacion cancelada.");
        } else {
            try {
                carroceriaService.eliminar(valor.getNombre());
                System.out.println(EstiloConsola.OK + "Carroceria "
                        + EstiloConsola.aAscii(FormatoTexto.aMayusculas(valor.getNombre()))
                        + " eliminada.");
            } catch (CarroceriaNoEncontradaException | CarroceriaEnUsoException causa) {
                System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
            } catch (IOException causa) {
                System.out.println(EstiloConsola.ERROR
                        + "No se pudo guardar la eliminacion. Revise el archivo de datos.");
            }
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /* ================= GESTION DE ESTILOS ================= */

    private void gestionarEstilos() {
        boolean volver = false;
        while (!volver) {
            mostrarMenuEstilos();
            int opcion = entrada.leerOpcion(" Seleccione una opcion (0-3): ", 0, 3);
            switch (opcion) {
                case 0:
                    volver = true;
                    break;
                case 1:
                    listarEstilos();
                    break;
                case 2:
                    agregarEstilo();
                    break;
                case 3:
                    eliminarEstilo();
                    break;
                default:
                    break;
            }
        }
    }

    private void mostrarMenuEstilos() {
        StringBuilder sb = new StringBuilder();
        sb.append(EstiloConsola.titulo("MENU PRINCIPAL > GESTION DE ESTILOS")).append(LS);
        sb.append(" [1] Listar estilos").append(LS);
        sb.append(" [2] Agregar estilo").append(LS);
        sb.append(" [3] Eliminar estilo").append(LS);
        sb.append(" [0] Volver").append(LS);
        sb.append(EstiloConsola.cierre());
        System.out.println(sb);
    }

    private void listarEstilos() {
        List<EstiloMotocicleta> valores = estiloService.listarEstilos();
        String cantidad = valores.size() == 1 ? "1 unidad" : valores.size() + " unidades";
        mostrarTitulo("ESTILOS REGISTRADOS (" + cantidad + ")");
        if (valores.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay estilos cargados.");
        } else {
            List<String> nombres = new ArrayList<>();
            for (EstiloMotocicleta v : valores) {
                nombres.add(FormatoTexto.aMayusculas(v.getNombre()));
            }
            System.out.print(EstiloConsola.catalogo(nombres));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(" Total de registros mostrados: " + valores.size());
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    private void agregarEstilo() {
        mostrarTitulo("AGREGAR ESTILO");
        try {
            String nombre = entrada.leerTexto(" Nombre del nuevo estilo: ");
            EstiloMotocicleta valor = estiloService.agregar(nombre);
            System.out.println(EstiloConsola.OK + "Estilo agregado: "
                    + EstiloConsola.aAscii(FormatoTexto.aMayusculas(valor.getNombre()))
                    + ".");
        } catch (DatoVehiculoInvalidoException | EstiloMotocicletaDuplicadoException causa) {
            System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
        } catch (IOException causa) {
            System.out.println(EstiloConsola.ERROR
                    + "No se pudo guardar el catalogo de estilos. Revise el archivo de datos.");
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    private void eliminarEstilo() {
        List<EstiloMotocicleta> valores = estiloService.listarEstilos();
        mostrarTitulo("ELIMINAR ESTILO");
        if (valores.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + "No hay estilos cargados.");
            System.out.println(EstiloConsola.cierre());
            entrada.pausar();
            return;
        }

        List<String> nombres = new ArrayList<>();
        for (EstiloMotocicleta v : valores) {
            nombres.add(FormatoTexto.aMayusculas(v.getNombre()));
        }
        System.out.print(EstiloConsola.catalogo(nombres));
        System.out.println(EstiloConsola.separador());
        int opcion = entrada.leerOpcion(
                " Seleccione el estilo a eliminar (1-" + valores.size() + "): ",
                1, valores.size());
        EstiloMotocicleta valor = valores.get(opcion - 1);
        System.out.println(EstiloConsola.campo("Estilo",
                FormatoTexto.aMayusculas(valor.getNombre())));
        System.out.println(EstiloConsola.separador());

        boolean confirmado = entrada.confirmar(" Confirma la eliminacion? [S/N]: ");
        if (!confirmado) {
            System.out.println(EstiloConsola.INFO + "Operacion cancelada.");
        } else {
            try {
                estiloService.eliminar(valor.getNombre());
                System.out.println(EstiloConsola.OK + "Estilo "
                        + EstiloConsola.aAscii(FormatoTexto.aMayusculas(valor.getNombre()))
                        + " eliminado.");
            } catch (EstiloMotocicletaNoEncontradaException | EstiloMotocicletaEnUsoException causa) {
                System.out.println(EstiloConsola.ERROR + EstiloConsola.aAscii(causa.getMessage()));
            } catch (IOException causa) {
                System.out.println(EstiloConsola.ERROR
                        + "No se pudo guardar la eliminacion. Revise el archivo de datos.");
            }
        }
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * Imprime un encabezado de pantalla con el tÃƒÂ­tulo centrado.
     *
     * @param texto tÃƒÂ­tulo de la pantalla
     */
    private void mostrarTitulo(String texto) {
        System.out.println(EstiloConsola.titulo(texto));
    }

    /**
     * Muestra la ficha resumida de un vehÃƒÂ­culo.
     *
     * @param vehiculo vehÃƒÂ­culo a mostrar
     */
    private void mostrarDetalleVehiculo(Vehiculo vehiculo) {
        System.out.println(EstiloConsola.campo("ID",
                FormatoTexto.aMayusculas(vehiculo.getIdentificador())));
        System.out.println(EstiloConsola.campo("Marca",
                FormatoTexto.aMayusculas(vehiculo.getMarca().getNombre())));
        System.out.println(EstiloConsola.campo("Modelo",
                FormatoTexto.capitalizarPrimera(vehiculo.getModelo())));
        System.out.println(EstiloConsola.campo("Anio",
                String.valueOf(vehiculo.getAnio())));
        System.out.println(EstiloConsola.campo("Color",
                FormatoTexto.capitalizarPrimera(vehiculo.getColor())));
        System.out.println(EstiloConsola.campo("Condicion",
                vehiculo.getCondicion().name()));
        System.out.println(EstiloConsola.campo("Kilometraje",
                String.valueOf(vehiculo.getKilometraje())));
        System.out.println(EstiloConsola.campo("Valor",
                EstiloConsola.formatearMoneda(vehiculo.getValorComercial())));

        if (vehiculo instanceof Auto) {
            System.out.println(EstiloConsola.campo("Carroceria",
                    FormatoTexto.aMayusculas(((Auto) vehiculo).getCarroceria().getNombre())));
        } else if (vehiculo instanceof Camioneta) {
            System.out.println(EstiloConsola.campo("Carroceria",
                    FormatoTexto.aMayusculas(((Camioneta) vehiculo).getCarroceria().getNombre())));
        } else if (vehiculo instanceof Motocicleta) {
            System.out.println(EstiloConsola.campo("Estilo",
                    FormatoTexto.aMayusculas(((Motocicleta) vehiculo).getEstilo().getNombre())));
        }
    }

    /**
     * Imprime una tabla de vehÃƒÂ­culos ordenada por identificador, con total y
     * pausa de lectura.
     *
     * @param vehiculos    lista a mostrar
     * @param titulo       tÃƒÂ­tulo de la pantalla
     * @param mensajeVacio mensaje para el estado sin resultados
     */
    private void mostrarListado(List<Vehiculo> vehiculos, String titulo, String mensajeVacio) {
        List<Vehiculo> ordenados = new ArrayList<>(vehiculos);
        Collections.sort(ordenados, new Comparator<Vehiculo>() {
            @Override
            public int compare(Vehiculo a, Vehiculo b) {
                String idA = a.getIdentificador() == null ? "" : a.getIdentificador();
                String idB = b.getIdentificador() == null ? "" : b.getIdentificador();
                return idA.compareToIgnoreCase(idB);
            }
        });

        String cantidad = ordenados.size() == 1
                ? "1 unidad" : ordenados.size() + " unidades";
        System.out.println(EstiloConsola.titulo(titulo + " (" + cantidad + ")"));

        if (ordenados.isEmpty()) {
            System.out.println(EstiloConsola.AVISO + mensajeVacio);
            System.out.println(EstiloConsola.separador());
            System.out.println(" Total de registros mostrados: 0");
            System.out.println(EstiloConsola.cierre());
            entrada.pausar();
            return;
        }

        System.out.println(cabeceraTabla());
        System.out.println(EstiloConsola.separador());
        for (Vehiculo vehiculo : ordenados) {
            System.out.println(filaTabla(vehiculo));
        }
        System.out.println(EstiloConsola.separador());
        System.out.println(" Total de registros mostrados: " + ordenados.size());
        System.out.println(EstiloConsola.cierre());
        entrada.pausar();
    }

    /**
     * Arma la cabecera fija de la tabla de vehÃƒÂ­culos.
     *
     * @return cabecera alineada al ancho estÃƒÂ¡ndar
     */
    private String cabeceraTabla() {
        return EstiloConsola.texto("ID", 12) + " - "
                + EstiloConsola.texto("MARCA", 10) + " - "
                + EstiloConsola.texto("MODELO", 10) + " - "
                + EstiloConsola.numero("ANIO", 4) + " - "
                + EstiloConsola.numero("KM", 7) + " - "
                + EstiloConsola.texto("COND", 5) + " - "
                + EstiloConsola.texto("CARROC/ESTILO", 14) + " - "
                + EstiloConsola.numero("VALOR", 13);
    }

    /**
     * Arma una fila de la tabla de vehÃƒÂ­culos.
     *
     * @param vehiculo vehÃƒÂ­culo a mostrar
     * @return fila alineada al ancho estÃƒÂ¡ndar
     */
    private String filaTabla(Vehiculo vehiculo) {
        String extra = "";
        if (vehiculo instanceof Auto) {
            extra = FormatoTexto.aMayusculas(((Auto) vehiculo).getCarroceria().getNombre());
        } else if (vehiculo instanceof Camioneta) {
            extra = FormatoTexto.aMayusculas(((Camioneta) vehiculo).getCarroceria().getNombre());
        } else if (vehiculo instanceof Motocicleta) {
            extra = FormatoTexto.aMayusculas(((Motocicleta) vehiculo).getEstilo().getNombre());
        }
        return EstiloConsola.texto(
                FormatoTexto.aMayusculas(vehiculo.getIdentificador()), 12) + " - "
                + EstiloConsola.texto(
                FormatoTexto.aMayusculas(vehiculo.getMarca().getNombre()), 10) + " - "
                + EstiloConsola.texto(
                FormatoTexto.capitalizarPrimera(vehiculo.getModelo()), 10) + " - "
                + EstiloConsola.numero(String.valueOf(vehiculo.getAnio()), 4) + " - "
                + EstiloConsola.numero(String.valueOf(vehiculo.getKilometraje()), 7) + " - "
                + EstiloConsola.texto(vehiculo.getCondicion().name(), 5) + " - "
                + EstiloConsola.texto(extra, 14) + " - "
                + EstiloConsola.numero(
                EstiloConsola.formatearMoneda(vehiculo.getValorComercial()), 13);
    }

    /**
     * Convierte las marcas a nombres visibles para un catÃƒÂ¡logo.
     *
     * @param marcas marcas del catÃƒÂ¡logo
     * @return lista de nombres capitalizados
     */
    private List<String> nombresDeMarcas(List<MarcaVehiculo> marcas) {
        List<String> nombres = new ArrayList<>();
        for (MarcaVehiculo marca : marcas) {
            nombres.add(FormatoTexto.aMayusculas(marca.getNombre()));
        }
        return nombres;
    }
}


