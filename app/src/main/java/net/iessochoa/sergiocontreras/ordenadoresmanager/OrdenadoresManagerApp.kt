package net.iessochoa.sergiocontreras.ordenadoresmanager

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository
import net.iessochoa.sergiocontreras.ordenadoresmanager.navigation.DetailScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.navigation.HomeScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.OrdenadoresManagerViewModel
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.components.BackButton
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens.PcDetailScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens.PcHomeScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

/**
 *  Ruta sugerida (no obligatoria): A1 → C1 C2 C3 C4 → B1 B2 → A2 A3 A4 → B3
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdenadoresManagerApp(
    viewModel: OrdenadoresManagerViewModel = viewModel()
) {
    OrdenadoresManagerTheme {

        /*
         * DONE (B3 · MVVM) Conecta el ViewModel. Desde aquí, OrdenadoresManagerApp ya no guarda
         *  estado con `remember` (solo el back stack): ni la lista, ni el filtro que subiste en A4,
         *  ni el id del PC que guardaste en C3. Todo eso lo da el ViewModel.
         *   Algunas pistas:
         *   1. Recibe el ViewModel como parámetro de OrdenadoresManagerApp
         *   2. Lee el estado uiState
         *   3. Lista: el filtrado se queda aquí, pero ahora a partir de `uiState.pcs` y
         *      `uiState.showOnlyFaulty`. El evento del chip va al ViewModel.
         *   4. Al pulsar un PC: avisa al ViewModel (con el id) y después navega al detalle.
         *   5. Detalle: el PC sale del `uiState` y `onToggleOk` va al ViewModel.
         *   6. Borra los `remember` que ya no hacen falta.
         *
         *  Comprueba: con el filtro activo, rota → sigue activo. Marca el componente como OK y
         *  vuelve → en la lista sale "Correcto". Rota estando en el detalle → sigue el mismo PC.
         *
         */

        val uiState by viewModel.uiState.collectAsState()
        val errorPc = PcRepository.ERROR_PC
        val pcs = uiState.pcList
        val selectedPcId = uiState.selectedPcId
        val showOnlyFaulty = uiState.showOnlyFaulty
        val selectedPc = pcs.find { it.id == selectedPcId } ?: errorPc

        val visiblePcs = if(showOnlyFaulty) pcs.filter { !it.ok } else pcs

        /*
         * DONE (C2 · Navegación) Crea el back stack que empiece en la pantalla de la lista
         *  Para ir a otra pantalla se añade su clave (`add`); para volver se quita la última
         *  (`removeLastOrNull`).
         *
         */

        val backStack = rememberNavBackStack(HomeScreen)

        /*
         * DONE (C4 · Navegación) Añade al Scaffold una `topBar` con una `TopAppBar`:
         *  - El título cambia según la pantalla que está arriba del back stack (`backStack.last()`).
         *    Tienes los textos en strings.xml: `title_pcs` y `title_pc_detail`.
         *    En T08, tienes un buen ejemplo con titleFor, aunque también puedes usar un when
         *  - En `navigationIcon` usa el componente `BackButton` (ui/components), pero SOLO cuando
         *    haya algo debajo en el back stack: el botón de arriba nunca debe sacar de la app.
         */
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

            /*
             * DONE (C3 · Navegación) Implementa el NavDisplay. No olvides pasarle a NavDisplay el
             *  `Modifier.padding(innerPadding)`.
             *

             */
            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<HomeScreen> {
                        PcHomeScreen(
                            pcs = visiblePcs,
                            onPcClick = {
                                backStack.add(DetailScreen)
                                viewModel.onPcClick(pcId = it)
                            },
                            showOnlyFaulty = showOnlyFaulty,
                            onShowOnlyFaultyChange = { viewModel.onShowOnlyFaulty(it) }
                        )
                    }
                    entry<DetailScreen> {
                        PcDetailScreen(
                            pc = selectedPc,
                            onToggle = { viewModel.onToggle(it) }
                        )

                    }

                }
            )

        }
    }
}


@StringRes
private fun titleFor(key: Any): Int = when (key) {
     HomeScreen -> R.string.title_pcs
     DetailScreen -> R.string.title_pc_detail
    else -> R.string.app_name
}