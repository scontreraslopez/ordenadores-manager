package net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.ordenadoresmanager.R
import net.iessochoa.sergiocontreras.ordenadoresmanager.model.Pc
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.components.ComponentRow
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

/*
 * TODO (A3 · Estado) Cuando `ComponentRow` sea stateless, esta pantalla tiene que pasarle el
 *  valor y el evento.
 *   1. Actualiza la firma
 *   2. Llama a ComponentRow con los nuevos parámetros
 *   3. Actualiza la preview de abajo con la firma nueva.
 *   4. Si en algún momento necesitas seguir avanzando. Usa lambdas vacíos y arréglalos luego
 */
@Composable
fun PcDetailScreen(
    pc: Pc,
    onToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = pc.name,
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = stringResource(
                if (pc.ok) R.string.pc_status_ok else R.string.pc_status_faulty
            ),
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        ComponentRow(
            componentType = pc.componentType,
            ok = pc.ok,
            onToggle = onToggle
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PcDetailScreenPreview() {
    OrdenadoresManagerTheme {
        PcDetailScreen(
            pc = PcRepository.getPcs().first(),
            onToggle = {},
        )
    }
}
