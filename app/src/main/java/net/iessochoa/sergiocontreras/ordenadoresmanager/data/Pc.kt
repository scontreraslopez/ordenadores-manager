package net.iessochoa.sergiocontreras.ordenadoresmanager.data

/**
 * Un PC del aula. Siempre tiene los 4 componentes (uno de cada [ComponentType]).
 * El PC solo está bien si todos sus componentes están bien.
 */
data class Pc(
    val id: Int,
    val name: String,
    val components: List<PcComponent>
) {
    init {
        require(components.map { it.type }.toSet() == ComponentType.entries.toSet()) {
            "$name debe tener exactamente un componente de cada tipo"
        }
    }

    val okCount: Int
        get() = components.count { it.ok }

    val isOk: Boolean
        get() = components.all { it.ok }
}
