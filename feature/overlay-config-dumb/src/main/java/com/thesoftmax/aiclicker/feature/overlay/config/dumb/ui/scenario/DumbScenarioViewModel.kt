package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.scenario

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.DumbEditionRepository

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** View model for the [DumbScenarioScreen]. */
@OverlayViewModel
internal class DumbScenarioViewModel @Inject constructor(
    dumbEditionRepository: DumbEditionRepository,
) : ViewModel() {

    val uiState: StateFlow<DumbScenarioDialogUiState> = dumbEditionRepository.editedDumbScenario
        .map { scenario -> scenario.toUiState() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            DumbScenarioDialogUiState(pagesInError = emptySet(), canBeSaved = false),
        )
}

private fun DumbScenario?.toUiState(): DumbScenarioDialogUiState =
    DumbScenarioDialogUiState(
        pagesInError = buildSet {
            if (this@toUiState == null || name.isEmpty()) add(DumbScenarioPage.CONFIG)
            if (this@toUiState == null || dumbActions.isEmpty() || !dumbActions.all { it.isValid() })
                add(DumbScenarioPage.ACTIONS)
        },
        canBeSaved = this?.isValid() == true,
    )
