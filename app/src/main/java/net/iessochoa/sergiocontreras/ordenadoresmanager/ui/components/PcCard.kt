package net.iessochoa.sergiocontreras.ordenadoresmanager.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.ordenadoresmanager.R
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository
import net.iessochoa.sergiocontreras.ordenadoresmanager.model.Pc
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

/*
 * DONE (A1 · Composición) Esta tarjeta funciona (es clicable y ya es STATELESS: recibe el PC
 *  y el evento `onClick`), pero está fatal maquetada: todo sale en una línea, pegado al borde, y
 *  enseña `TOWER` y `true` en lugar de textos para personas.
 *
 *  Tienes que dejarla como se especifica a continuación
 *  (es la tarjeta de la captura 1 del README, apartado 1):
 *
 *      ┌────────────────────────────────┐
 *      │ PC1                            │  ← nombre                · titleMedium
 *      │ Torre · Correcto               │  ← componente · estado   · bodyMedium
 *      └────────────────────────────────┘
 *        16 dp de margen interior en los cuatro lados
 *
 *   Pista: La segunda línea no usa ni el nombre del enum ni el Boolean:
 *       - el texto del componente:  stringResource(pc.componentType.labelRes)
 *       - el texto del estado:      R.string.component_desc_ok si está OK,
 *                                   R.string.component_desc_faulty si no
 *       - finalmente los juntas separados por el ·
 *
 *  NO cambies la firma: la lista ya la usa así. Comprueba el resultado en la preview de abajo.
 *
 */
@Composable
fun PcCard(
    pc: Pc,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    ) {
        val estadoRes = if(pc.ok) R.string.component_desc_ok
            else  R.string.component_desc_faulty

        val componentRes = pc.componentType.labelRes

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = pc.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "${stringResource(componentRes)} · ${stringResource(estadoRes)}",
                style = MaterialTheme.typography.bodyMedium
            )

        }

    }
}

@Preview(showBackground = true)
@Composable
fun PcCardPreview() {
    OrdenadoresManagerTheme {
        PcCard(
            pc = PcRepository.getPcs().first(),
            onClick = {}
        )
    }
}
