CreÃ¡ (o sobrescribÃ­ por completo si ya existe) el archivo `bitacora_de_uso_de_iag_tfi.md` en la raÃ­z del proyecto, redactado en espaÃ±ol formal acadÃ©mico y cumpliendo con todos los apartados exigidos en `material_catedra/consignas_tfi/Guia_Uso_IAG_y_Defensa_Coloquio_TFI.pdf`.

El documento debe reflejar fielmente que el proyecto se desarrolla con **OpenCode Desktop** conectado al modelo gratuito **DeepSeek V4.1 Flash**, bajo una metodologÃ­a incremental de 6 fases (Â«Plan TFIÂ») y trabajo colaborativo en GitHub.

EstructurÃ¡ el archivo exactamente con las siguientes secciones:

### Encabezado / CarÃ¡tula
IncluÃ­ una ficha con los siguientes campos:
- **InstituciÃ³n:** Universidad TecnolÃ³gica Nacional â€“ Facultad Regional Resistencia (UTN FRRe)
- **Carrera y CÃ¡tedra:** Tecnicatura Universitaria en ProgramaciÃ³n â€“ ProgramaciÃ³n II (AÃ±o 2026)
- **ComisiÃ³n:** [ ] ComisiÃ³n 2 / [ ] ComisiÃ³n 3 *(dejar marcado o listo para completar)*
- **Integrantes y Legajos:** *(Tabla o lista con 3 filas para completar Nombre, Apellido y Legajo NÂ° de cada integrante del grupo)*
- **Proyecto:** Trabajo Final Integrador â€“ Sistema de GestiÃ³n de Concesionaria Multimarcas en Java
- **IAG Seleccionada:** OpenCode Desktop (conectado al LLM gratuito: DeepSeek V4.1 Flash)

### 1. IntroducciÃ³n y MetodologÃ­a de Trabajo
RedactÃ¡ dos pÃ¡rrafos claros explicando:
- Que la bitÃ¡cora documenta el uso crÃ­tico, Ã©tico y planificado de Inteligencia Artificial Generativa (IAG) durante el desarrollo del TFI, incorporando **OpenCode Desktop** â€”un entorno de agente multiplataforma con gestiÃ³n de sesiones, pestaÃ±as y visualizaciÃ³n de cambios (*diffs*)â€” bajo el rol de Â«copiloto socrÃ¡ticoÂ» y auditor de cÃ³digo, sin sustituir el criterio de diseÃ±o ni el dominio tÃ©cnico exigido en el coloquio individual.
- Que el desarrollo se organizÃ³ en etapas incrementales (Â«Plan TFIÂ» de 6 fases) sobre un repositorio compartido en GitHub, utilizando archivos de gobernanza de contexto (`AGENTS.md`, `opencode.json` y `.opencode/`) para que el asistente respete estrictamente los contenidos enseÃ±ados en la cÃ¡tedra y la separaciÃ³n entre capas de DiseÃ±o y Negocio.

### 2. JustificaciÃ³n TÃ©cnica de la ElecciÃ³n
DesarrollÃ¡ una fundamentaciÃ³n tÃ©cnica estructurada en cuatro puntos detallados sobre por quÃ© se eligiÃ³ **OpenCode Desktop + DeepSeek V4.1 Flash**:
- **Entorno de escritorio orientado a la auditorÃ­a de cÃ³digo (OpenCode Desktop):** Permite aislar el desarrollo en sesiones y pestaÃ±as independientes por fase, inspeccionar cada modificaciÃ³n mediante vistas de *diffs* lÃ­nea por lÃ­nea antes de aceptarla y monitorear el consumo de contexto en tiempo real.
- **Gobernanza estricta del contexto y alineaciÃ³n con el temario:** Mediante `AGENTS.md`, `.opencode/instructions/reglas-java.md` y comandos personalizados (`/simular-coloquio`, `/auditar-rubrica`), se restringe al modelo a la sintaxis de Java 21 y a los conceptos vistos en clase, evitando librerÃ­as externas o acoplamientos indebidos entre vista y lÃ³gica de negocio.
- **Control explÃ­cito entre planificaciÃ³n y ejecuciÃ³n (`plan` vs. `build`):** Sus modos de trabajo permiten validar primero el diseÃ±o de clases y las decisiones arquitectÃ³nicas antes de autorizar la escritura de archivos fuente, asegurando la comprensiÃ³n previa de cada bloque.
- **Uso de LLM gratuito avalado por la cÃ¡tedra (`DeepSeek V4.1 Flash`):** Cumple con el requisito obligatorio de utilizar un modelo de acceso gratuito, destacando por su precisiÃ³n en el seguimiento de instrucciones estructuradas, lectura de documentaciÃ³n tÃ©cnica y generaciÃ³n de cÃ³digo Java limpio.

### 3. DocumentaciÃ³n de Errores u Inexactitudes (Casos Reales)
IncluÃ­ una breve nota introductoria indicando que cada integrante debe registrar al menos un fallo o inconsistencia real detectada durante el desarrollo, seguida de **3 plantillas numeradas (Caso 1, Caso 2 y Caso 3)** con los siguientes campos listos para completar:
- **Integrante que detectÃ³ el fallo:** *(Completar)*
- **Fecha y Fase del Plan TFI:** *(Completar)*
- **CategorÃ­a del error:** *(Seleccionar: AlucinaciÃ³n de cÃ³digo / Incompatibilidad arquitectÃ³nica DiseÃ±o vs. Negocio / Error sintÃ¡ctico o lÃ³gico en `equals()`, `hashCode()` o conversiones / Sesgo conceptual en POO o GenÃ©ricos)*
- **Prompt utilizado:** *(Pegar instrucciÃ³n enviada a OpenCode)*
- **Salida errÃ³nea o comportamiento detectado:** *(Describir o pegar el fragmento generado por la IAG)*
- **AuditorÃ­a y soluciÃ³n aplicada:** *(Explicar cÃ³mo se identificÃ³ el error y cÃ³mo se corrigiÃ³)*

### 4. ValoraciÃ³n CrÃ­tica de la Experiencia de CodificaciÃ³n Asistida
CreÃ¡ una plantilla estructurada para completar al finalizar el proyecto, dividida en tres subapartados con preguntas guÃ­a breves:
- **Impacto en el proceso de aprendizaje y preparaciÃ³n para el coloquio:** *(ReflexiÃ³n sobre cÃ³mo el enfoque socrÃ¡tico y la revisiÃ³n mediante diffs contribuyeron a comprender todo el cÃ³digo fuente).*
- **Ventajas identificadas (Pros):** *(Completar con puntos concretos de productividad, detecciÃ³n de errores y orden arquitectÃ³nico).*
- **Limitaciones y riesgos detectados (Contras):** *(Completar con dificultades de contexto, tendencia a sobre-ingenierÃ­a o errores que requirieron intervenciÃ³n manual).*