package net.iessochoa.sergiocontreras.ordenadoresmanager.ui

import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository
import net.iessochoa.sergiocontreras.ordenadoresmanager.model.Pc

data class OrdenadoresManagerUiState(
    val pcs: List<Pc> = emptyList(),
    val selectedId: Int = -1,
    val showOnlyFaulty: Boolean = false
) {
    /**
     * El PC seleccionado se **calcula** a partir de [selectedId] y [pcs].
     * Así solo hay una copia de cada PC (la de la lista) y nunca se desincroniza.
     */
    val selectedPc: Pc
        get() = pcs.find { it.id == selectedId } ?: PcRepository.ERROR_PC
}
