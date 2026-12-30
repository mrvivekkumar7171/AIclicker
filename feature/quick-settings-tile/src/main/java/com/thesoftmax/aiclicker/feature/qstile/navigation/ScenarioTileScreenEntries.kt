package com.thesoftmax.aiclicker.feature.qstile.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.dialog

import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.SheetDialogContainer
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.SheetDialogProperties
import com.thesoftmax.aiclicker.core.common.navigation.ScenarioTileRoute
import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.feature.qstile.ui.binding.ScenarioTileScreen
import com.thesoftmax.aiclicker.feature.qstile.ui.binding.ScenarioTileViewModel

import kotlinx.coroutines.flow.map

import javax.inject.Inject

/** The sheet binding a scenario to a Quick Settings tile slot, entered with [ScenarioTileRoute]. */
internal class ScenarioTileScreenEntries @Inject constructor() : ScreenEntries {

    override fun NavGraphBuilder.register(navController: NavController) {
        dialog<ScenarioTileRoute>(dialogProperties = SheetDialogProperties) {
            val viewModel: ScenarioTileViewModel = hiltViewModel()
            val isLoaded by remember { viewModel.uiState.map { it != null } }.collectAsStateWithLifecycle(false)

            // The sheet slides in from its height when composed: it must wait for its content to be loaded
            if (!isLoaded) return@dialog
            SheetDialogContainer {
                ScenarioTileScreen(
                    onDismiss = { navController.popBackStack<ScenarioTileRoute>(inclusive = true) },
                    viewModel = viewModel,
                )
            }
        }
    }
}
