---
name: generador-manual-web
description: Genera desde cero el documento web del proyecto en un único archivo HTML autocontenido (docs/manual-proyecto.html), con estética Dark Navy, CSS/JS inline, y contenido vinculado al código real de src/.
---

# Skill: generador-manual-web

## 0. Propósito y alcance

Este skill genera **desde cero** el manual web del proyecto *Concesionaria Multimarcas* en un
único archivo HTML autocontenido: `docs/manual-proyecto.html`.

- **No** modifica ningún `.java`, ni archivos de datos, ni el UML ni el JavaDoc.
- **No** genera el HTML hasta que el estudiante lo pida explícitamente; este skill
  solo define cómo hacerlo.
- El resultado debe ser un archivo **100 % autocontenido**: sin CDNs, sin fuentes
  externas obligatorias, sin dependencias remotas, sin build ni bundler.
- El HTML se abre con doble clic en cualquier navegador moderno.

## 1. Entrada esperada

Antes de generar, el skill **debe inspeccionar** (leer, no inventar):

- Todo `src/` (paquetes `diseno`, `negocio.modelo`, `negocio.servicio`,
  `negocio.persistencia`, `negocio.excepciones`, `negocio.util`).
- Los archivos de datos en `data/` (`marcas.txt`, `carroceria.txt`,
  `estiloMotocicleta.txt`, `stock.txt`).
- `docs/diagrama_clases.puml` y `README.md` si existen (solo para contextualizar).
- `AGENTS.md` y `.opencode/instructions/reglas-java.md` para respetar convenciones.

**Regla de oro:** solo se mencionan clases, métodos, comandos, archivos `.txt` y
decisiones que existan realmente en el repositorio. Si algo no se encuentra, se omite
o se marca como "no verificable", nunca se inventa.

## 2. Salida

- Ruta exacta: `docs/manual-proyecto.html`.
- Un solo archivo HTML, con `<style>` y `<script>` inline.
- Codificación: **UTF-8 sin BOM** (ver §3.1).
- Sin referencias a archivos externos (`<link rel="stylesheet" href="...">`,
  `<script src="...">`, `<img src="...">` con rutas remotas).

## 3. Sistema de diseño obligatorio (Dark Navy, desde cero)

### 3.1 Codificación UTF-8 limpia

- El documento debe declarar `<meta charset="UTF-8">` dentro de `<head>`.
- Guardar el archivo siempre en **UTF-8** (sin BOM) para que tildes, eñes, puntos
  medios (`·`) y flechas (`→`) se vean correctamente.
- Prohibido cualquier rastro de *mojibake*: las secuencias tipicas de doble codificacion (vocal acentuada, guion largo, flecha, ene, a con tilde, etc.)
- Antes de cerrar, verificar con una búsqueda literal que no aparezcan las
  secuencias de doble codificacion habituales. Si aparecen, corregir la codificacion y
  reescribir el archivo.
- El contenido textual del HTML (títulos, párrafos, etiquetas) puede llevar
  acentos y caracteres especiales; el código Java embebido mantiene su forma
  original.

### 3.2 Paleta de colores Dark Navy

Variables CSS obligatorias en `:root`:

```css
:root {
  /* Fondos */
  --bg-0: #050a14;          /* fondo principal profundo */
  --bg-1: #08101e;          /* fondo secundario */
  --surface: #0b1324;       /* tarjeta elevada */
  --surface-2: #0f172a;     /* tarjeta elevada 2 */
  --border: rgba(56, 189, 248, 0.16);  /* borde sutil cian */

  /* Acentos */
  --accent: #38bdf8;        /* cian eléctrico */
  --accent-2: #0ea5e9;      /* celeste */

  /* Texto */
  --text: #f8fafc;          /* títulos blancos nítidos */
  --text-soft: #cbd5e1;     /* párrafos */
  --muted: #94a3b8;        /* gris pizarra */

  /* Hero glow */
  --hero-glow: radial-gradient(60% 80% at 20% 0%, rgba(56,189,248,0.18), transparent 70%);
}
```

- Fondo principal azul marino profundo (`#050a14` / `#08101e`).
- Superficies de tarjetas elevadas (`#0b1324` / `#0f172a`) con bordes sutiles
  (`rgba(56, 189, 248, 0.16)`).
- Sutil resplandor radial azulado en la tarjeta principal (*Hero*).
- Acentos en cian/celeste eléctrico (`#38bdf8` / `#0ea5e9`) para:
  - eyebrows en mayúsculas con `letter-spacing` amplio,
  - bordes de botones activos,
  - pills de tecnologías.
- Tipografía sans-serif limpia (`Inter`, `Segoe UI`, `system-ui`); títulos en
  blanco nítido (`#f8fafc`) y párrafos en gris pizarra (`#94a3b8` / `#cbd5e1`).

### 3.3 Tipografía

```css
body {
  font-family: "Inter", "Segoe UI", system-ui, -apple-system, sans-serif;
  background: var(--bg-0);
  color: var(--text-soft);
  line-height: 1.6;
}
h1, h2, h3 { color: var(--text); }
code, pre, .mono { font-family: "Consolas", "Courier New", monospace; }
```

### 3.4 Componentes visuales e interactivos (CSS y JS inline autocontenidos)

Todos los componentes se implementan con CSS y JS **inline** dentro del mismo HTML.

#### a) Encabezado superior (header)

- Eyebrow institucional: `TFI · PROGRAMACIÓN II · UTN FRRE` (mayúsculas, cian,
  `letter-spacing: 0.18em`, tamaño pequeño).
- Título `<h1>` del proyecto.
- Subtítulo breve.
- Botonera de navegación rápida alineada a la derecha, con estado activo
  resaltado en cian (`border-color: var(--accent)`, fondo sutil).

#### b) Barra `STACK DEL TFI`

- Etiqueta monoespaciada (`STACK DEL TFI`) seguida de *pills* redondeadas con
  borde cian.
- Pills fijas según el proyecto real: `Java 21`, `POO`, `Arquitectura en Capas`,
  `Persistencia .txt`, `Excepciones`. (No inventar tecnologías no usadas.)

#### c) Franja informativa autocontenida

- Banner horizontal con borde sutil indicando que es un HTML único sin
  dependencias externas, con acordeones, fragmentos copiables y navegación
  interactiva.

#### d) Tarjeta Hero

- Contenedor redondeado con gradiente sutil (`var(--hero-glow)` + `var(--bg-1)`).
- Eyebrow cian, titular de impacto, descripción general del sistema y dos
  botones CTA: primario con acento cian y secundario neutro.

#### e) Secciones numeradas (`01 · ...`, `02 · ...`)

- Encabezados jerárquicos con acordeones desplegables para explicaciones o
  defensa oral.
- Bloques de código/consola con botón de copiado rápido (JS con
  `navigator.clipboard` y fallback).
- Tarjetas comparativas de arquitectura (Diseño vs. Negocio, etc.).

#### f) JavaScript mínimo requerido

- Toggle de acordeones (añadir/quitar clase `open`).
- Copiado de bloques de código (botón "Copiar" que copia el `textContent` del
  bloque).
- Resaltado del botón activo en la navegación (scroll-spy básico o por click).
- Sin librerías externas.

Ejemplo de JS inline de referencia:

```js
document.querySelectorAll('.accordion-header').forEach(btn => {
  btn.addEventListener('click', () => {
    btn.parentElement.classList.toggle('open');
  });
});

document.querySelectorAll('.copy-btn').forEach(btn => {
  btn.addEventListener('click', async () => {
    const code = btn.parentElement.querySelector('code').textContent;
    try { await navigator.clipboard.writeText(code); }
    catch (e) {
      const ta = document.createElement('textarea');
      ta.value = code; document.body.appendChild(ta); ta.select();
      document.execCommand('copy'); document.body.removeChild(ta);
    }
    btn.textContent = 'Copiado';
    setTimeout(() => btn.textContent = 'Copiar', 1200);
  });
});
```

## 4. Estructura de contenido (3 bloques obligatorios)

El HTML debe organizarse en tres grandes bloques coherentes con el código real.

### Bloque 1 — Ejes Temáticos del TFI

Una sección dedicada por cada **EJE TEMÁTICO DEL TFI** (14 ejes de la consigna),
vinculando cada eje de forma exacta con las clases, paquetes y decisiones técnicas
implementadas en el repositorio:

1. **Dominio & Abstracción** → `negocio.modelo.Vehiculo` (abstracta), `Auto`,
   `Camioneta`, `Motocicleta`.
2. **Arquitectura en Capas** → paquetes `diseno` / `negocio.modelo` /
   `negocio.servicio` / `negocio.persistencia` / `negocio.excepciones`.
3. **Modelado POJO / JavaBean** → atributos `private`, getters/setters validados
   (ej. `Vehiculo.setMarca`, `setModelo`, etc.).
4. **Herencia y Polimorfismo** → `Vehiculo` abstracta, `getTipoVehiculo()`,
   `calcularValorComercial()`, `toString()` sobrescrito en subclases.
5. **Interfaces de Comportamiento** → `negocio.modelo.interfaces.Cotizable`
   (implementada por `Vehiculo`).
6. **Manejo de Excepciones** → `negocio.excepciones.*` (checked, propias del
   dominio).
7. **Tipos Enumerativos (Enums)** → `CondicionVehiculo`, `TipoVehiculo`,
   `MarcaVehiculo` (si aplica), `Carroceria`, `EstiloMotocicleta`.
8. **Interfaz de Consola** → `diseno.Main`, `EntradaConsola`, `EstiloConsola`,
   `FormulariosVehiculo`.
9. **Wrappers y Conversiones** → `Integer.parseInt`, `Double.parseDouble` en
   `EntradaConsola`/`FormulariosVehiculo`.
10. **Colecciones & Sobreescritura** → `List<Vehiculo> stock`,
    `Map<String, Vehiculo> indice`, `equals`/`hashCode`/`toString` de `Vehiculo`.
11. **Persistencia de Datos** → `RepositorioGenerico<T,ID>`,
    `RepositorioVehiculos`, `VehiculoCodec`, archivos `.txt` en `data/`.
12. **Uso de Genéricos (Generics)** → `RepositorioGenerico<T, ID>`,
    `RepositorioMarcas`, `RepositorioCarrocerias`, `RepositorioEstilosMotocicleta`.
13. **Diagrama de Clases UML** → `docs/diagrama_clases.puml` / `.png`.
14. **Documentación del Código** → JavaDoc en clases/métodos públicos.

Cada eje debe incluir: nombre del eje, porcentaje de rúbrica (si aplica), clases
implicadas, una explicación breve y un fragmento de código real (copiado de `src/`,
no inventado).

### Bloque 2 — Recorrido por Conceptos y Arquitectura Clave

Explicación clara y visual de los temas más relevantes del proyecto para su defensa
oral:

- Separación estricta entre `Diseño` y `Negocio` (dependencias, prohibición de
  `Scanner`/`System.out` en `negocio.*`).
- Herencia y polimorfismo en vehículos (`Vehiculo` abstracta, subclases, método
  abstracto `getTipoVehiculo()`).
- Colecciones utilizadas (`List<Vehiculo>`, `Map<String, Vehiculo>` y su clave de
  identidad).
- Excepciones propias (lista real de `negocio.excepciones`).
- Persistencia en archivos `.txt` (formato `tipo|identificador|...`, escape,
  `asegurarArchivo`).
- Catálogos dinámicos (`Marca`, `Carroceria`, `EstiloMotocicleta`) y bloqueo de
  borrado en uso.

### Bloque 3 — Manual de Funcionamiento del Sistema

Guía práctica:

- Ejecución en Java 21 (comando `java -cp ... diseno.Main` o el `.bat`/
  `.jar` si existen; verificar antes de mencionar).
- Carga inicial automática de archivos `.txt` (`cargar()` de cada servicio).
- Mapa de menús de consola (menú principal 0-7, submenús de consultas y
  gestión de catálogos) — copiar tal cual de `Main.java`.
- Convenciones de entrada (`N`/`U`, mayúsculas/minúsculas, validación).
- Gestión de vehículos (alta, modificación, consulta, baja).
- Administración y bloqueo de borrado en catálogos (`Marca`, `EstiloMotocicleta`,
  `Carroceria`) — excepciones `*EnUsoException`.
- Manejo de errores (traducción de excepciones a mensajes `[ERROR]`, etc.).

## 5. Procedimiento de generación (pasos)

1. **Inspeccionar** `src/` y `data/` (ver §1). Anotar clases, métodos, enums,
   excepciones, archivos `.txt` y menús reales.
2. **Crear** `docs/manual-proyecto.html` con la estructura base:
   `<!DOCTYPE html>`, `<html lang="es">`, `<head>` con `<meta charset="UTF-8">`,
   `<title>`, `<style>` inline, y `<body>` con header, barra STACK, franja,
   Hero y secciones numeradas.
3. **Volcar** el CSS de §3.2-3.3 y los componentes de §3.4.
4. **Generar** el contenido de los 3 bloques (§4) usando únicamente información
   real del repositorio.
5. **Embeber** fragmentos de código Java reales dentro de `<pre><code>...</code></pre>`,
   escapando `<`, `>`, `&`.
6. **Agregar** el JS inline de §3.4.f.
7. **Verificar** (§6).

## 6. Checklist de verificación (obligatorio antes de cerrar)

- [ ] Archivo en `docs/manual-proyecto.html`.
- [ ] `<meta charset="UTF-8">` presente.
- [ ] Sin mojibake (las secuencias de doble codificacion habituales no aparecen).
- [ ] Sin CDNs ni recursos externos (`grep -i "http" docs/manual-proyecto.html`
  solo debe mostrar texto, no `<link`/`<script src`/`<img src` remotos).
- [ ] CSS y JS inline (todo dentro del mismo archivo).
- [ ] 14 ejes presentes con clases reales.
- [ ] 3 bloques de contenido presentes.
- [ ] Menús copiados de `Main.java` sin inventar opciones.
- [ ] Archivos `.txt` mencionados existen en `data/`.
- [ ] Se abre correctamente en navegador (verificación manual).
- [ ] El estudiante puede explicar cada sección.

## 7. Lo que este skill NO hace

- No modifica código `.java`.
- No genera el HTML por sí solo sin pedido explícito.
- No agrega funcionalidades, capas ni dependencias.
- No inventa clases, métodos, comandos ni archivos `.txt`.

## 8. Preguntas de defensa sugeridas (para el estudiante)

- ¿Por qué el HTML es autocontenido y sin CDNs?
- ¿Cómo se garantiza UTF-8 sin mojibake?
- ¿Qué clases vinculan el Eje 4 (Herencia y Polimorfismo)?
- ¿Qué archivo persiste el stock y en qué formato?
- ¿Qué excepción se lanza al intentar borrar una marca en uso?