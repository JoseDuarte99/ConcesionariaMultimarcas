package diseno;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

import negocio.modelo.enums.CondicionVehiculo;

/**
 * Lectura y validación sintáctica de los datos ingresados por consola.
 *
 * <p>Concentra el único {@link Scanner} del proyecto para no perder caracteres
 * entre lecturas. Cada método de lectura reintenta el mismo campo ante una
 * entrada inválida, informando con {@link EstiloConsola#ERROR}; así el
 * formulario no se reinicia ni se pierde lo ya ingresado.</p>
 *
 * <p>No contiene reglas de negocio: solo verifica formato (texto no vacío,
 * entero, decimal, rango de opción, condición {@code N}/{@code U} y
 * confirmación {@code S}/{@code N}). Las invariantes del dominio se validan en
 * el modelo y en el servicio.</p>
 */
public class EntradaConsola implements AutoCloseable {

    /** Lector compartido de la entrada estándar. */
    private final Scanner lector;

    /**
     * Crea el lector asociado a la entrada estándar.
     */
    public EntradaConsola() {
        this.lector = new Scanner(System.in);
    }

    /**
     * Lee una línea no vacía y la devuelve sin espacios periféricos.
     *
     * @param mensaje texto a mostrar antes de la lectura
     * @return texto ingresado, recortado
     */
    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = leerLinea();
            if (!valor.trim().isEmpty()) {
                return valor.trim();
            }
            System.out.println(EstiloConsola.ERROR
                    + "El campo no puede estar vacio. Reintente.");
        }
    }

    /**
     * Lee un número entero mediante {@link Integer#parseInt(String)}.
     *
     * @param mensaje texto a mostrar antes de la lectura
     * @return entero parseado
     */
    public int leerEntero(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException causa) {
                System.out.println(EstiloConsola.ERROR
                        + "Se esperaba un numero entero. Reintente.");
            }
        }
    }

    /**
     * Lee un entero que además debe ser mayor o igual que un mínimo.
     *
     * @param mensaje texto a mostrar antes de la lectura
     * @param minimo  valor mínimo aceptado
     * @return entero válido
     */
    public int leerEntero(String mensaje, int minimo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo) {
                return valor;
            }
            System.out.println(EstiloConsola.ERROR
                    + "El valor debe ser mayor o igual a " + minimo + ". Reintente.");
        }
    }

    /**
     * Lee un número decimal mediante {@link Double#parseDouble(String)}.
     *
     * @param mensaje texto a mostrar antes de la lectura
     * @return decimal parseado
     */
    public double leerDecimal(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return Double.parseDouble(texto);
            } catch (NumberFormatException causa) {
                System.out.println(EstiloConsola.ERROR
                        + "Se esperaba un numero decimal. Reintente.");
            }
        }
    }

    /**
     * Lee un decimal finito que además debe ser mayor o igual que un mínimo.
     *
     * @param mensaje texto a mostrar antes de la lectura
     * @param minimo  valor mínimo aceptado
     * @return decimal válido
     */
    public double leerDecimal(String mensaje, double minimo) {
        while (true) {
            double valor = leerDecimal(mensaje);
            if (!Double.isNaN(valor) && !Double.isInfinite(valor) && valor >= minimo) {
                return valor;
            }
            System.out.println(EstiloConsola.ERROR
                    + "El valor debe ser un numero finito mayor o igual a "
                    + minimo + ". Reintente.");
        }
    }

    /**
     * Lee una opción numérica dentro de un rango cerrado.
     *
     * @param mensaje texto a mostrar antes de la lectura
     * @param minimo  valor mínimo aceptado
     * @param maximo  valor máximo aceptado
     * @return opción válida
     */
    public int leerOpcion(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String texto = leerLinea().trim();
            try {
                int opcion = Integer.parseInt(texto);
                if (opcion >= minimo && opcion <= maximo) {
                    return opcion;
                }
            } catch (NumberFormatException causa) {
                // La entrada no es un número: se informa abajo con el mensaje canónico.
            }
            System.out.println(EstiloConsola.ERROR
                    + "Opcion invalida. Ingrese un numero entre "
                    + minimo + " y " + maximo + ".");
        }
    }

    /**
     * Pide la condición comercial con el formato canónico {@code N}/{@code U}.
     *
     * @return {@link CondicionVehiculo#NUEVO} o {@link CondicionVehiculo#USADO}
     */
    public CondicionVehiculo pedirCondicion() {
        while (true) {
            System.out.print(" Condicion [N = Nuevo / U = Usado]: ");
            String texto = leerLinea().trim().toUpperCase(Locale.ROOT);
            if (texto.equals("N")) {
                return CondicionVehiculo.NUEVO;
            }
            if (texto.equals("U")) {
                return CondicionVehiculo.USADO;
            }
            System.out.println(EstiloConsola.ERROR
                    + "Valor invalido. Ingrese N (nuevo) o U (usado).");
        }
    }

    /**
     * Pide una confirmación {@code S}/{@code N} y reintenta si la entrada no
     * es válida.
     *
     * @param pregunta texto completo del prompt, incluido {@code [S/N]}
     * @return {@code true} para sí, {@code false} para no
     */
    public boolean confirmar(String pregunta) {
        while (true) {
            System.out.print(pregunta);
            String texto = leerLinea().trim().toUpperCase(Locale.ROOT);
            if (texto.equals("S")) {
                return true;
            }
            if (texto.equals("N")) {
                return false;
            }
            System.out.println(EstiloConsola.ERROR + "Ingrese S (si) o N (no).");
        }
    }

    /**
     * Espera a que el usuario presione Enter sin validar el contenido.
     *
     * @param mensaje texto a mostrar antes de la espera
     */
    public void esperarEnter(String mensaje) {
        System.out.print(mensaje);
        leerLinea();
    }

    /**
     * Pausa de lectura antes de redibujar un menú.
     */
    public void pausar() {
        System.out.println();
        esperarEnter(" Presione Enter para continuar... ");
    }

    /**
     * Lee una línea controlando el fin de la entrada estándar.
     *
     * <p>{@link Scanner#nextLine()} no devuelve {@code null} en fin de entrada:
     * lanza {@link NoSuchElementException}. Por eso se consulta
     * {@link Scanner#hasNextLine()} antes y, si no hay más entrada, se informa
     * el aviso y se propaga la excepción para cerrar ordenadamente.</p>
     *
     * @return línea leída
     * @throws NoSuchElementException si la entrada estándar terminó
     */
    private String leerLinea() {
        if (!lector.hasNextLine()) {
            System.out.println();
            System.out.println(EstiloConsola.AVISO
                    + "Entrada finalizada. Cerrando el sistema.");
            throw new NoSuchElementException("Fin de la entrada estandar.");
        }
        return lector.nextLine();
    }

    /**
     * Cierra el lector y la entrada estándar al finalizar la aplicación.
     */
    @Override
    public void close() {
        lector.close();
    }
}


