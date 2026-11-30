# Concesionaria Multimarcas

Sistema de gestión en consola para una concesionaria multimarcas de vehículos, desarrollado en **Java 21** con arquitectura en capas y persistencia en archivos de texto. Trabajo Final Integrador (TFI) de *Programación II* — UTN FRRe.

![Java](https://img.shields.io/badge/Java-21-007396?logo=openjdk&logoColor=white)
![Arquitectura](https://img.shields.io/badge/Arquitectura-en%20capas-38bdf8)
![Persistencia](https://img.shields.io/badge/Persistencia-TXT-0ea5e9)
![TFI](https://img.shields.io/badge/TFI-Programaci%C3%B3n%20II%20%C2%B7%20UTN%20FRRe-1e3a8a)

## Descripción del proyecto

**Concesionaria Multimarcas** es una aplicación de consola que administra el stock de vehículos nuevos (0 km) y usados (con kilometraje), distinguiendo entre automóviles, camionetas y motocicletas. Permite dar de alta, modificar, consultar, filtrar y dar de baja unidades, además de gestionar catálogos dinámicos de marcas, carrocerías y estilos de motocicleta.

El proyecto se desarrolla como Trabajo Final Integrador de la cátedra *Programación II* (Tecnicatura Universitaria en Programación, UTN FRRe) y aplica los conceptos de POO, colecciones, excepciones propias, genéricos y persistencia en archivos. No utiliza dependencias externas ni frameworks: solo APIs del JDK 21.

## Características principales

- **Gestión integral del stock** de vehículos (alta, modificación, consulta, baja).
- **Catálogos dinámicos** de `Marca`, `Carroceria` y `EstiloMotocicleta`, con bloqueo de borrado cuando el valor está en uso en el stock.
- **Persistencia automática** en archivos `.txt` (UTF-8) bajo `data/`, con creación automática si no existen.
- **Validaciones de entrada** con reintentos sin perder el formulario (`N`/`U`, rangos, parseo con Wrappers).
- **Manejo de excepciones propias** del dominio (checked), traducidas a mensajes claros en consola.
- **Interfaz de consola estructurada** con menús, catálogos en hasta 5 columnas, tablas y prefijos `[OK]`/`[ERROR]`/`[AVISO]`/`[INFO]`.
- **Arquitectura en capas** estricta: `Diseño` (presentación) vs. `Negocio` (modelo, servicio, persistencia).

## Arquitectura y diseño

El código se organiza en dos grandes capas:

- **`diseno`** (presentación): menú, captura de datos, parseo inicial y mensajes. Es el único lugar con `Scanner`, `System.out` y `System.err`.
- **`negocio`** (lógica): 
  - `negocio.modelo`: entidades (`Vehiculo` abstracta, `Auto`, `Camioneta`, `Motocicleta`), enums (`CondicionVehiculo`, `TipoVehiculo`), interfaz `Cotizable`, catálogos y excepciones.
  - `negocio.servicio`: casos de uso y reglas de negocio (`StockService`, `MarcaService`, `CarroceriaService`, `EstiloMotocicletaService`).
  - `negocio.persistencia`: repositorios genéricos y codecs de archivos `.txt`.
  - `negocio.util`: utilidades de formato de texto.

Pilares de POO aplicados: encapsulamiento, herencia simple, clase abstracta, polimorfismo, interfaz de comportamiento, `enum`, excepciones propias, genéricos y sobrescritura de `equals`/`hashCode`/`toString`.

## Estructura de carpetas

```
ConcesionariaMultimarcas/
├── .opencode/                  # Configuración de OpenCode (skills, instrucciones, comandos)
│   ├── instructions/
│   ├── skills/
│   └── commands/
├── data/                       # Archivos de persistencia (.txt)
│   ├── carroceria.txt          # Catálogo de carrocerías
│   ├── estiloMotocicleta.txt   # Catálogo de estilos de motocicleta
│   ├── marcas.txt              # Catálogo de marcas
│   └── stock.txt               # Stock de vehículos
├── docs/                       # Documentación y artefactos
│   ├── bitacora_de_uso_de_iag_tfi.md
│   ├── diagrama_clases.puml    # Diagrama UML (PlantUML)
│   ├── diagrama_clases.png     # Diagrama UML renderizado
│   ├── javadoc/                # Documentación API generada (excluida en Git, incluida en el .zip)
│   └── manual-proyecto.html    # Manual web autocontenido (Dark Navy)
├── material_catedra/           # Material de la cátedra (consignas, PDFs, PPTs)
├── prompt_utilizados/          # Prompts y notas de trabajo
├── src/                        # Código fuente Java
│   ├── diseno/                 # Capa de presentación (consola)
│   │   ├── EntradaConsola.java
│   │   ├── EstiloConsola.java
│   │   ├── FormulariosVehiculo.java
│   │   ├── Main.java           # Punto de entrada (diseno.Main)
│   │   └── package-info.java
│   └── negocio/                # Capa de negocio
│       ├── excepciones/        # Excepciones propias del dominio
│       ├── modelo/             # Entidades, enums, interfaces
│       │   ├── enums/
│       │   └── interfaces/
│       ├── persistencia/       # Repositorios y codecs de archivos
│       ├── servicio/           # Casos de uso y reglas de negocio
│       └── util/               # Utilidades de formato
├── ConcesionariaMultimarcas.bat # Lanzador (Windows)
├── ConcesionariaMultimarcas.jar # Ejecutable empaquetado
├── AGENTS.md                   # Guía del proyecto y del agente
├── README.md                   # Este archivo
└── opencode.json               # Configuración de OpenCode
```

## Requisitos previos, compilación y ejecución

**Requisitos:** JDK 21 y una terminal.

**Compilar y ejecutar desde la raíz del proyecto:**

```bash
javac -d out -sourcepath src src/diseno/Main.java
java -cp out diseno.Main
```

**Empaquetar un nuevo JAR (opcional, tras cambiar código):**

```powershell
if (Test-Path out) { Remove-Item -Recurse -Force out }
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out -sourcepath src src/diseno/Main.java
"Main-Class: diseno.Main" | Out-File -Encoding ASCII manifest.txt
jar cfm ConcesionariaMultimarcas.jar manifest.txt -C out .
Remove-Item manifest.txt
Remove-Item -Recurse -Force out
```

**Ejecutar el JAR empaquetado (Windows):**

```bat
ConcesionariaMultimarcas.bat
```

o directamente:

```bash
java -jar ConcesionariaMultimarcas.jar
```

En el primer inicio se crean automáticamente los archivos de persistencia en `data/` si no existen (`marcas.txt` con valores por defecto; `carroceria.txt`, `estiloMotocicleta.txt` y `stock.txt` vacíos). Para una experiencia completa, conviene conservar la carpeta `data/` con sus `.txt`.

> Nota: el `.jar` del repositorio puede estar desactualizado respecto al código fuente. Recompilá antes de distribuir.

## Documentación complementaria

| Artefacto | Ruta |
|---|---|
| Manual web (HTML autocontenido) | `docs/manual-proyecto.html` |
| Diagrama de clases UML (PlantUML) | `docs/diagrama_clases.puml` |
| Diagrama de clases UML (imagen) | `docs/diagrama_clases.png` |
| Bitácora de uso de IAG | `docs/bitacora_de_uso_de_iag_tfi.md` |
| Prompts de referencia | `prompt_utilizados/` |
| Documentación Javadoc (API) | `docs/javadoc/index.html` |

## Documentación Javadoc y modalidades de entrega

La documentación de la API se genera con Javadoc en UTF-8 a partir del código fuente. Se contemplan dos modalidades de entrega:

- **En el paquete `.zip` de entrega:** la documentación Javadoc ya viene pregenerada y lista para visualizar localmente, abriendo `docs/javadoc/index.html` en cualquier navegador.
- **En el repositorio de GitHub:** la carpeta `docs/javadoc/` está excluida mediante `.gitignore` para mantener limpio el control de versiones. Tras clonar el proyecto, generála localmente con:

```bash
javadoc -d docs/javadoc -sourcepath src -doctitle "Concesionaria Multimarcas — Documentación API" -windowtitle "Concesionaria Multimarcas (TFI)" -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -subpackages diseno:negocio
```

El comando crea `docs/javadoc/index.html`, que puede abrirse en cualquier navegador.

## Autores

- [@antonelladluque](https://github.com/antonelladluque)
- [@joseduarte99](https://github.com/joseduarte99)
