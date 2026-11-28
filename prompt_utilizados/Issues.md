CreÃ¡ los siguientes 4 Issues en este repositorio para organizar las Fases 1 y 2 de nuestro Trabajo Final Integrador (Sistema de GestiÃ³n de Concesionaria Multimarcas en Java 21), respetando la arquitectura en capas (DiseÃ±o vs. Negocio):

1. **TÃ­tulo:** `[Fase 1] Estructura de paquetes, Enums de dominio e Interfaz de comportamiento`
   - **Asignado a:** `@antonelladluque`
   - **DescripciÃ³n:**
     Definir la arquitectura base del proyecto y los contratos iniciales del dominio.
     **Criterios de aceptaciÃ³n:**
     - [ ] Crear paquetes `modelo`, `excepciones`, `persistencia`, `servicio` y `vista` dentro de `src/`.
     - [ ] Implementar los enumerativos `TipoVehiculo` (`AUTO`, `CAMIONETA`, `MOTOCICLETA`) y `CondicionVehiculo` (`NUEVO`, `USADO`).
     - [ ] Definir la interfaz de comportamiento (`Cotizable` / `Vendible`) con mÃ©todos para cÃ¡lculo de valor comercial.
     - [ ] Agregar documentaciÃ³n JavaDoc inicial.

2. **TÃ­tulo:** `[Fase 1] Clase abstracta Vehiculo, subclases y boceto de Diagrama UML`
   - **Asignado a:** `@joseduarte99`
   - **DescripciÃ³n:**
     Modelar la jerarquÃ­a principal de entidades aplicando encapsulamiento POJO/JavaBean, herencia y polimorfismo.
     **Criterios de aceptaciÃ³n:**
     - [ ] Crear clase abstracta `Vehiculo` con atributos privados (`id`/patente, marca, modelo, aÃ±o, color, condicion, kilometraje, valorComercial), constructores y getters/setters.
     - [ ] Implementar subclases `Auto`, `Camioneta` (con tipo de carrocerÃ­a) y `Motocicleta` (con estilo de motocicleta), sobrescribiendo mÃ©todos polimÃ³rficos e implementando la interfaz del dominio.
     - [ ] Subir un boceto inicial del Diagrama de Clases UML coherente con esta jerarquÃ­a.

3. **TÃ­tulo:** `[Fase 2] Excepciones personalizadas y validaciones de estado del dominio`
   - **Asignado a:** `@antonelladluque`
   - **DescripciÃ³n:**
     Implementar el manejo de errores propios del negocio para evitar estados invÃ¡lidos en las entidades.
     **Criterios de aceptaciÃ³n:**
     - [ ] Crear `VehiculoNoEncontradoException`, `DatoVehiculoInvalidoException` y `VehiculoDuplicadoException` en el paquete `excepciones`.
     - [ ] Validar reglas bÃ¡sicas en constructores/setters (ej. impedir kilometraje > 0 en unidades `NUEVO` o valores comerciales negativos).
     - [ ] Documentar con `@throws` en JavaDoc.

4. **TÃ­tulo:** `[Fase 2] Sobrescritura de equals, hashCode y toString + pruebas de Colecciones`
   - **Asignado a:** `@joseduarte99`
   - **DescripciÃ³n:**
     Garantizar la identidad Ãºnica de los vehÃ­culos dentro de estructuras `List` y `Map`.
     **Criterios de aceptaciÃ³n:**
     - [ ] Sobrescribir `equals()` y `hashCode()` en `Vehiculo` basados en su identificador Ãºnico (patente/cÃ³digo).
     - [ ] Sobrescribir `toString()` en `Vehiculo` y sus subclases para mostrar la ficha tÃ©cnica completa.
     - [ ] Verificar mediante una clase de prueba temporal que `List` y `Map` detecten duplicados correctamente y disparen las excepciones creadas.




# ---------------------------------------------------------------------------------------------------------------------



CreÃ¡ los siguientes 8 Issues en este repositorio para completar la planificaciÃ³n de las Fases 3, 4, 5 y 6 de nuestro Trabajo Final Integrador (Sistema de GestiÃ³n de Concesionaria Multimarcas en Java 21), respetando la arquitectura en capas (DiseÃ±o vs. Negocio) y la rÃºbrica oficial:

1. **TÃ­tulo:** `[Fase 3] Repositorio GenÃ©rico y Capa de Persistencia de Datos`
   - **Asignado a:** `@antonelladluque`
   - **DescripciÃ³n:**
     Implementar el almacenamiento permanente del stock de vehÃ­culos utilizando tipos genÃ©ricos parametrizados.
     **Criterios de aceptaciÃ³n:**
     - [ ] Crear la interfaz y/o clase `RepositorioGenerico<T, ID>` en el paquete `persistencia` con operaciones CRUD bÃ¡sicas (`guardar`, `buscarPorId`, `listarTodos`, `eliminar`).
     - [ ] Implementar la persistencia real en Archivos I/O (usando rutas relativas dentro del proyecto, ej. `data/stock.dat`) o BD SQL con JDBC (incluyendo script `.sql`).
     - [ ] Verificar que los datos persistan correctamente al cerrar y volver a ejecutar la aplicaciÃ³n, sin mezclar lÃ³gica de consola (`System.out` / `Scanner`).

2. **TÃ­tulo:** `[Fase 3] Capa de Servicio y Reglas de Negocio (StockService)`
   - **Asignado a:** `@joseduarte99`
   - **DescripciÃ³n:**
     Centralizar toda la lÃ³gica de negocio y gestiÃ³n de colecciones en la capa `servicio`, totalmente desacoplada de la interfaz de usuario.
     **Criterios de aceptaciÃ³n:**
     - [ ] Implementar `StockService` operando sobre `List` y `Map` junto con el repositorio genÃ©rico.
     - [ ] Programar altas, bajas, modificaciones de valor comercial/kilometraje y consultas filtradas (por marca, condiciÃ³n `NUEVO`/`USADO`, tipo de vehÃ­culo y rango de precios).
     - [ ] Validar reglas de dominio lanzando las excepciones personalizadas (`VehiculoDuplicadoException`, `VehiculoNoEncontradoException`, `DatoVehiculoInvalidoException`).
     - [ ] Garantizar cero uso de `Scanner` o `System.out` dentro del paquete `servicio`.

3. **TÃ­tulo:** `[Fase 4] MenÃº Principal de Consola y Alta/ModificaciÃ³n de VehÃ­culos (Data-Entry)`
   - **Asignado a:** `@antonelladluque`
   - **DescripciÃ³n:**
     Construir el punto de entrada de la aplicaciÃ³n (`Main`) y los flujos interactivos de carga y ediciÃ³n en el paquete `vista`.
     **Criterios de aceptaciÃ³n:**
     - [ ] Implementar el menÃº principal interactivo con navegaciÃ³n continua y mensajes claros al usuario.
     - [ ] Programar los formularios por consola para registrar y editar `Auto`, `Camioneta` y `Motocicleta` (solicitando marca, modelo, aÃ±o, color, condiciÃ³n `0 Km`/`Usado`, kilometraje, tipo de carrocerÃ­a/estilo y valor comercial).
     - [ ] Parsear las entradas numÃ©ricas utilizando clases Wrapper (`Integer.parseInt()`, `Double.parseDouble()`) y capturar tanto `NumberFormatException` como excepciones propias sin que el programa colapse.

4. **TÃ­tulo:** `[Fase 4] SubmenÃºs de Consultas, Filtros, Bajas y Listados Formateados`
   - **Asignado a:** `@joseduarte99`
   - **DescripciÃ³n:**
     Completar la capa de presentaciÃ³n con las opciones de visualizaciÃ³n, bÃºsqueda y eliminaciÃ³n de unidades del stock.
     **Criterios de aceptaciÃ³n:**
     - [ ] Implementar en `vista` las opciones para listar el stock completo y filtrar unidades por marca, condiciÃ³n (`NUEVO`/`USADO`), tipo de vehÃ­culo o rango de valores comerciales.
     - [ ] Programar el flujo de baja de vehÃ­culos por identificador Ãºnico con confirmaciÃ³n y captura limpia de `VehiculoNoEncontradoException`.
     - [ ] Formatear la salida por consola aprovechando el polimorfismo y `toString()` de las entidades, delegando toda operaciÃ³n lÃ³gica a `StockService`.

5. **TÃ­tulo:** `[Fase 5] DocumentaciÃ³n JavaDoc (Modelo, Excepciones, Persistencia) y Diagrama UML Final`
   - **Asignado a:** `@antonelladluque`
   - **DescripciÃ³n:**
     Documentar el nÃºcleo del sistema y alinear la representaciÃ³n grÃ¡fica con el cÃ³digo fuente definitivo.
     **Criterios de aceptaciÃ³n:**
     - [ ] Agregar comentarios `JavaDoc` estructurados (`@param`, `@return`, `@throws`) en todas las clases, interfaces y mÃ©todos clave de `modelo`, `excepciones` y `persistencia`.
     - [ ] Actualizar el Diagrama de Clases UML para que coincida al 100% con los nombres de paquetes, clases, atributos, herencia, interfaces y relaciones implementadas.

6. **TÃ­tulo:** `[Fase 5] DocumentaciÃ³n JavaDoc (Servicio, Vista), ConsolidaciÃ³n de BitÃ¡cora IAG y Armado de Entrega`
   - **Asignado a:** `@joseduarte99`
   - **DescripciÃ³n:**
     Completar la documentaciÃ³n tÃ©cnica restante, cerrar el informe obligatorio de IAG y preparar el paquete de entrega para CV FRRe.
     **Criterios de aceptaciÃ³n:**
     - [ ] Agregar comentarios `JavaDoc` completos en `servicio` y `vista`.
     - [ ] Consolidar `bitacora_de_uso_de_iag_tfi.md` verificando que estÃ©n completos los datos de ambos integrantes, al menos un caso real de error/alucinaciÃ³n documentado por cada uno y la valoraciÃ³n crÃ­tica final.
     - [ ] Verificar compilaciÃ³n limpia, excluir archivos temporales/de configuraciÃ³n innecesarios y armar el archivo comprimido (`.zip` / `.rar`) listo para subir al Campus Virtual.

7. **TÃ­tulo:** `[Fase 6] AuditorÃ­a Integral contra RÃºbrica y RevisiÃ³n Cruzada (@antonelladluque)`
   - **Asignado a:** `@antonelladluque`
   - **DescripciÃ³n:**
     Validar el cumplimiento tÃ©cnico del proyecto completo y preparar la defensa individual del coloquio.
     **Criterios de aceptaciÃ³n:**
     - [ ] Ejecutar `/auditar-rubrica` en OpenCode Desktop y corregir cualquier observaciÃ³n pendiente en los 14 ejes tÃ©cnicos.
     - [ ] Revisar en detalle las clases implementadas por `@joseduarte99` y resolver un simulacro de modificaciÃ³n en vivo (*live coding*) en menos de 5 minutos (ej. agregar atributo o filtro nuevo).

8. **TÃ­tulo:** `[Fase 6] Simulacro de Coloquio Oral y PrÃ¡ctica de Live Coding (@joseduarte99)`
   - **Asignado a:** `@joseduarte99`
   - **DescripciÃ³n:**
     Entrenar la defensa oral del cÃ³digo fuente y la capacidad de adaptaciÃ³n en tiempo real exigidas para aprobar el coloquio.
     **Criterios de aceptaciÃ³n:**
     - [ ] Ejecutar `/simular-coloquio` en OpenCode Desktop sobre todo el directorio `src/` y responder las preguntas de arquitectura y POO.
     - [ ] Revisar en detalle las clases implementadas por `@antonelladluque` y resolver un simulacro de modificaciÃ³n en vivo (*live coding*) en menos de 5 minutos (ej. agregar validaciÃ³n personalizada o ajustar persistencia).