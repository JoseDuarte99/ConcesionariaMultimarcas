package negocio.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import negocio.excepciones.DatoVehiculoInvalidoException;
import negocio.modelo.Carroceria;

/**
 * Repositorio de carrocerÃƒÂ­as persistido en un archivo de texto.
 *
 * <p>Cada lÃƒÂ­nea del archivo contiene el nombre de una carrocerÃƒÂ­a. Los recursos se
 * cierran con try-with-resources; los errores de E/S se informan con
 * {@link IOException} y no se imprime por consola.</p>
 *
 * <p>El archivo se crea automÃƒÂ¡ticamente si no existe, de modo que la carga
 * inicial nunca falle por ausencia del archivo.</p>
 */
public class RepositorioCarrocerias {

    /** Archivo donde se guardan las carrocerÃƒÂ­as. */
    private final Path archivo;

    /** CarrocerÃƒÂ­as que se cargan por defecto si el archivo no existe. */
    private static final String[] CARROCERIAS_POR_DEFECTO = {
            "sedan", "hatchback", "suv", "coupe", "pickup", "furgon"
    };

    /**
     * Crea el repositorio con la ruta indicada.
     *
     * @param archivo ruta del archivo de texto; no puede ser nula
     */
    public RepositorioCarrocerias(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo, "La ruta del archivo es obligatoria.");
    }

    /**
     * Devuelve la ruta configurada, ÃƒÂºtil para diagnÃƒÂ³stico.
     *
     * @return ruta del archivo de carrocerÃƒÂ­as
     */
    public Path getArchivo() {
        return archivo;
    }

    /**
     * Garantiza que el archivo y su directorio existan, creÃƒÂ¡ndolos si es
     * necesario.
     *
     * @throws IOException si falla la creaciÃƒÂ³n
     */
    public void asegurarArchivo() throws IOException {
        Path carpeta = archivo.getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
        if (!Files.exists(archivo)) {
            Files.createFile(archivo);
            try (BufferedWriter escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
                for (String valor : CARROCERIAS_POR_DEFECTO) {
                    escritor.write(valor);
                    escritor.newLine();
                }
            }
        }
    }

    /**
     * Lee todas las carrocerÃƒÂ­as persistidas.
     *
     * @return lista nueva con las carrocerÃƒÂ­as; vacÃƒÂ­a si el archivo no existe
     * @throws IOException si falla la lectura o algÃƒÂºn registro es invÃƒÂ¡lido
     */
    public List<Carroceria> leerTodos() throws IOException {
        List<Carroceria> resultado = new ArrayList<>();
        if (!Files.exists(archivo)) {
            asegurarArchivo();
            return resultado;
        }

        try (BufferedReader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String normalizada = linea.trim();
                if (normalizada.isEmpty()) {
                    continue;
                }
                try {
                    resultado.add(new Carroceria(normalizada));
                } catch (DatoVehiculoInvalidoException causa) {
                    throw new IOException("Carroceria invalida en el archivo de carrocerias: " + normalizada, causa);
                }
            }
        }
        return resultado;
    }

    /**
     * Agrega una carrocerÃƒÂ­a al final del archivo sin releer todo su contenido.
     *
     * @param valor carrocerÃƒÂ­a a persistir; no puede ser nula
     * @throws IOException si falla la escritura
     */
    public void append(Carroceria valor) throws IOException {
        if (valor == null) {
            throw new IOException("No se puede guardar una carroceria nula.");
        }
        asegurarArchivo();
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                java.nio.file.StandardOpenOption.APPEND)) {
            escritor.write(valor.getNombre());
            escritor.newLine();
        }
    }

    /**
     * Sobrescribe el archivo con el conjunto de carrocerÃƒÂ­as indicado.
     *
     * @param valores carrocerÃƒÂ­as a persistir
     * @throws IOException si falla la escritura
     */
    public void sobrescribir(Iterable<Carroceria> valores) throws IOException {
        asegurarArchivo();
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
            if (valores != null) {
                for (Carroceria valor : valores) {
                    if (valor != null) {
                        escritor.write(valor.getNombre());
                        escritor.newLine();
                    }
                }
            }
        }
    }
}

