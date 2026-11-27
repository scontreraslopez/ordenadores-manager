package net.iessochoa.sergiocontreras.ordenadoresmanager.data

import net.iessochoa.sergiocontreras.ordenadoresmanager.model.ComponentType
import net.iessochoa.sergiocontreras.ordenadoresmanager.model.Pc

/**
 * Fuente de datos de los PCs del aula.
 *
 * Es un `object` (singleton): existe una única instancia en toda la app, así que
 * se usa directamente con `PcRepository.getPcs()` sin crear objetos.
 *
 * Los datos están escritos "a mano" en memoria (datos de prueba). Más adelante
 * podrían venir de una base de datos o de una API sin que la UI tenga que cambiar.
 */
object PcRepository {

    /** Lista fija de PCs de ejemplo. Es privada: solo se accede mediante las funciones públicas. */
    private val pcs = listOf(
        Pc(1, name = "PC1", ComponentType.TOWER, ok = true),
        Pc(2, name = "PC2", ComponentType.KEYBOARD, ok = false),
        Pc(3, name = "PC3", ComponentType.SCREEN, ok = true),
        Pc(4, name = "PC4", ComponentType.TOWER, ok = false),
        Pc(5, name = "PC5", ComponentType.SCREEN, ok = false),
        Pc(6, name = "PC6", ComponentType.MOUSE, ok = true),
        Pc(7, name = "PC7", ComponentType.MOUSE, ok = false),
        Pc(8, name = "PC8", ComponentType.KEYBOARD, ok = true)
    )

    /**
     * PC "de error" que se devuelve cuando no se encuentra el id buscado.
     *
     * Se usa en lugar de `null` para que quien llame a [getPc] no tenga que
     * gestionar tipos anulables (`Pc?`). Se reconoce porque su `id` es `-1`
     * y su nombre es `"ERROR"`. El `componentType` es irrelevante; `ok = true`
     * para que nunca aparezca como averiado.
     *
     * Es pública para poder comprobar si una búsqueda ha fallado sin usar el
     * "número mágico" `-1`:
     *
     * ```
     * val pc = PcRepository.getPc(id)
     * if (pc == PcRepository.ERROR_PC) {
     *     // No existe ningún PC con ese id
     * }
     * ```
     */
    val ERROR_PC = Pc(
        id = -1,
        name = "ERROR",
        componentType = ComponentType.TOWER,
        ok = true
    )

    /**
     * Devuelve todos los PCs.
     *
     * @return la lista completa de [Pc].
     */
    fun getPcs(): List<Pc> = pcs

    /**
     * Busca un PC por su identificador.
     *
     * Nunca devuelve `null`: si no existe ningún PC con ese [id], devuelve
     * un PC de error con `id = -1` (ver [ERROR_PC]).
     *
     * ```
     * val pc = PcRepository.getPc(4)       // PC4, torre averiada
     * val missing = PcRepository.getPc(99) // id = -1, nombre "ERROR"
     * ```
     *
     * @param id identificador del PC a buscar.
     * @return el [Pc] con ese id, o [ERROR_PC] si no se encuentra.
     */
    fun getPc(id: Int): Pc {
        return pcs.find { it.id == id } ?: ERROR_PC
    }

}
