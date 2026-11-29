package diseno;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

import negocio.util.FormatoTexto;

/**
 * Estilo visual compartido por todas las pantallas de la consola.
 *
 * <p>Centraliza el ancho, los bordes, el centrado, la normalización ASCII, el
 * formato de columnas y los catálogos. No lee datos, no guarda estado y no
 * contiene reglas de negocio: es una clase de utilidades estáticas.</p>
 */
public final class EstiloConsola {

    /** Ancho único de todas las líneas de la interfaz. */
    public static final int ANCHO = 100;

    /** Prefijo de una operación exitosa. */
    public static final String OK = "[OK] ";

    /** Prefijo de una validación o un error de negocio. */
    public static final String ERROR = "[ERROR] ";

    /** Prefijo de una alerta no bloqueante o un estado vacío. */
    public static final String AVISO = "[AVISO] ";

    /** Prefijo de una aclaración de flujo o una cancelación. */
    public static final String INFO = "[INFO] ";

    /** Separador de línea dependiente de la plataforma. */
    private static final String LS = System.lineSeparator();

    /** Ancho reservado para las etiquetas de los formularios y detalles. */
    private static final int ANCHO_ETIQUETA = 19;

    /** Cantidad máxima de columnas de un catálogo. */
    private static final int MAX_COLUMNAS = 5;

    /** Evita la instanciación de una clase utilitaria. */
    private EstiloConsola() {
    }

    /**
     * Arma una línea completa repitiendo un carácter.
     *
     * @param caracter carácter de la línea
     * @return línea de {@link #ANCHO} caracteres
     */
    public static String linea(char caracter) {
        StringBuilder sb = new StringBuilder(ANCHO);
        for (int i = 0; i < ANCHO; i++) {
            sb.append(caracter);
        }
        return sb.toString();
    }

    /**
     * Línea de separación interna con {@code -}.
     *
     * @return separador de ancho completo
     */
    public static String separador() {
        return linea('-');
    }

    /**
     * Línea de cierre con {@code =}.
     *
     * @return cierre de ancho completo
     */
    public static String cierre() {
        return linea('=');
    }

    /**
     * Arma un encabezado de tres líneas con el título centrado.
     *
     * @param texto título de la pantalla
     * @return cierre, título centrado y cierre, separados por salto de línea
     */
    public static String titulo(String texto) {
        String limpio = aAscii(texto);
        return cierre() + LS + centrar(limpio) + LS + cierre();
    }

    /**
     * Centra un texto dentro del ancho estándar.
     *
     * @param texto texto a centrar
     * @return texto con relleno a la izquierda y sin espacios finales
     */
    public static String centrar(String texto) {
        String limpio = aAscii(texto);
        if (limpio.length() > ANCHO) {
            limpio = truncar(limpio, ANCHO);
        }
        int espacios = (ANCHO - limpio.length()) / 2;
        StringBuilder sb = new StringBuilder(ANCHO);
        for (int i = 0; i < espacios; i++) {
            sb.append(' ');
        }
        sb.append(limpio);
        return sb.toString();
    }

    /**
     * Convierte un texto a ASCII para poder medirlo y alinearlo en consola.
     *
     * <p>Los acentos se separan con {@link Normalizer} y se descartan las
     * marcas diacríticas. Los caracteres sin equivalente ASCII se reemplazan
     * por {@code ?}. El dato original del modelo no se modifica.</p>
     *
     * @param valor texto original; puede ser nulo
     * @return texto ASCII, nunca nulo
     */
    public static String aAscii(String valor) {
        if (valor == null) {
            return "";
        }
        String normalizado = Normalizer.normalize(valor, Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(normalizado.length());
        int i = 0;
        while (i < normalizado.length()) {
            int codigo = normalizado.codePointAt(i);
            i += Character.charCount(codigo);
            if (codigo >= 32 && codigo <= 126) {
                sb.append((char) codigo);
            } else if (codigo == '\n' || codigo == '\r' || codigo == '\t') {
                sb.append(' ');
            } else if (Character.getType(codigo) == Character.NON_SPACING_MARK) {
                // Marca diacrítica ya separada por Normalizer: se descarta.
            } else {
                sb.append(reemplazoAscii(codigo));
            }
        }
        return sb.toString();
    }

    /**
     * Devuelve el reemplazo ASCII de un carácter sin descomposición NFD.
     *
     * @param codigo punto de código original
     * @return texto ASCII equivalente o {@code "?"}
     */
    private static String reemplazoAscii(int codigo) {
        switch (codigo) {
            case '\u00DF':
                return "ss";
            case '\u00C6':
                return "AE";
            case '\u00E6':
                return "ae";
            case '\u00D8':
                return "O";
            case '\u00F8':
                return "o";
            case '\u00D0':
                return "D";
            case '\u00F0':
                return "d";
            case '\u00DE':
                return "TH";
            case '\u00FE':
                return "th";
            case '\u0141':
                return "L";
            case '\u0142':
                return "l";
            case '\u0152':
                return "OE";
            case '\u0153':
                return "oe";
            case '\u00BF':
            case '\u00A1':
            case '\u00B0':
                return "";
            case '\u201C':
            case '\u201D':
                return "\"";
            case '\u2018':
            case '\u2019':
                return "'";
            case '\u2013':
            case '\u2014':
                return "-";
            case '\u2026':
                return "...";
            default:
                return "?";
        }
    }

    /**
     * Ajusta un texto a una columna alineada a la izquierda.
     *
     * @param valor texto original
     * @param ancho ancho de la columna
     * @return texto ASCII truncado con {@code ...} si hace falta y rellenado
     */
    public static String texto(String valor, int ancho) {
        String limpio = aAscii(valor);
        if (limpio.length() > ancho) {
            limpio = truncar(limpio, ancho);
        }
        return String.format(Locale.ROOT, "%-" + ancho + "s", limpio);
    }

    /**
     * Ajusta un valor numérico a una columna alineada a la derecha.
     *
     * @param valor texto original
     * @param ancho ancho de la columna
     * @return texto ASCII truncado con {@code ...} si hace falta y rellenado
     */
    public static String numero(String valor, int ancho) {
        String limpio = aAscii(valor);
        if (limpio.length() > ancho) {
            limpio = truncar(limpio, ancho);
        }
        return String.format(Locale.ROOT, "%" + ancho + "s", limpio);
    }

    /**
     * Recorta un texto al ancho indicado, agregando {@code ...} si sobra.
     *
     * @param valor texto ASCII
     * @param ancho ancho máximo
     * @return texto recortado
     */
    private static String truncar(String valor, int ancho) {
        if (ancho <= 3) {
            return valor.substring(0, ancho);
        }
        return valor.substring(0, ancho - 3) + "...";
    }

    /**
     * Arma una fila de detalle con la etiqueta alineada.
     *
     * @param etiqueta nombre del campo
     * @param valor    valor del campo
     * @return línea con sangría, etiqueta y valor
     */
    public static String campo(String etiqueta, String valor) {
        String etiquetaLimpia = texto(etiqueta, ANCHO_ETIQUETA);
        int disponible = ANCHO - 1 - ANCHO_ETIQUETA - 2;
        String valorLimpio = aAscii(valor);
        if (valorLimpio.length() > disponible) {
            valorLimpio = truncar(valorLimpio, disponible);
        }
        return " " + etiquetaLimpia + ": " + valorLimpio;
    }

    /**
     * Formatea un valor comercial con el formato único del proyecto.
     *
     * @param valor valor comercial
     * @return representación con separador de miles y dos decimales
     */
    public static String formatearMoneda(double valor) {
        return FormatoTexto.formatearValor(valor);
    }

    /**
     * Arma un catálogo numerado de hasta cinco columnas.
     *
     * <p>El ancho de cada columna se calcula con el texto ASCII más largo. La
     * última columna de cada fila no lleva espacios finales.</p>
     *
     * @param opciones textos de las opciones, sin numerar
     * @return catálogo listo para imprimir; vacío si no hay opciones
     */
    public static String catalogo(List<String> opciones) {
        if (opciones == null || opciones.isEmpty()) {
            return "";
        }
        int cantidad = opciones.size();
        int anchoIndice = String.valueOf(cantidad).length();
        int anchoTexto = 0;
        for (String opcion : opciones) {
            int largo = aAscii(opcion).length();
            if (largo > anchoTexto) {
                anchoTexto = largo;
            }
        }
        int disponible = ANCHO - 1;
        int maximoTexto = disponible - anchoIndice - 4;
        if (maximoTexto < 1) {
            maximoTexto = 1;
        }
        if (anchoTexto > maximoTexto) {
            anchoTexto = maximoTexto;
        }
        int anchoColumna = anchoIndice + 2 + anchoTexto + 2;
        int columnas = Math.min(MAX_COLUMNAS, Math.max(1, disponible / anchoColumna));
        StringBuilder sb = new StringBuilder();
        int enFila = 0;
        for (int i = 0; i < cantidad; i++) {
            String opcion = aAscii(opciones.get(i));
            if (opcion.length() > anchoTexto) {
                opcion = truncar(opcion, anchoTexto);
            }
            if (enFila == 0) {
                sb.append(' ');
            }
            sb.append(String.format(Locale.ROOT,
                    "%" + anchoIndice + "d. %-" + anchoTexto + "s  ", i + 1, opcion));
            enFila++;
            if (enFila == columnas) {
                recortarFinal(sb);
                sb.append(LS);
                enFila = 0;
            }
        }
        if (enFila > 0) {
            recortarFinal(sb);
            sb.append(LS);
        }
        return sb.toString();
    }

    /**
     * Quita los espacios finales acumulados en un {@link StringBuilder}.
     *
     * @param sb texto a recortar
     */
    private static void recortarFinal(StringBuilder sb) {
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ') {
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
