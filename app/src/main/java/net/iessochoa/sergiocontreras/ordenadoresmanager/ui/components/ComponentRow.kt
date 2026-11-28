package net.iessochoa.sergiocontreras.ordenadoresmanager.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.ordenadoresmanager.R
import net.iessochoa.sergiocontreras.ordenadoresmanager.model.ComponentType
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

/*
 * TODO (A2 · Estado) Este componente es STATEFUL: guarda su propio `ok` con `remember`.
 *  Por eso la fila cambia entre OK y X, pero el cambio no sale de aquí (en la lista el PC
 *  sigue igual) y se pierde al rotar.
 *
 *  Conviértelo en STATELESS (state hoisting):
 *
 *   1. Borra el `var ok by remember { ... }`.
 *   2. Cambia el parámetro `initialOk` por estos dos:
 *          - un parámetro (p.ej ok) para el valor
 *          - un parámetro (por ejemplo onToggle) para el evento
 *   3. En `toggleable`, en lugar de cambiar `ok`, llama al evento de la firma.
 *   4. Actualiza la preview de abajo con la firma nueva.
 *
 *   ⚠️ Al cambiar la firma, PcDetailScreen deja de compilar. Es lo esperado: lo arreglas
 *      en A3, que va justo después.
 *
 *  Puedes fijarte en `PcCard`: es un ejemplo de componente que ya es stateless.
 */
@Composable
fun ComponentRow(
    componentType: ComponentType,
    initialOk: Boolean,
    modifier: Modifier = Modifier
) {
    var ok by remember { mutableStateOf(initialOk) }

    val componentName = stringResource(componentType.labelRes)
    val stateDesc = stringResource(
        if (ok) R.string.component_desc_ok else R.string.component_desc_faulty
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .toggleable(
                value = ok,
                role = Role.Checkbox,
                onValueChange = { ok = it }
            )
            .semantics { stateDescription = stateDesc }
            .padding(vertical = 8.dp)
    ) {
        Image(
            painter = painterResource(componentType.iconRes),
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = componentName,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp)
        )
        Text(
            text = stringResource(
                if (ok) R.string.component_state_ok else R.string.component_state_faulty
            ),
            style = MaterialTheme.typography.titleMedium,
            color = if (ok) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.error
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ComponentRowPreview() {
    OrdenadoresManagerTheme {
        ComponentRow(
            componentType = ComponentType.KEYBOARD,
            initialOk = false
        )
    }
}
