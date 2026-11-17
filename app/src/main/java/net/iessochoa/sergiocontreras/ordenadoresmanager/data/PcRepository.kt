package net.iessochoa.sergiocontreras.ordenadoresmanager.data

/**
 * Datos de ejemplo escritos a mano: ocho PCs de un aula.
 * Cada parámetro indica si el componente está OK (true) o averiado (false).
 */
object PcRepository {

    fun getPcs(): List<Pc> = listOf(
        pc(id = 1, towerOk = true, screenOk = true, keyboardOk = true, mouseOk = true),
        pc(id = 2, towerOk = true, screenOk = true, keyboardOk = false, mouseOk = true),
        pc(id = 3, towerOk = true, screenOk = true, keyboardOk = true, mouseOk = true),
        pc(id = 4, towerOk = false, screenOk = true, keyboardOk = true, mouseOk = true),
        pc(id = 5, towerOk = true, screenOk = false, keyboardOk = true, mouseOk = false),
        pc(id = 6, towerOk = true, screenOk = true, keyboardOk = true, mouseOk = true),
        pc(id = 7, towerOk = true, screenOk = true, keyboardOk = true, mouseOk = false),
        pc(id = 8, towerOk = true, screenOk = true, keyboardOk = true, mouseOk = true)
    )

    private fun pc(
        id: Int,
        towerOk: Boolean,
        screenOk: Boolean,
        keyboardOk: Boolean,
        mouseOk: Boolean
    ) = Pc(
        id = id,
        name = "PC$id",
        components = listOf(
            PcComponent(type = ComponentType.TOWER, ok = towerOk),
            PcComponent(type = ComponentType.SCREEN, ok = screenOk),
            PcComponent(type = ComponentType.KEYBOARD, ok = keyboardOk),
            PcComponent(type = ComponentType.MOUSE, ok = mouseOk)
        )
    )
}
