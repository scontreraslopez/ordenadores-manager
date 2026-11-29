package net.iessochoa.sergiocontreras.ordenadoresmanager.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository

/*
 * DONE (B2 · MVVM) Implementa el ViewModel de la app.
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

    /* Este bloque es auxiliar por no escribir un churro de golpe */
    private val errorPc = PcRepository.ERROR_PC
    private val pcList = PcRepository.getPcs()

    private val initialUiState = OrdenadoresManagerUiState(
        pcList = pcList,
        showOnlyFaulty = false,
        selectedPcId = errorPc.id
    )
    /* Fin del bloque auxiliar */

    private val _uiState = MutableStateFlow(initialUiState)
    val uiState: StateFlow<OrdenadoresManagerUiState> = _uiState.asStateFlow()


    fun onPcClick(pcId: Int) {
        _uiState.update { it.copy(selectedPcId = pcId) }
    }

    fun onShowOnlyFaulty(showOnlyFaulty: Boolean) {
        _uiState.update { it.copy(showOnlyFaulty = showOnlyFaulty) }
    }

    fun onToggle(
        toggle: Boolean
    ) {
        _uiState.update { currentState ->

            val updatedPcList = currentState.pcList.map {
                if (it.id == currentState.selectedPcId) {
                    it.copy(
                        ok = toggle
                    )
                } else {
                    it
                }
            }

            currentState.copy(
                pcList = updatedPcList
            )
        }
    }



}
