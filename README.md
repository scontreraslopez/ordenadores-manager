# Ordenadores Manager 🖥️

Ordenadores Manager es la app del técnico de mantenimiento de un aula de informática. De cada PC
del aula (PC1, PC2…) se revisa **un** componente: torre, pantalla, teclado o ratón. Por la mañana
el técnico ve la lista de PCs. Cuando arregla un componente averiado, lo marca como **OK**. Hasta
entonces el componente sigue **averiado** (X).

Es el proyecto del examen: con él vas a practicar composición, estado, MVVM y navegación.
**Este README es el enunciado.**

> Proyecto educativo. Los datos son de ejemplo, escritos a mano.

## ⚠️ Antes de empezar, lee esto

Tómate **10 minutos** para leer este documento entero y para probar la app antes de escribir código.
No es tiempo perdido.

**Este enunciado es tu brújula.** El examen es una secuencia de ejercicios cortos, agrupados en
tres bloques (**A**, **B** y **C**). Cada ejercicio tiene un identificador (**A1**, **A2**… **C4**)
y en el código hay un `TODO` con ese mismo identificador. En todo momento tienes que saber en qué
ejercicio estás.

Reglas del juego:

- **Hay una ruta sugerida** (apartado 7): primero una app que funcione y luego a subir nota.
  Es una sugerencia: hazlo en el orden en que te sientas más cómodo. Dentro de cada bloque, eso
  sí, ve en orden (A2 antes que A3, B1 → B2 → B3, C1 → C2 → C3 → C4).
- **Si un ejercicio se te atasca, no te quedes ahí.** Déjalo compilando y pasa a otro.
- **Al terminar cada ejercicio la app debe compilar.** Si un ejercicio rompe la compilación a
  propósito, su `TODO` te avisa (⚠️) y te dice en qué ejercicio se arregla.
- **Antes de saltar, deja el proyecto compilando.** Deshaz con `Ctrl+Z` o, en el archivo,
  clic derecho → **Local History → Show History** y vuelve a una versión anterior. También puedes utilizar git.
- **El "cómo" está en el código.** Cada ejercicio tiene un comentario `TODO (A1 · …)` con pistas
  paso a paso. Para verlos todos: **View → Tool Windows → TODO**.
- **No hace falta tocar** `MainActivity`, `model/`, `data/`, `ui/theme/`, `strings.xml` ni
  `BackButton`.

## 1. Así se ve terminada

Este es el recorrido completo con la app acabada. Léelo de izquierda a derecha y de arriba abajo:

| 1. Lista de PCs | 2. Filtro *Solo con averías* | 3. Detalle del PC pulsado |
|:---:|:---:|:---:|
| ![Lista con los ocho PCs, correctos y averiados](docs/screenshots/01-lista.png) | ![Con el filtro activo solo quedan los averiados](docs/screenshots/02-filtro.png) | ![Detalle del PC2 con la flecha de volver](docs/screenshots/03-detalle.png) |
| Los 8 PCs. Sin flecha de volver: es la primera pantalla. | Solo quedan los averiados. | Título nuevo y flecha de volver. El teclado está averiado (X). |

| 4. Se marca el componente como OK | 5. Se vuelve a la lista | 6. Se quita el filtro |
|:---:|:---:|:---:|
| ![El teclado del PC2 marcado como OK](docs/screenshots/04-componente-reparado.png) | ![Lista filtrada sin el PC2](docs/screenshots/05-volver-con-filtro.png) | ![Lista completa con el PC2 correcto](docs/screenshots/06-lista-reparado.png) |
| Al tocar la fila pasa de X a OK. | El filtro sigue activo y PC2 ya no sale, porque ya no está averiado. | PC2 aparece como **Correcto**: el cambio del detalle llega a la lista. |

- **Lista** (`PcHomeScreen`): todos los PCs. El chip *Solo con averías* oculta los que están
  correctos.
- **Detalle** (`PcDetailScreen`): el PC que has pulsado. Al tocar la fila del componente se marca
  como OK o como averiado (X), y **ese cambio se ve en la lista** al volver.
- **Barra superior**: el título cambia según la pantalla. La flecha de volver solo aparece en el
  detalle.

## 2. Qué se evalúa y cómo se corrige

| Bloque | Qué demuestra | Ejercicios | Puntos |
|---|---|---|---|
| **A · Composición y estado** | Maquetar un componente con `Column` y `Text`, y convertir componentes *stateful* en *stateless* (*state hoisting*) | A1, A2, A3, A4 | 3 |
| **B · MVVM** | Sacar el estado a un `UiState` + `ViewModel` con `StateFlow` | B1, B2, B3 | 4 |
| **C · Navegación** | Navegar lista → detalle con Navigation 3 y una `TopAppBar` | C1, C2, C3, C4 | 3 |

**Reglas generales**

1. ⛔ **Si el proyecto no compila, o la app se cierra al arrancar, la nota es 0.** Se corrige tal
   cual lo entregas: no se arregla nada al corregir.
2. **Solo puntúa lo que funciona.** Un nivel se consigue cuando lo que describe se ve funcionando
   en la app o en la *preview*. El código comentado o que no se ejecuta no cuenta.
3. **Los niveles se acumulan.** Para tener un nivel tienes que cumplir también los anteriores.
   Cuenta el nivel más alto al que llegas, no se suman niveles sueltos.

**Bloque A · Composición y estado (3 puntos)**

| Parte | Nivel | Qué hace falta | Nota |
|---|---|---|---|
| Composición (A1) | 0 | La tarjeta sigue en una línea, o enseña `TOWER` o `true` | 0 |
| | 1 | Dos líneas, pero falta el estilo o el margen | 0,5 |
| | 2 | Igual que la captura, con los textos de `strings.xml` | 1 |
| Estado (A2–A4) | 0 | Ningún componente es *stateless* | 0 |
| | 1 | A2 + A3 **o** A4 funcionan, y las *previews* compilan | 1 |
| | 2 | A2 + A3 **y** A4 | 1,5 |
| | 3 | Lo anterior, sin ningún `remember` de estado en los componentes y con las firmas valor + evento exactas | 2 |

**Bloque B · MVVM (4 puntos)**

| Nivel | Qué hace falta | Nota |
|---|---|---|
| 0 | No hay `UiState`, o el ViewModel no se puede usar | 0 |
| 1 | B1: `data class` con `val` que guarda lo que necesita la UI (la lista, el filtro y el id del PC seleccionado) | 0,5 |
| 2 | B2: `MutableStateFlow` privado, `StateFlow` público y eventos con `update { it.copy(...) }` | 1,5 |
| 3 | **B3: conectado, y el filtro sobrevive a la rotación** | 3 |
| 4 | Los tres eventos funcionan bien (el *toggle* sin modificar la lista original) y no queda estado en `OrdenadoresManagerApp` | 4 |

**Bloque C · Navegación (3 puntos)**

| Nivel | Qué hace falta | Nota |
|---|---|---|
| 0 | No hay claves | 0 |
| 1 | C1 + C2: claves `@Serializable` que son `NavKey`, y back stack creado | 0,5 |
| 2 | **C3: al pulsar un PC se ve su detalle, y *atrás* vuelve a la lista** (vale la versión sin ViewModel que propone su `TODO`) | 1,5 |
| 3 | C4: el título cambia según la pantalla, y la flecha solo sale en el detalle y vuelve | 2,5 |
| 4 | Todo integrado: el recorrido de las capturas del apartado 1 funciona entero (el componente marcado como OK se ve en la lista y el filtro se mantiene al volver) | 3 |

## 3. Modelo de datos

El modelo ya está hecho (`model/`) y **no tienes que cambiarlo**. En el aula hay **PCs**. De cada
PC se revisa **un componente**, que es de uno de los cuatro tipos posibles y está correcto o
averiado. El modelo es plano: no hay listas anidadas.

```mermaid
classDiagram
    direction LR
    Pc --> ComponentType : componente
    class Pc {
        +Int id
        +String name
        +ComponentType componentType
        +Boolean ok
    }
    class ComponentType {
        <<enumeration>>
        TOWER
        SCREEN
        KEYBOARD
        MOUSE
    }
```

| Clase | Campos | Para qué sirve |
|---|---|---|
| `Pc` | `id: Int`, `name: String`, `componentType: ComponentType`, `ok: Boolean` | Un PC del aula (`"PC3"`) y el componente que se revisa. `ok = true` → correcto; `ok = false` → averiado. |
| `ComponentType` | enum | Los 4 tipos de componente. Cada uno guarda el id de su texto (`labelRes`) y de su icono (`iconRes`). |

| Valor de `ComponentType` | Texto en la app |
|---|---|
| `TOWER` | Torre |
| `SCREEN` | Pantalla |
| `KEYBOARD` | Teclado |
| `MOUSE` | Ratón |

Las dos son `data class` (o `enum`) con todas sus propiedades `val`: **no se modifican**. Para
"cambiar" un PC se crea una copia con `copy(...)`.

## 4. De dónde salen los datos

De `data/PcRepository`. Es un `object`, así que lo usas directamente, sin crearlo:

| Función | Devuelve |
|---|---|
| `PcRepository.getPcs()` | La lista con los **8 PCs** de ejemplo (4 averiados). |
| `PcRepository.getPc(id)` | El PC con ese id. Si no existe, **no devuelve `null`**: devuelve `PcRepository.ERROR_PC` (id `-1`). |

Los datos están en memoria: cada vez que arrancas la app vuelven a estar como al principio. Es
normal.

## 5. Mapa del proyecto

```
app/src/main/java/net/iessochoa/sergiocontreras/ordenadoresmanager/
├── OrdenadoresManagerApp.kt         ✏️ C2, C3, C4, B3 (y de paso A3, A4) · raíz de la UI: tema + Scaffold
├── MainActivity.kt                     (no se toca)
├── data/PcRepository.kt                (no se toca) los datos
├── model/                              (no se toca) Pc, ComponentType
├── navigation/Keys.kt               ✏️ C1 · vacío
└── ui/
    ├── OrdenadoresManagerUiState.kt   ✏️ B1 · vacío
    ├── OrdenadoresManagerViewModel.kt ✏️ B2 · ViewModel vacío
    ├── components/
    │   ├── PcCard.kt                ✏️ A1  👀 y además, ejemplo de componente stateless
    │   ├── ComponentRow.kt          ✏️ A2
    │   └── BackButton.kt               (no se toca) lo usarás en C4
    ├── screens/
    │   ├── PcDetailScreen.kt        ✏️ A3
    │   └── PcHomeScreen.kt          ✏️ A4
    └── theme/                          (no se toca) colores, tipografía y tema
```

Stack: Kotlin 2.4 · Jetpack Compose (BOM 2026.09) + Material 3 · Navigation 3 (1.2) +
kotlinx.serialization · Lifecycle 2.11 (ViewModel para Compose) · minSdk 26 · targetSdk 37.

## 6. Prueba la app antes de tocar nada

1. Abre el proyecto en Android Studio y espera a que termine la sincronización de Gradle.
2. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o
   superior.

La app arranca y enseña la lista, pero está a medio hacer **a propósito**. Fíjate en esto:

| Si haces esto… | …pasa esto ❌ | Se resuelve al implementar |
|---|---|---|
| Miras las tarjetas de la lista | Todo en una línea, pegado al borde y con `TOWER true` | A1 |
| Abres `ComponentRow.kt` | Guarda su propio `ok` con `remember`: la fila cambia entre OK y X, pero el cambio no sale de la fila | A2, A3 |
| Activas *Solo con averías* y rotas la pantalla | El filtro se pierde | A4, B1, B2, B3 |
| Pulsas un PC | No pasa nada: no hay navegación | C1, C2, C3 |
| Buscas la pantalla de detalle | Solo se ve en su *preview* | C3 |
| Buscas la barra de arriba con el título | No hay | C4 |

## 7. Ejercicios

Mucha gente se pone nerviosa y empieza a picar código sin saber muy bien por dónde ni para qué.
Tranquilidad: si has leído hasta aquí, ya sabes de qué va la app, cómo son los datos, dónde está
cada cosa y cómo se corrige. Ahora, ejercicio a ejercicio.

> En cada ejercicio, **lee el `TODO` del archivo entero antes de escribir**. Los pasos vienen
> numerados.

### Ruta sugerida: primero un MVP

Es una **sugerencia**, no una obligación. Si te sientes más cómodo haciendo los bloques en orden
(A → B → C) o de otra forma, adelante. Cuando un ejercicio cambia según lo que ya tengas hecho, su
`TODO` te lo dice (busca *«¿Ya tienes…?»*).

La idea de la ruta es tener cuanto antes una app que **funcione**, un MVP (lista → detalle →
volver), y a partir de ahí ir subiendo nota. Así, pase lo que pase, entregas algo que compila y se
puede usar.

| Fase | Ejercicios | Qué tienes al acabar |
|---|---|---|
| 0 · Calentamiento (10 min como mucho) | A1 | Las tarjetas de la lista se ven bien |
| 1 · MVP | C1 → C2 → C3 → C4 | La app navega: lista → detalle → volver, con título y flecha |
| 2 · El ViewModel | B1 → B2 | El ViewModel existe y compila, aunque todavía no se usa |
| 3 · Estado | A2 → A3 → A4 | Los componentes son *stateless* |
| 4 · Conectar | B3 | El filtro sobrevive a la rotación y el componente marcado como OK se ve en la lista |
| 5 · Repaso | — | Compruebas que compila y repasas el recorrido de las capturas (apartado 1) |

¿Por qué B3 va al final? Porque conecta el ViewModel con las pantallas, y para conectarlas tienen
que recibir el estado por parámetro: eso es justo lo que haces en A2–A4.
