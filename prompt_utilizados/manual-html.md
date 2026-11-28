Crea un nuevo skill reutilizable en el repositorio dentro de `.opencode/skills/generador-manual-web/SKILL.md` (o en la ruta de skills configurada en el proyecto) para generar desde cero el documento web del proyecto en un único archivo HTML autocontenido (`docs/manual-proyecto.html`).

En este paso **solo debes crear el `SKILL.md`** (sin modificar código `.java` ni generar todavía el HTML), definiendo las siguientes especificaciones:

### 1. Sistema de diseño y estética obligatoria (construido desde cero)
Dado que no existe un HTML previo de referencia, el skill debe incluir explícitamente todas las reglas de estilo para replicar la interfaz Dark Navy moderna:
- **Codificación UTF-8 limpia:** Exigir `<meta charset="UTF-8">` y guardar siempre en UTF-8 sin caracteres corruptos (*mojibake* como `Ã³`, `â€”` o `â†’`), garantizando la correcta visualización de tildes, eñes, puntos medios (`·`) y flechas (`→`).
- **Paleta de colores Dark Navy:**
  - Fondo principal azul marino profundo (`#050a14` / `#08101e`), superficies de tarjetas elevadas (`#0b1324` / `#0f172a`) con bordes sutiles (`rgba(56, 189, 248, 0.16)`), y un sutil resplandor radial azulado en la tarjeta principal (*Hero*).
  - Acentos en cian/celeste eléctrico (`#38bdf8` / `#0ea5e9`) para etiquetas superiores (*eyebrows* en mayúsculas con `letter-spacing` amplio), bordes de botones activos y *pills* de tecnologías.
  - Tipografía sans-serif limpia (`Inter`, `Segoe UI`, `system-ui`), títulos en blanco nítido (`#f8fafc`) y párrafos en gris pizarra (`#94a3b8` / `#cbd5e1`).
- **Componentes visuales e interactivos (CSS y JS inline autocontenidos):**
  - **Encabezado superior:** Eyebrow institucional (`TFI · PROGRAMACIÓN II · UTN FRRE`), título `<h1>`, subtítulo breve y botonera de navegación rápida alineada a la derecha (con estado activo resaltado en cian).
  - **Barra `STACK DEL TFI`:** Etiqueta monoespaciada seguida de *pills* redondeadas con borde cian (`Java 21`, `POO`, `Arquitectura en Capas`, `Persistencia .txt`, `Excepciones`).
  - **Franja informativa autocontenida:** Banner horizontal con borde sutil indicando que es un HTML único sin dependencias externas, con acordeones, fragmentos copiables y navegación interactiva.
  - **Tarjeta Hero:** Contenedor redondeado con gradiente sutil, eyebrow cian, titular de impacto, descripción general del sistema y dos botones CTA (primario con acento cian y secundario neutro).
  - **Secciones numeradas (`01 · ...`, `02 · ...`):** Encabezados jerárquicos con acordeones desplegables para explicaciones o defensa oral, bloques de código/consola con botón de copiado rápido y tarjetas comparativas de arquitectura.

### 2. Estructura de contenido que el skill debe generar desde cero
Al ejecutarse sobre el proyecto, el skill debe inspeccionar `src/` y estructurar el HTML en tres grandes bloques coherentes con el código real:
1. **Ejes Temáticos del TFI:** Una sección dedicada por cada **EJE TEMÁTICO DEL TFI**, vinculando cada eje de forma exacta con las clases, paquetes y decisiones técnicas implementadas en el repositorio.
2. **Recorrido por Conceptos y Arquitectura Clave:** Explicación clara y visual de los temas más relevantes del proyecto para su defensa oral (separación estricta entre `Diseño` y `Negocio`, herencia y polimorfismo en vehículos, colecciones utilizadas, excepciones propias, persistencia en archivos `.txt` y catálogos dinámicos).
3. **Manual de Funcionamiento del Sistema:** Guía práctica de ejecución en Java 21, carga inicial automática de archivos `.txt`, mapa de menús de consola, convenciones de entrada (`N`/`U`, mayúsculas/minúsculas), gestión de vehículos, administración y bloqueo de borrado en catálogos (`Marca`, `EstiloMotocicleta`, `Carroceria`) y manejo de errores.

### 3. Reglas estrictas del skill
- Generar siempre un archivo **100 % autocontenido** (sin CDNs, fuentes externas obligatorias ni dependencias remotas).
- Prohibir inventar clases, métodos, comandos o archivos `.txt` que no existan en el código fuente actual.

Confirma la ruta donde creaste el `SKILL.md` y un resumen breve de su estructura.


# ---------------------------------------------------------------------------------------------------------------------

Utiliza el skill `generador-manual-web` (`generador-manual-web/SKILL.md`) junto con las reglas de `AGENTS.md` para **generar desde cero el archivo HTML del proyecto** dentro de `docs/` (siguiendo el nombre de archivo y las especificaciones definidas en el skill).

No modifiques código fuente `.java`, ni el diagrama UML, ni la bitácora de IAG, ni la carpeta de prompts: enfócate **exclusivamente** en crear este documento HTML desde cero.

### Pasos a seguir

1. **Lectura del skill e inspección del proyecto real:**
   - Lee completamente `generador-manual-web/SKILL.md` para aplicar al pie de la letra su sistema de diseño Dark Navy, estructura de componentes, interactividad y reglas de generación.
   - Inspecciona todo el código fuente actual en `src/` (paquetes, clases, herencia, excepciones propias, servicios, persistencia en `.txt` y capa de consola) y los documentos de referencia en `docs/` para identificar los **Ejes Temáticos del TFI** y asegurar fidelidad absoluta con lo implementado.

2. **Estándares visuales y técnicos obligatorios:**
   - **Codificación UTF-8 limpia:** Usa `<meta charset="UTF-8">` y guarda el archivo en UTF-8 puro, sin caracteres corruptos (*mojibake*), renderizando correctamente tildes, eñes, puntos medios (`·`) y flechas (`→`).
   - **100 % autocontenido:** Todo el CSS y JavaScript debe ir inline dentro del mismo HTML, sin dependencias ni enlaces externos, replicando fielmente la estética oscura, tarjetas, *eyebrows*, *pills*, acordeones desplegables, botones de copiado y barra de navegación rápida definidos en `generador-manual-web/SKILL.md`.
   - **Cero relleno:** Incluye únicamente información relevante, verificable y coherente con el código actual del proyecto.

3. **Estructura obligatoria del contenido:**
   - **Bloque 1 · Ejes Temáticos del TFI:** Crea **una sección dedicada por cada "EJE TEMÁTICO DEL TFI"**, vinculando cada eje de manera precisa y concreta con las clases, paquetes y decisiones técnicas reales del repositorio.
   - **Bloque 2 · Recorrido por los Temas y Conceptos Clave del Proyecto:** Desarrolla una guía clara, visual y didáctica sobre los conceptos técnicos más importantes implementados en el sistema (arquitectura en capas `Diseño` y `Negocio`, pilares de POO, colecciones elegidas, manejo de excepciones propias, persistencia en archivos `.txt`, catálogos dinámicos y validaciones) pensada para explicar y defender el proyecto.
   - **Bloque 3 · Manual de Funcionamiento del Sistema:** Documenta de forma práctica cómo funciona el programa de principio a fin: puesta en marcha en Java 21 y creación/carga automática de archivos `.txt`, mapa de menús y convenciones de consola (`N`/`U`, formato en mayúsculas/minúsculas), gestión de vehículos, administración y bloqueo de borrado en catálogos (`Marca`, `EstiloMotocicleta`, `Carroceria`) cuando están en uso, y manejo de validaciones y excepciones ante entradas erróneas.

Al finalizar, confirma la ruta del archivo HTML generado y resume brevemente las secciones incluidas.