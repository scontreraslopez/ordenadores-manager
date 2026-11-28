package net.iessochoa.sergiocontreras.ordenadoresmanager

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.ordenadoresmanager.navigation.DetailScreenKey
import net.iessochoa.sergiocontreras.ordenadoresmanager.navigation.HomeScreenKey
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.OrdenadoresManagerViewModel
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.components.BackButton
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens.PcDetailScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens.PcListScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdenadoresManagerApp(
    viewModel: OrdenadoresManagerViewModel = viewModel()
) {
    OrdenadoresManagerTheme {

        val backStack = rememberNavBackStack(HomeScreenKey)

        val onPcClick: (Int) -> Unit = { pcId ->
            viewModel.onPcClick(pcId)
            backStack.add(DetailScreenKey)
        }

        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        val pcs = uiState.pcs

        val showOnlyFaulty = uiState.showOnlyFaulty


        val visiblePcs = if (showOnlyFaulty) {
            pcs.filter { !it.ok }
        } else {
            pcs
        }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(titleFor(backStack.last()))) },
                    navigationIcon = {
                        if (backStack.size > 1) { // Arriba nunca saca de la app
                            BackButton(onClick = { backStack.removeLastOrNull() })
                        }
                    }
                )

            }
        ) { innerPadding ->

            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<HomeScreenKey> {
                        PcListScreen(
                            pcs = visiblePcs,
                            showOnlyFaulty = showOnlyFaulty,
                            onShowOnlyFaultyChange = viewModel::onShowOnlyFaultyChange,
                            onPcClick = onPcClick
                        )
                    }
                    entry<DetailScreenKey> {
                        PcDetailScreen(
                            pc = uiState.selectedPc,
                            onToggleOk = viewModel::onToggleOk
                        )
                    }

                }
            )

        }
    }
}



/** Título de la TopAppBar según la pantalla que está arriba del back stack. */
@StringRes
private fun titleFor(key: Any): Int = when (key) {
    HomeScreenKey -> R.string.title_pcs
    DetailScreenKey -> R.string.title_pc_detail
    else -> R.string.app_name
}
