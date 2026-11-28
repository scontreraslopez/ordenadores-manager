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

@Composable
fun PcListScreen(
    pcs: List<Pc>,
    showOnlyFaulty: Boolean,
    onShowOnlyFaultyChange: (Boolean) -> Unit,
    onPcClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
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
fun PcListScreenPreview() {
    OrdenadoresManagerTheme {
        PcListScreen(
            pcs = PcRepository.getPcs(),
            showOnlyFaulty = true,
            onShowOnlyFaultyChange = {},
            onPcClick = {}
        )
    }
}
