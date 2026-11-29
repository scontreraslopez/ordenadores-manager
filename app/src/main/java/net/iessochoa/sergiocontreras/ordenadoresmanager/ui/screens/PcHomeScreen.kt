package net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.ordenadoresmanager.R
import net.iessochoa.sergiocontreras.ordenadoresmanager.model.Pc
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.components.PcCard
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

/*
 * DONE (A4 · Estado) Esta pantalla es STATEFUL: guarda el filtro con `remember` y además filtra
 *  ella misma. Por eso el filtro se pierde al rotar (y al volver del detalle).
 *
 *  Conviértela en STATELESS (state hoisting):
 *   1. Borra el `var showOnlyFaulty by remember { ... }`.
 *   2. Añade a la firma estos dos parámetros:
 *          showOnlyFaulty: Boolean,                  // el valor
 *          onShowOnlyFaultyChange: (Boolean) -> Unit, // el evento, con el valor nuevo
 *   3. En el FilterChip llama a `onShowOnlyFaultyChange(!showOnlyFaulty)`.
 *   4. Quita el filtrado de aquí (visiblePcs): la pantalla pinta los `pcs` que le llegan, tal cual.
 *   5. Actualiza la preview de abajo con la firma nueva.
 *   6. Arregla OrdenadoresManagerApp ya no compila: ahora es él quien tiene que dar el valor y el evento.
 */
@Composable
fun PcHomeScreen(
    pcs: List<Pc>,
    onPcClick: (Int) -> Unit,
    showOnlyFaulty: Boolean,
    onShowOnlyFaultyChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {

    // var showOnlyFaulty by remember { mutableStateOf(false) }
    /*
    val visiblePcs = if (showOnlyFaulty) {
        pcs.filter { !it.ok }
    } else {
        pcs
    }
    */

    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        FilterChip(
            selected = showOnlyFaulty,
            onClick = { onShowOnlyFaultyChange(!showOnlyFaulty) },
            label = { Text(text = stringResource(R.string.filter_only_faulty)) },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .align(Alignment.Start)
        )
        // Esto debería ser una LazyColumn pero por simplificarlo
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp),

        ) {
            pcs.forEach { pc ->
                PcCard(
                    pc = pc,
                    onClick = { onPcClick(pc.id) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PcHomeScreenPreview() {
    OrdenadoresManagerTheme {
        PcHomeScreen(
            pcs = PcRepository.getPcs(),
            showOnlyFaulty = false,
            onShowOnlyFaultyChange = {},
            onPcClick = {}
        )
    }
}
