package net.iessochoa.sergiocontreras.ordenadoresmanager.ui

import androidx.lifecycle.ViewModel

/*
 * TODO (B2 · MVVM) Implementa el ViewModel de la app.
 *
 * Pistas:
 *  - Guarda el estado en un flujo mutable PRIVADO, inicializado con los PCs del
 *    `PcRepository`, y expón hacia fuera una versión de SOLO LECTURA:
 *        private val _uiState = MutableStateFlow(...)
 *        val uiState: StateFlow<...> = _uiState.asStateFlow()
 *  - Cada evento de la UI es una función pública (`onAlgo(...)`). Si el evento lleva un valor,
 *    recíbelo como parámetro (p. ej. el nuevo valor del filtro, o el id del PC pulsado).
 *  - Para cambiar el estado usa `_uiState.update { it.copy(...) }`.
 *  - Marcar un componente como OK o averiado: una `data class` no se modifica; genera una lista
 *    nueva (`map`) donde el PC afectado se sustituye por su `copy(ok = ...)`.
 *
 */

class OrdenadoresManagerViewModel : ViewModel() {

}
