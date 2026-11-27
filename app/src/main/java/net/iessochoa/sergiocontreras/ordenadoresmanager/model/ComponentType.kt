package net.iessochoa.sergiocontreras.ordenadoresmanager.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import net.iessochoa.sergiocontreras.ordenadoresmanager.R

enum class ComponentType(
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int
) {
    TOWER(R.string.component_tower, R.drawable.component_tower),
    SCREEN(R.string.component_screen, R.drawable.component_screen),
    KEYBOARD(R.string.component_keyboard, R.drawable.component_keyboard),
    MOUSE(R.string.component_mouse, R.drawable.component_mouse)
}
