---
name: maquetacion-consola
description: Estandariza la salida por consola del sistema de stock en Java 21 sin crear clases nuevas de UI. ASCII, ancho fijo, menus, formularios N/U, catalogos en hasta 5 columnas, tablas y mensajes [OK]/[ERROR]/[AVISO]/[INFO].
---

# Skill: maquetacion-consola

## 0. Regla principal

Este skill se aplica a **toda** salida por consola del sistema: bienvenida,
menús, submenús, formularios, listados, tablas, confirmaciones, errores y pausas.

- **No crear `ConsolaUI`** ni `VistaConsola`, `UIHelper` o una clase nueva
  equivalente. La maquetación se resuelve con las clases que ya existen en
  `diseno` y con métodos privados de cada pantalla.
- `negocio.*` no imprime. `Scanner`, `System.out` y `System.err` viven solo en
  `diseno`.
- Una sola forma de hacer cada cosa. Si una pantalla necesita un formato nuevo,
  se agrega a `EstiloConsola` o como método privado de esa pantalla; no se
  inventa otro estilo.
- Se aplica a código nuevo o modificado. No hace falta reescribir todo el
  proyecto de una vez: cuando tocás una pantalla, la dejás completa y consistente.
- El objetivo no es "decorar": es que el usuario siempre sepa dónde está, qué
  puede escribir y qué pasó con su operación.

## 1. Restricciones técnicas

### 1.1 Solo JDK 21

- Sin JLine, Lanterna, ANSI, dependencias externas ni configuración de terminal.
- Sin animaciones, `Thread.sleep` ni secuencias de escape.
- Si una terminal no soporta algo, el formato igual debe verse bien.

### 1.2 ASCII

- Para dibujar: `=`, `-`, `+`, `|`, `[`, `]`, `>`, espacio.
- Prohibido: ANSI, caracteres de caja (U+2500 a U+257F), bloques (U+2580 a
  U+259F), emojis, tabulaciones para alinear y espacios duros (NBSP).
- El texto que se imprime se escribe en ASCII. El JavaDoc y los comentarios
  pueden llevar acentos; las cadenas de consola, no.
- Reemplazos: `á é í ó ú ü` -> `a e i o u u`; `ñ` -> `n`; `¿ ¡` se omiten;
  `“ ” ‘ ’` -> `" '`; `– —` -> `-`; `…` -> `...`; `°` se omite.
- **Datos del usuario:** una marca, modelo o color puede traer `ë`, `ç`, `ø` o
  un emoji. Antes de medir y rellenar, pasalos por un único normalizador ASCII
  (`EstiloConsola.aAscii(...)` o equivalente). El dato original se guarda tal
  cual en el modelo; la transformación es solo para mostrar. Si después de
  normalizar queda un carácter sin equivalente, reemplazalo por `?` o quitalo.
- Usá `System.lineSeparator()`, no `\n` hardcodeado.

### 1.3 Ancho y formato

- `ANCHO = 70`, definido una sola vez en `EstiloConsola`.
- `EstiloConsola` provee `linea(char)`, `titulo(String)`, `separador()` y
  `cierre()`. No escribas 70 caracteres a mano dentro de un `String`.
- `StringBuilder` para armar la pantalla y `String.format` para las columnas.
- Texto a la izquierda: `%-Ns`. Números, años y precios a la derecha: `%Nd`,
  `%N.2f`.
- Centrado: `(ANCHO - texto.length()) / 2`, válido porque el texto es ASCII.
- Si un texto supera el ancho de su columna, truncalo con `...` antes de
  rellenar; nunca dejes que la terminal corte la línea.
- No dejes espacios al final, salvo el espacio final intencional de un prompt.
- Las tablas empiezan en la columna 0. Los menús y catálogos pueden llevar una
  sangría de un espacio; la fórmula de columnas la descuenta.

### 1.4 Números y dinero

- Enteros: `Integer.parseInt`. Decimales: `Double.parseDouble`.
- Un error de parseo se informa con `[ERROR]` y se vuelve a pedir el mismo dato.
- Años y kilómetros: enteros. Valor comercial: decimal.
- Para columnas, años e índices usá `String.format(Locale.ROOT, ...)`.
- Para dinero usá un único formateador del proyecto:
  `FormatoTexto.formatearValor` si ya existe, o
  `EstiloConsola.formatearMoneda` si lo agregás en `diseno`. El formato de
  pantalla es `21.500.000,00`; no mezcles `21,500,000.00`.
- El valor comercial se **ingresa** sin separador de miles y con punto decimal
  (`21500000.00`); se **muestra** con el formato único (`21.500.000,00`).
- Nunca concatenes texto del usuario dentro de la cadena de formato: pasalo
  siempre como argumento. Un `%` en un modelo puede romper `String.format`.

## 2. Flujo de interacción

Todo el sistema sigue el mismo ciclo:

1. Mostrar una pantalla con título y bordes.
2. Pedir **una** acción o **un** dato.
3. Validar. Si falla, `[ERROR]` y volver a pedir solo eso.
4. Ejecutar la operación.
5. Informar el resultado con `[OK]`, `[ERROR]`, `[AVISO]` o `[INFO]`.
6. Si se mostró información, pausar con `Presione Enter para continuar...`.
7. Volver al punto que corresponde: el mismo menú, el menú principal o la salida.

Reglas de navegación:

- Menú principal: `[0] Salir`. Submenús: `[0] Volver`.
- La opción de salida o regreso es siempre la última y siempre es `0`.
- El rango válido de un menú es `0..N`; el de un catálogo es `1..N`.
- El prompt incluye el rango: `Seleccione una opcion (0-5): `.
- Un error de menú no cierra el menú: `[ERROR]` y vuelve a pedir la opción.
- Un error de formulario no reinicia el formulario: vuelve a pedir solo el campo.
- Nunca dejes una pantalla sin prompt ni mensaje final. El usuario siempre sabe
  qué hacer a continuación.
- No mezcles un resultado con el menú en la misma tirada: primero el resultado y
  la pausa, después el menú.
- Al salir: `[INFO] Hasta luego.` y terminar ordenadamente.

## 3. Pantallas

### 3.1 Bienvenida

- Bordes de `=`, título centrado, estado inicial y confirmación para entrar.
- No mostrar el menú hasta que el usuario presione Enter.

```text
======================================================================
                      CONCESIONARIA MULTIMARCAS
                  Sistema de Gestion de Stock - v1.0
======================================================================
 Estado inicial : 12 vehiculos en stock
 Condiciones    : 8 nuevos (0 km) / 4 usados
======================================================================

 Presione Enter para ingresar al sistema... 
```

### 3.2 Menú principal

- Título `MENU PRINCIPAL`.
- Opciones `[n] Texto`, una por línea.
- `[0] Salir` siempre última.
- Prompt con el rango completo, incluido el `0`.

```text
======================================================================
                            MENU PRINCIPAL
======================================================================
 [1] Alta de vehiculo
 [2] Modificar vehiculo
 [3] Consultar / listar stock
 [4] Baja de vehiculo
 [5] Gestion de marcas
 [0] Salir
======================================================================
 Seleccione una opcion (0-5): 
```

Error de opción y reintento, sin cerrar el menú:

```text
 Seleccione una opcion (0-5): 9
 [ERROR] Opcion invalida. Ingrese un numero entre 0 y 5.
 Seleccione una opcion (0-5): 3
```

### 3.3 Submenús

- Encabezado con la ruta: `MENU PRINCIPAL > GESTION DE STOCK`.
- `[0] Volver` siempre última.
- Mismas reglas de numeración y prompt que el menú principal.

```text
======================================================================
                  MENU PRINCIPAL > GESTION DE STOCK
======================================================================
 [1] Listar todo el stock
 [2] Filtrar por marca
 [3] Filtrar por condicion (N / U)
 [4] Filtrar por tipo de vehiculo
 [5] Filtrar por rango de precios
 [0] Volver
======================================================================
 Seleccione una opcion (0-5): 
```

### 3.4 Formularios

- Pedí **un único dato por vez**. Cada prompt indica qué se espera y, si aplica,
  el formato o el rango válido.
- Título de la operación. Si usás `PASO X DE Y`, calculá `Y` según el tipo de
  vehículo y la condición; si no querés esa complejidad, usá solo
  `ALTA DE VEHICULO`.
- Los datos ya cargados se muestran como contexto, pero no se vuelven a pedir.
- En una edición, mostrá el valor actual antes de pedir el nuevo.
- Si la condición es `N`, el kilometraje es `0` y no se pregunta; si es `U`, se
  pregunta y debe ser mayor que `0`.
- Ante un error, no reinicies el formulario ni cierres el menú: volvé a pedir
  solo el campo inválido y conservá lo ya ingresado.

```text
======================================================================
                          ALTA DE VEHICULO
======================================================================
 Tipo de vehiculo : Auto
 Marca            : Toyota
 Modelo           : Corolla
 Anio             : 2024
----------------------------------------------------------------------
 Condicion [N = Nuevo / U = Usado]: X
 [ERROR] Valor invalido. Ingrese N (nuevo) o U (usado).
 Condicion [N = Nuevo / U = Usado]: u
----------------------------------------------------------------------
 Kilometraje (mayor a 0, solo numeros): abc
 [ERROR] Se esperaba un numero entero mayor a 0. Reintente.
 Kilometraje (mayor a 0, solo numeros): 35000
 Color (ej. Blanco): Blanco
 Valor comercial (ej. 21500000.00): 21500000.00
======================================================================
```

### 3.5 Condición `N` / `U`

En **todos** los puntos donde se elija entre nuevo y usado (alta, modificación,
filtro de búsqueda, listado filtrado, cualquier otro):

- Prompt canónico: `Condicion [N = Nuevo / U = Usado]: `
- Aceptar solo `n`, `N`, `u`, `U`; normalizar con `trim().toUpperCase(Locale.ROOT)`.
- Traducir a `CondicionVehiculo.NUEVO` o `CondicionVehiculo.USADO`.
- Rechazar texto libre (`Nuevo`, `Usado`), números (`1`, `2`), vacío y cualquier
  otro carácter.
- No uses `leerEnum` con `NUEVO/USADO` para este campo: la entrada válida es
  `N` o `U`, no el nombre completo de la constante.

| Entrada | Resultado |
|---|---|
| `n`, `N` | `NUEVO` |
| `u`, `U` | `USADO` |
| vacío, `Nuevo`, `Usado`, `1`, `2`, `X` | `[ERROR]` y se vuelve a pedir solo la condición |

Mensaje de error canónico:

```text
[ERROR] Valor invalido. Ingrese N (nuevo) o U (usado).
```

### 3.6 Catálogos seleccionables (máximo 5 columnas)

Siempre que un campo requiera elegir entre opciones predefinidas o cargadas
desde un catálogo (marcas, tipos, colores, carrocerías, etc.):

- Mostrar las opciones numeradas con `1. ...`, `2. ...`.
- Organizarlas en **no más de 5 columnas**, con ancho fijo calculado según el
  texto más largo.
- El usuario selecciona **ingresando el número** (`1..N`). La condición `N`/`U`
  de la sección 3.5 es la excepción explícita.
- Si el catálogo está vacío, no imprimas una lista vacía:
  `[AVISO] No hay marcas cargadas.`, pausá y volvé al menú sin pedir selección.

Cálculo:

```text
sangria      = 0 para tablas, 1 para menus y catalogos
anchoIndice  = cantidad de digitos de N
anchoTexto   = longitud del texto ASCII mas largo del catalogo
anchoColumna = anchoIndice + 2 + anchoTexto + 2
columnas     = min(5, max(1, (ANCHO - sangria) / anchoColumna))
```

- Si `columnas` da 1, el listado queda vertical pero sigue numerado.
- Nunca superes las 5 columnas, aunque entren más.
- La última columna de cada fila no se rellena con espacios finales.
- Si el texto más largo no entra ni en una columna, truncalo para que
  `anchoColumna` no supere `ANCHO - sangria` y agregá `...`.

Ejemplo con 5 columnas:

```text
======================================================================
                         SELECCION DE COLOR
======================================================================
 Colores disponibles (7)
----------------------------------------------------------------------
 1. Blanco  2. Negro   3. Gris    4. Rojo    5. Azul
 6. Verde   7. Plata
----------------------------------------------------------------------
 Seleccione un color (1-7): 4
 [OK] Color seleccionado: Rojo
```

Ejemplo con 4 columnas:

```text
======================================================================
                        SELECCION DE MARCA
======================================================================
 Marcas disponibles (12)
----------------------------------------------------------------------
  1. Chevrolet    2. Fiat         3. Ford         4. Honda
  5. Hyundai      6. Jeep         7. Nissan       8. Peugeot
  9. Renault     10. Toyota      11. Volkswagen  12. Volvo
----------------------------------------------------------------------
 Seleccione una marca (1-12): 11
 [OK] Marca seleccionada: Volkswagen
```

Error de selección y reintento:

```text
 Seleccione una marca (1-12): 15
 [ERROR] Opcion invalida. Ingrese un numero entre 1 y 12.
 Seleccione una marca (1-12): 11
```

### 3.7 Tablas de resultados

- Cabecera fija en mayúsculas: `ID - MARCA - MODELO - ANIO - KM - COND - VALOR`.
  Abreviaturas fijas: `ANIO` = año, `COND` = condición.
- Debajo, una línea de `-` del ancho total.
- Texto a la izquierda (`%-Ns`); años, kilómetros y precios a la derecha
  (`%Nd`, `%N.2f`).
- Pie con `Total de registros mostrados: N`.
- Pausa de lectura antes de redibujar el menú.
- No uses `toString()` de la entidad como fila: elegí columnas explícitas.
- Si no hay resultados, mostrá `[AVISO]` y el total en `0`.

```text
======================================================================
                     LISTADO DE STOCK (3 unidades)
======================================================================
ID    - MARCA     - MODELO     - ANIO -     KM - COND  -         VALOR
----------------------------------------------------------------------
A-001 - Toyota    - Corolla    - 2024 -      0 - NUEVO - 21.500.000,00
A-002 - Ford      - Ranger     - 2022 -  45000 - USADO - 18.900.000,00
M-003 - Honda     - CB 500     - 2021 -  12000 - USADO -  7.800.000,00
----------------------------------------------------------------------
 Total de registros mostrados: 3
======================================================================

 Presione Enter para continuar... 
```

Estado vacío:

```text
======================================================================
                          LISTADO DE STOCK
======================================================================
 [AVISO] No hay vehiculos cargados en el stock.
----------------------------------------------------------------------
 Total de registros mostrados: 0
======================================================================

 Presione Enter para continuar... 
```

## 4. Resultados, errores y casos borde

### 4.1 Prefijos

| Prefijo | Uso | Ejemplo |
|---|---|---|
| `[OK]` | Operación exitosa | `[OK] Vehiculo registrado correctamente. ID: A-004.` |
| `[ERROR]` | Validación, entrada inválida, error de negocio o de persistencia | `[ERROR] Opcion invalida. Ingrese un numero entre 0 y 5.` |
| `[AVISO]` | Alerta no bloqueante o estado vacío | `[AVISO] No hay vehiculos cargados en el stock.` |
| `[INFO]` | Aclaración de flujo o cancelación | `[INFO] Operacion cancelada.` |

- El prefijo va al inicio del mensaje, sin color y sin adornos.
- Un mensaje por línea; no concatenes varios estados.
- No uses `Error:`, `Aviso:` ni `OK:` sin corchetes.
- Nunca imprimas `[OK]` si la operación lanzó una excepción.
- El mensaje de `[ERROR]` debe explicar qué se esperaba y el rango o formato
  válido, sin nombres de clases ni rutas de archivo.

Referencia rápida:

```text
[OK] Vehiculo registrado correctamente. ID: A-004.
[ERROR] Opcion invalida. Ingrese un numero entre 0 y 5.
[AVISO] No hay vehiculos cargados en el stock.
[INFO] Operacion cancelada.
```

### 4.2 Todos los resultados posibles

| Situación | Mensaje | Qué hace después |
|---|---|---|
| Alta, modificación o baja exitosa | `[OK] ...` | Pausa y volver al menú. |
| Dato de formulario inválido | `[ERROR] ...` | Reintentar solo ese campo. |
| Opción de menú o catálogo inválida | `[ERROR] ...` | Reintentar la selección. |
| Error de negocio (duplicado, no encontrado) | `[ERROR] ...` | Pausa y volver al menú o al campo responsable. |
| Error de persistencia | `[ERROR] No se pudo guardar el stock. Revise el archivo de datos.` | Pausa y volver al menú. |
| Listado o búsqueda sin datos | `[AVISO] No hay ...` | Pausa y volver al menú. |
| Catálogo vacío | `[AVISO] No hay marcas cargadas.` | Pausa y volver al menú sin pedir selección. |
| Baja cancelada | `[INFO] Operacion cancelada.` | Pausa y volver al menú. |
| Fin de entrada (`EOF`) | `[AVISO] Entrada finalizada. Cerrando el sistema.` | Salir ordenadamente. |
| Error inesperado | `[ERROR] Ocurrio un problema inesperado. Vuelva al menu.` | Pausa y volver al menú o salir. |

### 4.3 Errores y reintento

- Ante vacío, texto donde se espera número, número fuera de rango o un carácter
  distinto de `N`/`U`: mostrar `[ERROR]`, explicar qué se esperaba y volver a
  pedir **solo ese dato**.
- No reiniciar el formulario. No cerrar el menú. No perder lo ya ingresado.
- Si el error es de negocio (por ejemplo, identificador duplicado), mostrar
  `[ERROR]` y volver al campo responsable o al menú, sin cerrar la aplicación.
- Si el error es de persistencia, mostrar `[ERROR]` y volver al menú.
- Si el error es inesperado, un único manejador de último recurso en `Main`
  informa `[ERROR]` y vuelve al menú o sale; no uses `catch` vacíos ni muestres
  la traza al usuario.
- Para EOF con `Scanner`, usá `hasNextLine()` antes de `nextLine()` o capturá
  `NoSuchElementException`; `nextLine()` no devuelve `null`.

Patrón de condición:

```text
mientras (true) {
    mostrar("Condicion [N = Nuevo / U = Usado]: ");
    si (!lector.hasNextLine()) { avisar EOF y salir; }
    texto = lector.nextLine();
    normalizado = texto.trim().toUpperCase(Locale.ROOT);
    si (normalizado.equals("N")) devolver NUEVO;
    si (normalizado.equals("U")) devolver USADO;
    mostrar("[ERROR] Valor invalido. Ingrese N (nuevo) o U (usado).");
}
```

### 4.4 Confirmaciones

Antes de eliminar cualquier entidad (vehículo, marca, tipo de vehículo):

- Mostrá un resumen breve de la entidad: vehículo con ID, marca, modelo, año y
  condición; marca o tipo con su nombre.
- Pedí confirmación con `Confirma la eliminacion? [S/N]: `
- Aceptá solo `S`, `s`, `N`, `n`.
- Cualquier otra entrada se rechaza con `[ERROR] Ingrese S (si) o N (no).` y se
  vuelve a pedir la confirmación.
- `N` cancela con `[INFO] Operacion cancelada.` y no borra nada.
- Solo después de `S` se llama al servicio de baja.
- No borres primero y preguntes después.

```text
======================================================================
                        BAJA DE VEHICULO
======================================================================
 ID        : A-002
 Marca     : Ford
 Modelo    : Ranger
 Anio      : 2022
 Condicion : USADO
 Valor     : 18.900.000,00
----------------------------------------------------------------------
 Confirma la eliminacion? [S/N]: s
 [OK] Vehiculo A-002 eliminado del stock.
======================================================================

 Presione Enter para continuar... 
```

Cancelación y reintento:

```text
 Confirma la eliminacion? [S/N]: x
 [ERROR] Ingrese S (si) o N (no).
 Confirma la eliminacion? [S/N]: n
 [INFO] Operacion cancelada.
```

### 4.5 Pausas

- Después de un listado, una tabla, un detalle o el resultado de una operación,
  incluí `Presione Enter para continuar...` antes de redibujar el menú.
- Si el error se reintenta en el mismo campo, no hace falta pausa: el reintento
  es la pausa.
- Si el error vuelve al menú, incluí la pausa para que se pueda leer.
- No agregues pausa después de cada campo ni después del prompt del menú.

### 4.6 Casos borde

- Listado sin datos: `[AVISO]` + `Total de registros mostrados: 0` + pausa.
- Catálogo vacío: `[AVISO] No hay marcas cargadas.`, pausa y volver al menú.
- Error de persistencia: `[ERROR]` accionable, sin traza.
- Excepción de dominio: `[ERROR]` con el mensaje de la excepción.
- Excepción inesperada: `[ERROR] Ocurrio un problema inesperado. Vuelva al menu.`
- EOF: `[AVISO] Entrada finalizada. Cerrando el sistema.` y salida ordenada.
- Texto largo en una tabla: truncar con `...`; no romper la alineación.
- Texto con acentos o emojis: normalizar a ASCII antes de medir y mostrar.

## 5. Dónde vive cada cosa (sin `ConsolaUI`)

| Clase existente | Responsabilidad |
|---|---|
| `EstiloConsola` | `ANCHO`, líneas, título, separadores, prefijos, `aAscii`, `formatearMoneda` y helpers de columnas. |
| `EntradaConsola` | Lectura, parseo, rango de opciones, condición `N`/`U`, confirmación `S`/`N`, pausa y EOF. |
| `Main` | Composición de menús, tablas, navegación y mensajes de resultado. |
| `FormulariosVehiculo` | Captura de un dato por vez y selección de catálogos. |

- No crear una clase nueva de UI. Si falta un helper, va en `EstiloConsola` o en
  un método privado de la pantalla que lo usa.
- Mantené los métodos chicos. `EstiloConsola` sigue siendo una clase de
  utilidades estáticas: constantes, líneas, títulos, prefijos y formato. No le
  agregues estado, `Scanner` ni reglas de negocio.
- `EntradaConsola` puede reintentar internamente y mostrar `[ERROR]`; si se
  mantiene el esquema de excepciones, la pantalla captura y vuelve a pedir. Lo
  importante es que el usuario nunca vea un dato inválido aceptado.

## 6. Checklist

- [ ] No se creó `ConsolaUI` ni una clase nueva de UI.
- [ ] Solo se usan APIs del JDK 21; no se agregaron dependencias.
- [ ] No hay ANSI, emojis, caracteres de caja ni tabs de alineación.
- [ ] El texto visible es ASCII y usa `System.lineSeparator()`.
- [ ] Los datos del usuario se normalizan a ASCII antes de medir.
- [ ] El ancho es único (70) y los bordes se generan, no se escriben a mano.
- [ ] Toda la maquetación está en `diseno`; `negocio.*` no imprime.
- [ ] Los menús usan `[n]`, `[0] Salir`/`[0] Volver`, y el rango del prompt
      incluye el `0`.
- [ ] Los submenús muestran la ruta `MENU PRINCIPAL > ...`.
- [ ] Los formularios piden un dato por vez y conservan lo ingresado al reintentar.
- [ ] La condición se pide como `N`/`U` en todos los puntos y se normaliza.
- [ ] Los catálogos se numeran, se seleccionan por número y usan como máximo
      5 columnas.
- [ ] Las tablas alinean texto a la izquierda y números a la derecha, y muestran
      el total.
- [ ] Los mensajes usan `[OK]`, `[ERROR]`, `[AVISO]` o `[INFO]` según corresponda.
- [ ] Las eliminaciones muestran resumen y piden `[S/N]` antes de borrar.
- [ ] Los listados y resultados tienen pausa antes de redibujar el menú.
- [ ] Los estados vacíos, los errores de persistencia y el EOF están contemplados.
- [ ] El dinero usa un solo formato y `Locale.ROOT` solo para números estructurales.
- [ ] Se probó en Windows CMD/PowerShell y en la consola del IDE.
- [ ] El estudiante puede explicar y reproducir el cambio en vivo.

## 7. Anti-patrones

| Incorrecto | Correcto |
|---|---|
| Crear `ConsolaUI` o una clase nueva de UI | Usar `EstiloConsola`, `EntradaConsola` y métodos privados de la pantalla |
| `System.out.println` en un servicio o repositorio | Devolver datos o lanzar excepción; imprimir solo en `diseno` |
| `\u001B[32m[OK]\u001B[0m` | `[OK]` sin color |
| Caracteres de caja (U+2500 a U+257F) | `+----------+` o líneas de `=` y `-` |
| `1. Alta`, `2. Baja`, `6. Salir` en el menú | `[1] Alta`, `[2] Baja`, `[0] Salir` |
| Mensaje `entre 1 y 5` con una opción `[0] Salir` | Mensaje `entre 0 y 5` |
| `Opcion: ` o `Elija: ` | `Seleccione una opcion (0-5): ` |
| `Condicion (NUEVO/USADO): ` y aceptar la palabra | `Condicion [N = Nuevo / U = Usado]: ` y aceptar solo `N`/`U` |
| Listar 20 marcas en una columna | Numerarlas en hasta 5 columnas |
| Seleccionar una marca escribiendo su nombre | Seleccionar con `1..N` |
| Concatenar texto del usuario en la cadena de formato | Pasarlo como argumento de `String.format` |
| `String.format(Locale.ROOT, "%,.2f", dinero)` | Formateador único de dinero del proyecto |
| Imprimir marcas con `ë`, `ç` o emojis sin normalizar | `EstiloConsola.aAscii(...)` antes de medir |
| Espacios fijos para "centrar" | Cálculo de relleno sobre `ANCHO` |
| `catch (Exception e) { }` | Informar con `[ERROR]` o propagar |
| Imprimir `[OK]` aunque falle la persistencia | Imprimir `[OK]` solo después del éxito real |
| Reiniciar el formulario ante un dato inválido | Reintentar solo ese campo |
| Cerrar el menú ante una opción inválida | `[ERROR]` y volver a pedir la opción |
| `toString()` de la entidad como fila de tabla | Columnas explícitas y alineadas |
| Borrar sin confirmar | Resumen + `Confirma la eliminacion? [S/N]: ` |
| Tabla sin pausa y menú encima | Pausa antes de redibujar |
| `PASO X DE Y` hardcodeado | Calcular `Y` o usar solo el título de la operación |
| Resumen de baja con campos de vehículo para una marca | Resumen según la entidad |
