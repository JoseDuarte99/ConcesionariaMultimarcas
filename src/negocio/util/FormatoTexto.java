package negocio.util;

import java.util.Locale;

/**
 * Utilidades de normalización y presentación de textos del dominio.
 *
 * <p>La persistencia se realiza siempre en minúsculas; la presentación en
 * pantalla aplica capitalización según el contexto (primera letra o cada
 * palabra). Esta clase concentra ambas reglas para que modelo y vista las
 * compartan sin duplicar lógica.</p>
 */
public final class FormatoTexto {
    /** Evita la instanciación de una clase utilitaria. */
    private FormatoTexto() {
    }

    /**
     * Normaliza un texto para persistencia: recorta espacios periféricos y
     * convierte a minúsculas.
     *
     * @param valor texto original; puede ser nulo
     * @return texto normalizado o {@code null} si la entrada es nula
     */
    public static String aMinusculas(String valor) {
        if (valor == null) {
            return null;
        }
        return valor.trim().toLowerCase(Locale.ROOT);
    }

    /**
     * Capitaliza la primera letra del texto completo.
     *
     * @param valor texto en minúsculas (o cualquier capitalización)
     * @return texto con la primera letra en mayúscula; vacío si la entrada es nula o vacía
     */
    public static String capitalizarPrimera(String valor) {
        if (valor == null || valor.isEmpty()) {
            return valor == null ? "" : valor;
        }
        return Character.toUpperCase(valor.charAt(0)) + valor.substring(1);
    }

    /**
     * Formatea un valor comercial con separador de miles y dos decimales.
     *
     * @param valor valor comercial
     * @return representación legible, por ejemplo "20.000.000,00"
     */
    public static String formatearValor(double valor) {
        return String.format(java.util.Locale.forLanguageTag("es-AR"), "%,.2f", valor);
    }

    /**
     * Capitaliza la primera letra de cada palabra (Title Case), útil para
     * valores que funcionan como opción de menú.
     *
     * @param valor texto en minúsculas (o cualquier capitalización)
     * @return texto con la primera letra de cada palabra en mayúscula
     */
    public static String capitalizarPalabras(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return valor == null ? "" : valor;
        }
        String[] palabras = valor.trim().split("\\s+");
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            if (i > 0) {
                resultado.append(' ');
            }
            String palabra = palabras[i];
            if (!palabra.isEmpty()) {
                resultado.append(Character.toUpperCase(palabra.charAt(0)));
                if (palabra.length() > 1) {
                    resultado.append(palabra.substring(1).toLowerCase(Locale.ROOT));
                }
            }
        }
        return resultado.toString();
    }

    /**
     * Convierte un texto a mayúsculas completas, útil para mostrar catálogos
     * y valores de dominio en consola.
     *
     * @param valor texto original; puede ser nulo
     * @return texto en mayúsculas o cadena vacía si es nulo
     */
    public static String aMayusculas(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.toUpperCase(Locale.ROOT);
    }
}

