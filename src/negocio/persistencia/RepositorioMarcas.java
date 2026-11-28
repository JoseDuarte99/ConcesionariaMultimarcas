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
import negocio.modelo.MarcaVehiculo;

/**
 * Repositorio de marcas de vehÃƒÂ­culos persistido en un archivo de texto.
 *
 * <p>Cada lÃƒÂ­nea del archivo contiene el nombre de una marca. Los recursos se
 * cierran con try-with-resources; los errores de E/S se informan con
 * {@link IOException} y no se imprime por consola.</p>
 *
 * <p>El archivo se crea automÃƒÂ¡ticamente si no existe, de modo que la carga
 * inicial nunca falle por ausencia del archivo.</p>
 */
public class RepositorioMarcas {

    /** Archivo donde se guardan las marcas. */
    private final Path archivo;

    /**
     * Crea el repositorio con la ruta indicada.
     *
     * @param archivo ruta del archivo de texto; no puede ser nula
     */
    public RepositorioMarcas(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo, "La ruta del archivo es obligatoria.");
    }

    /**
     * Devuelve la ruta configurada, ÃƒÂºtil para diagnÃƒÂ³stico.
     *
     * @return ruta del archivo de marcas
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
    /** Marcas que se cargan por defecto si el archivo no existe. */
    private static final String[] MARCAS_POR_DEFECTO = { "toyota", "ford", "renault" };

    public void asegurarArchivo() throws IOException {
        Path carpeta = archivo.getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
        if (!Files.exists(archivo)) {
            Files.createFile(archivo);
            // Carga inicial con marcas por defecto para que el sistema
            // arranque con un catÃƒÂ¡logo mÃƒÂ­nimo utilizable.
            try (BufferedWriter escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
                for (String marca : MARCAS_POR_DEFECTO) {
                    escritor.write(marca);
                    escritor.newLine();
                }
            }
        }
    }

    /**
     * Lee todas las marcas persistidas.
     *
     * @return lista nueva con las marcas; vacÃƒÂ­a si el archivo no existe
     * @throws IOException si falla la lectura o algÃƒÂºn registro es invÃƒÂ¡lido
     */
    public List<MarcaVehiculo> leerTodos() throws IOException {
        List<MarcaVehiculo> resultado = new ArrayList<>();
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
                    resultado.add(new MarcaVehiculo(normalizada));
                } catch (DatoVehiculoInvalidoException causa) {
                    throw new IOException("Marca invÃƒÂ¡lida en el archivo de marcas: " + normalizada, causa);
                }
            }
        }
        return resultado;
    }

    /**
     * Agrega una marca al final del archivo sin releer todo su contenido.
     *
     * <p>La validaciÃƒÂ³n de duplicados se realiza en la capa de servicio sobre el
     * {@link java.util.Set} en memoria; este mÃƒÂ©todo solo persiste.</p>
     *
     * @param marca marca a persistir; no puede ser nula
     * @throws IOException si falla la escritura
     */
    public void append(MarcaVehiculo marca) throws IOException {
        if (marca == null) {
            throw new IOException("No se puede guardar una marca nula.");
        }
        asegurarArchivo();
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                java.nio.file.StandardOpenOption.APPEND)) {
            escritor.write(marca.getNombre());
            escritor.newLine();
        }
    }

    /**
     * Sobrescribe el archivo con el conjunto de marcas indicado.
     *
     * @param marcas marcas a persistir
     * @throws IOException si falla la escritura
     */
    public void sobrescribir(Iterable<MarcaVehiculo> marcas) throws IOException {
        asegurarArchivo();
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8)) {
            if (marcas != null) {
                for (MarcaVehiculo marca : marcas) {
                    if (marca != null) {
                        escritor.write(marca.getNombre());
                        escritor.newLine();
                    }
                }
            }
        }
    }
}

