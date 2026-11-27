package net.iessochoa.sergiocontreras.ordenadoresmanager.model

/**
 * Un PC del aula y **un** componente suyo que se está revisando.
 *
 * @property id identificador único del PC. Sirve para buscarlo con
 * `PcRepository.getPc(id)`.
 * @property name nombre del PC en el aula (por ejemplo, `"PC3"`).
 * @property componentType qué componente se revisa (ver [ComponentType]).
 * @property ok `true` si el componente funciona, `false` si está averiado.
 */
data class Pc(
    val id: Int,
    val name: String,
    val componentType: ComponentType,
    val ok: Boolean
)
