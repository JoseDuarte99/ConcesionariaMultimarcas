package negocio.util;

import java.util.Locale;

/**
 * Utilidades de normalizaciÃƒÂ³n y presentaciÃƒÂ³n de textos del dominio.
 *
 * <p>La persistencia se realiza siempre en minÃƒÂºsculas; la presentaciÃƒÂ³n en
 * pantalla aplica capitalizaciÃƒÂ³n segÃƒÂºn el contexto (primera letra o cada
 * palabra). Esta clase concentra ambas reglas para que modelo y vista las
 * compartan sin duplicar lÃƒÂ³gica.</p>
 */
public final class FormatoTexto {
    /** Evita la instanciaciÃƒÂ³n de una clase utilitaria. */
    private FormatoTexto() {
    }

    /**
     * Normaliza un texto para persistencia: recorta espacios perifÃƒÂ©ricos y
     * convierte a minÃƒÂºsculas.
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
     * @param valor texto en minÃƒÂºsculas (o cualquier capitalizaciÃƒÂ³n)
     * @return texto con la primera letra en mayÃƒÂºscula; vacÃƒÂ­o si la entrada es nula o vacÃƒÂ­a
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
     * @return representaciÃƒÂ³n legible, por ejemplo "20.000.000,00"
     */
    public static String formatearValor(double valor) {
        return String.format(java.util.Locale.forLanguageTag("es-AR"), "%,.2f", valor);
    }

    /**
     * Capitaliza la primera letra de cada palabra (Title Case), ÃƒÂºtil para
     * valores que funcionan como opciÃƒÂ³n de menÃƒÂº.
     *
     * @param valor texto en minÃƒÂºsculas (o cualquier capitalizaciÃƒÂ³n)
     * @return texto con la primera letra de cada palabra en mayÃƒÂºscula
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
     * Convierte un texto a mayÃƒÂºsculas completas, ÃƒÂºtil para mostrar catÃƒÂ¡logos
     * y valores de dominio en consola.
     *
     * @param valor texto original; puede ser nulo
     * @return texto en mayÃƒÂºsculas o cadena vacÃƒÂ­a si es nulo
     */
    public static String aMayusculas(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.toUpperCase(Locale.ROOT);
    }
}

