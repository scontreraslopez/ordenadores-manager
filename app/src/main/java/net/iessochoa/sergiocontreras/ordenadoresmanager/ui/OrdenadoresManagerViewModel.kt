package net.iessochoa.sergiocontreras.ordenadoresmanager.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository


class OrdenadoresManagerViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(OrdenadoresManagerUiState(
        pcs = PcRepository.getPcs()
    ))

    val uiState: StateFlow<OrdenadoresManagerUiState> = _uiState.asStateFlow()

    fun onPcClick(pcId: Int) {
        _uiState.update { currentState ->
            currentState.copy(selectedId = pcId)
        }
    }

    fun onToggleOk() {
        _uiState.update { currentState ->
            val updatedPcs = currentState.pcs.map {
                if (it.id == currentState.selectedId) it.copy(ok = !it.ok) else it
            }
            currentState.copy(pcs = updatedPcs)
        }
    }

    fun onShowOnlyFaultyChange(showOnlyFaulty: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(showOnlyFaulty = showOnlyFaulty)
        }
    }
}
