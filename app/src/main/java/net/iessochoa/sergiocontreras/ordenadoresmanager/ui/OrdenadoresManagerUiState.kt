package net.iessochoa.sergiocontreras.ordenadoresmanager.ui

import net.iessochoa.sergiocontreras.ordenadoresmanager.model.Pc

/*
 * DONE (B1 · MVVM) Crea aquí el estado de la UI: `data class OrdenadoresManagerUiState(...)`.
 *
 * Pistas:
 *  - Es una "foto" de todo lo que la UI necesita para pintarse. Solo datos, nada de lógica de
 *    Android ni de Compose.
 *  - Piensa qué cosas cambian mientras se usa la app. Ahora mismo, en OrdenadoresManagerApp,
 *    viven con `remember`; esas son las candidatas:
 *      · la lista de PCs,
 *      · si el filtro "Solo con averías" está activo,
 *      · qué PC se ha seleccionado para ver su detalle.
 *  - Puedes darle un valor por defecto a cada propiedad, así `OrdenadoresManagerUiState()` crea el estado inicial.
 *  - Para el PC seleccionado basta con guardar la id, luego puedes filtrar getPc(id) para obtener el PC completo.
 *
 */

data class OrdenadoresManagerUiState(
    val pcList: List<Pc>,
    val showOnlyFaulty: Boolean,
    val selectedPcId: Int
)