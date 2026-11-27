# Ordenadores Manager 🖥️

Aplicación para revisar los PCs de un aula de informática. De cada PC (PC1, PC2, …) se revisa
**un** componente: **torre**, **pantalla**, **teclado** o **ratón**, que está OK o averiado.

Es el mismo modelo que Boscauto (órdenes de trabajo de un taller), pero aplicado a un aula.
Una excusa para practicar navegación, estado y MVVM.

> Proyecto educativo y personal. Los datos son de ejemplo, escritos a mano.

## ¿De qué va?

En el detalle de un PC aparece su componente revisado, que se marca como **OK** o **X**
(averiado) pulsando sobre su fila.

## Qué hace ahora mismo

- **Lista de PCs** (`PcListScreen`): tarjetas con el nombre del PC y "componente · estado" (p. ej. "Teclado · Averiado").
  Un `FilterChip` "Solo con averías" filtra la lista. El estado del filtro vive en
  `OrdenadoresManagerApp` y la pantalla solo lo recibe (*state hoisting*).
- **Detalle del PC** (`PcDetailScreen`): cabecera con el nombre y el estado, y la fila del
  componente. `ComponentRow` es un `toggleable` con `Role.Checkbox` que muestra OK / X.
  Todavía no está conectada a la lista ni cambia nada.
- **Tipos de componente con `enum class`** (`ComponentType`): cada tipo guarda su `@StringRes` y su
  `@DrawableRes`. Los iconos son VectorDrawables sencillos en `res/drawable/component_*.xml`, de
  momento como placeholder.
- **Modelo plano** (`Pc`): `id`, `name`, `componentType` y `ok`. Sin listas anidadas.
- **Datos de ejemplo** (`PcRepository`): ocho PCs escritos a mano, con varios averiados para que el
  filtro tenga algo que mostrar. `getPc(id)` busca uno por id y, si no existe, devuelve `ERROR_PC`
  en lugar de `null`.

## Hoja de ruta

- [x] Componentes Compose reutilizables y estado elevado
- [x] Modelar los tipos de componente con `enum` en lugar de `Int` (`ComponentType`)
- [x] Lista de PCs con filtro "Solo con averías"
- [x] Pantalla de detalle del PC (sin conectar todavía)
- [ ] **Navegación** con Navigation Compose: lista → detalle pasando el `id`
- [ ] **MVVM**: sacar el estado a un `ViewModel` con `StateFlow` (filtro y toggle OK/X del componente), que también sobrevive a la rotación
- [ ] Lo que vaya surgiendo…

## Stack

- Kotlin 2.2
- Jetpack Compose (BOM 2026.02) + Material 3
- minSdk 26 · targetSdk 37

## Estructura

```
app/src/main/java/net/iessochoa/sergiocontreras/ordenadoresmanager/
├── MainActivity.kt
├── OrdenadoresManagerApp.kt # Raíz de la UI: tema + Scaffold
├── data/                    # PcRepository
├── model/                   # Pc, ComponentType
└── ui/
    ├── components/          # PcCard, ComponentRow
    ├── screens/             # PcListScreen, PcDetailScreen
    └── theme/               # Colores, tipografía y tema
```

## Cómo ejecutarla

1. Abre el proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Ejecuta la configuración `app` en un emulador o en un dispositivo con Android 8.0 (API 26) o superior.
