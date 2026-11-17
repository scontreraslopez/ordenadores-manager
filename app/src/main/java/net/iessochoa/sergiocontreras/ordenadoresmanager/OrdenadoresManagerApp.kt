package net.iessochoa.sergiocontreras.ordenadoresmanager

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import net.iessochoa.sergiocontreras.ordenadoresmanager.data.PcRepository
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.screens.PcListScreen
import net.iessochoa.sergiocontreras.ordenadoresmanager.ui.theme.OrdenadoresManagerTheme

/**
 * Project: OrdenadoresManager
 * From: net.iessochoa.sergiocontreras.ordenadoresmanager
 * Created by: Contr
 * On: 17/11/2026
 * Creado en Settings -> Editor -> File and Code Templates
 */

@Composable
fun OrdenadoresManagerApp() {
    OrdenadoresManagerTheme {
        val pcs = remember { PcRepository.getPcs() }
        var showOnlyFaulty by remember { mutableStateOf(false) }
        val visiblePcs = if (showOnlyFaulty) {
            pcs.filter { !it.isOk }
        } else {
            pcs
        }

        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            PcListScreen(
                pcs = visiblePcs,
                showOnlyFaulty = showOnlyFaulty,
                onShowOnlyFaultyChange = { showOnlyFaulty = it },
                onPcClick = { },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
