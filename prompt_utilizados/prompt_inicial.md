RelevÃ¡ de forma exhaustiva todo el contenido local de la carpeta `material_catedra/` (apuntes de clase y ejemplos de cÃ³digo), la subcarpeta `material_catedra/consignas_tfi/` (la guÃ­a obligatoria de uso de IAG y el enunciado del Trabajo Final Integrador) y el curso completo publicado en `https://facundouferer.ar/cursos/java/`.

Para el sitio web, utilizÃ¡ tu herramienta `webfetch` primero sobre `https://facundouferer.ar/cursos/java/` para extraer el Ã­ndice completo de unidades/lecciones y luego ingresÃ¡ a cada enlace del temario de Java para relevar su contenido.

A partir de ese anÃ¡lisis, identificÃ¡ con precisiÃ³n:
- La versiÃ³n de Java/JDK utilizada en la cÃ¡tedra, tomando **Java / JDK 21** como entorno objetivo de compilaciÃ³n, pero restringiendo la sintaxis y APIs estrictamente a los temas enseÃ±ados en clase.
- Las estructuras de datos, colecciones, manejo de excepciones y conceptos de POO vistos en el curso.
- El mecanismo de persistencia enseÃ±ado (Archivos I/O binarios/texto o JDBC con SQL) y las librerÃ­as permitidas, prohibiendo explÃ­citamente librerÃ­as externas (como Lombok, Jackson o Gson) que no formen parte del material de la cÃ¡tedra.

Con base en ese relevamiento, los 14 ejes tÃ©cnicos y la rÃºbrica oficial del TFI, creÃ¡ los siguientes archivos en el proyecto:

1. `AGENTS.md` (en la raÃ­z del proyecto):
   - **Rol pedagÃ³gico:** ActuÃ¡ como un Â«copiloto socrÃ¡ticoÂ» de estudio. Nunca generes clases completas de una sola vez sin explicar primero el diseÃ±o y quÃ© concepto de la cÃ¡tedra se aplica en cada bloque.
   - **Desarrollo incremental:** RespetÃ¡ el avance por etapas (1. Modelo de dominio y excepciones; 2. GenÃ©ricos, persistencia y capa de servicio; 3. Interfaz de consola). No generes cÃ³digo de capas posteriores si no fueron solicitadas.
   - **Inventario tÃ©cnico permitido vs. prohibido:** ListÃ¡ las herramientas, clases de Java 21 y patrones habilitados segÃºn el material relevado, prohibiendo recursos fuera de programa.
   - **Arquitectura en capas obligatoria:** SeparaciÃ³n estricta entre `DiseÃ±o` (paquete de vista/consola) y `Negocio` (paquetes de modelo, servicio y persistencia). ProhibiciÃ³n absoluta de usar `Scanner` o `System.out` fuera de la capa de vista/consola.
   - **Reglas del dominio (Concesionaria Multimarcas):** Clase abstracta `Vehiculo` con subclases `Auto`, `Camioneta` y `Motocicleta`; atributos obligatorios (Marca, Modelo, AÃ±o, Color, Tipo de CarrocerÃ­a / Estilo de Motocicleta y valores comerciales); distinciÃ³n entre unidades Nuevas (0 Km) y Usadas (con kilometraje recorrido); uso obligatorio de `Enums`, `Interfaces`, `Excepciones Propias`, `Generics`, `Wrappers`, `Colecciones` (`List`/`Map`), persistencia y `JavaDoc`.

2. `opencode.json` (en la raÃ­z del proyecto):
   - ConfigurÃ¡ el esquema `"$schema": "https://opencode.ai/config.json"` y registrÃ¡ `"instructions": [".opencode/instructions/reglas-java.md"]` para que OpenCode cargue las reglas tÃ©cnicas automÃ¡ticamente. (Si el archivo ya existe, agregÃ¡ la clave `instructions` sin sobrescribir la configuraciÃ³n existente).

3. `.opencode/instructions/reglas-java.md`:
   - Convenciones de nombrado en espaÃ±ol (clases en PascalCase, mÃ©todos/variables en camelCase, constantes y Enums en UPPER_SNAKE_CASE).
   - Encapsulamiento POJO / JavaBean (atributos privados, constructores, getters/setters).
   - Sobrescritura obligatoria y coherente de `equals()`, `hashCode()` y `toString()` en las entidades del dominio.
   - Uso de clases Wrapper (`Integer`, `Double`, etc.) para conversiones/parseo y validaciÃ³n de reglas de negocio lanzando excepciones personalizadas.
   - DocumentaciÃ³n interna mediante comentarios `JavaDoc` (`@param`, `@return`, `@throws`) en clases, interfaces y mÃ©todos clave.

4. `.opencode/commands/simular-coloquio.md`:
   - IncluÃ­ cabecera YAML vÃ¡lida con `description: Simula preguntas de defensa oral y un ejercicio de live coding sobre el cÃ³digo del TFI`.
   - InstrucciÃ³n: AnalizÃ¡ las clases actuales dentro de `src/` y formulame 3 preguntas tÃ©cnicas de defensa oral sobre decisiones de diseÃ±o, POO y arquitectura en capas, seguidas de 1 consigna prÃ¡ctica de modificaciÃ³n en vivo (*live coding*) resoluble en menos de 5 minutos, sin darme la soluciÃ³n hasta que yo responda.

5. `.opencode/commands/auditar-rubrica.md`:
   - IncluÃ­ cabecera YAML vÃ¡lida con `description: Audita el proyecto contra los 14 ejes tÃ©cnicos y la rÃºbrica oficial del TFI`.
   - InstrucciÃ³n: RevisÃ¡ todo el cÃ³digo fuente en `src/` y evaluÃ¡ el cumplimiento contra los 14 ejes tÃ©cnicos y las ponderaciones oficiales (Persistencia 15%, Arquitectura DiseÃ±o vs. Negocio 10%, Herencia/Abstractas/Polimorfismo 10%, Interfaces/Enums 10%, Excepciones Propias 10%, Colecciones/Object 10%, GenÃ©ricos 10%, Consola/Data-Entry 10%, Diagrama UML 5%, POJO/Wrappers 5%, DocumentaciÃ³n/JavaDoc 5%), listando quÃ© estÃ¡ completo, quÃ© falta y si existe algÃºn acoplamiento indebido entre capas.
