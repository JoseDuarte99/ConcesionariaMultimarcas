CreÃ¡ (o actualizÃ¡ si ya existe) el archivo `.opencode/skills/uml-clases-tfi/SKILL.md` y luego ejecutalo inmediatamente sobre el cÃ³digo actual en `src/` para actualizar `diagrama_clases.puml` en la raÃ­z del proyecto.

### Parte 1: DefiniciÃ³n de `.opencode/skills/uml-clases-tfi/SKILL.md`
El archivo debe iniciar con esta cabecera YAML exacta:
---
name: uml-clases-tfi
description: Analiza todas las clases, interfaces, enums y excepciones en src/ y actualiza diagrama_clases.puml con notaciÃ³n UML 2.5 y estilo clÃ¡sico Java.
---

IncluÃ­ en el cuerpo de la skill estas reglas obligatorias:

1. **SincronizaciÃ³n 1:1 con `src/`:**
   - LeÃ© todos los archivos `.java` dentro de `src/` (`modelo`, `excepciones`, `persistencia`, `servicio`, `vista`) antes de editar el diagrama.
   - ReflejÃ¡ Ãºnicamente las clases, interfaces, enums, excepciones, atributos, constructores y mÃ©todos que existan realmente en el cÃ³digo fuente.

2. **Estilo Visual ClÃ¡sico Java (PlantUML / ObjectAid):**
   - IniciÃ¡ `diagrama_clases.puml` con esta configuraciÃ³n exacta para mantener la estÃ©tica clÃ¡sica de cajas amarillo claro, bordes bordÃ³, Ã­conos circulares de tipo (`C`, `I`, `A`, `E`) y lÃ­neas ortogonales:
     ```plantuml
     @startuml
     top to bottom direction
     skinparam linetype ortho
     skinparam packageStyle rectangle
     skinparam class {
       BackgroundColor #FEFECE
       BorderColor #A80036
       ArrowColor #A80036
       HeaderBackgroundColor #FEFECE
       FontName SansSerif
       FontSize 12
     }
     skinparam stereotypeCBackgroundColor #ADD1B2
     skinparam stereotypeABackgroundColor #A9DCDF
     skinparam stereotypeIBackgroundColor #B4A7E5
     skinparam stereotypeEBbackgroundColor #EB937F
     ```
   - AgrupÃ¡ las entidades dentro de sus paquetes reales (`package modelo`, `package excepciones`, `package persistencia`, `package servicio`, `package vista`) para que se visualice claramente la separaciÃ³n entre **DiseÃ±o** y **Negocio**.

3. **NotaciÃ³n UML Rigurosa por Elemento:**
   - **Clases abstractas:** Declarar con `abstract class NombreClase` y sus mÃ©todos abstractos con `{abstract}` (se muestran en *cursiva*).
   - **Interfaces y Enums:** Declarar con `interface NombreInterfaz` y `enum NombreEnum` (listando sus constantes en mayÃºsculas).
   - **GenÃ©ricos:** Incluir parÃ¡metros de tipo exactos (ej. `interface RepositorioGenerico<T, ID>`).
   - **Atributos, Constructores y MÃ©todos:**
     - Visibilidad explÃ­cita: `-` (`private`), `+` (`public`), `#` (`protected`).
     - Atributos: `- nombreAtributo : TipoDato`
     - Constructores y mÃ©todos: `+ NombreClase(param : Tipo)` y `+ nombreMetodo(param : Tipo) : TipoRetorno`
     - MÃ©todos estÃ¡ticos marcados con `{static}` (se renderizan subrayados, como `+ {static} main(args : String[]) : void`).

4. **Relaciones y Flechas UML Exactas:**
   - **Herencia (`extends`):** `--|>` (ej. `Vehiculo <|-- Auto`, `Vehiculo <|-- Camioneta`, `Vehiculo <|-- Motocicleta`, `Exception <|-- VehiculoNoEncontradoException`).
   - **ImplementaciÃ³n (`implements`):** `..|>` (ej. `Cotizable <|.. Vehiculo`).
   - **ComposiciÃ³n / AgregaciÃ³n:** `*--` o `o--` con multiplicidad (`"1"` a `"0..*"`) para atributos de colecciÃ³n (`List`, `Map`) o referencias entre capas.
   - **Dependencia (`import` / `throws` / parÃ¡metros):** `..>` (ej. `ConsolaVista ..> StockService`).

5. **ExportaciÃ³n de imagen (si estÃ¡ disponible):**
   - Tras guardar `diagrama_clases.puml`, verificÃ¡ si `plantuml` estÃ¡ instalado en Ubuntu; si existe, ejecutÃ¡ `plantuml -tpng diagrama_clases.puml` para dejar actualizada tambiÃ©n la imagen `.png`.

### Parte 2: EjecuciÃ³n Inmediata
Una vez creada `.opencode/skills/uml-clases-tfi/SKILL.md`, aplicÃ¡ sus instrucciones ahora mismo sobre todo el contenido actual de `src/` y actualizÃ¡ `diagrama_clases.puml`.




# ----------------------------------------------------------

UsÃ¡ la skill `uml-clases-tfi` para relevar src/ y actualizar diagrama_clases.puml.