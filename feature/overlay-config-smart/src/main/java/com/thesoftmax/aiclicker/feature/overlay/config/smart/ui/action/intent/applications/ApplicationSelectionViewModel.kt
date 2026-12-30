package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.applications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.intent.GetLauncherApplicationsInfoUseCase

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [ApplicationSelectionDialog]. */
@OverlayViewModel
class ApplicationSelectionViewModel @Inject constructor(
    getLauncherApplicationsInfo: GetLauncherApplicationsInfoUseCase,
) : ViewModel() {

    /** Null while loading. */
    val uiState: StateFlow<ApplicationSelectionUiState?> =
        flow { emit(ApplicationSelectionUiState(applications = getLauncherApplicationsInfo())) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
