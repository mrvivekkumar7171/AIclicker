package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.more.debugview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject


@OverlayViewModel
class DebugViewSettingsViewModel @Inject constructor(
    private val debuggingRepository: DebuggingRepository,
) : ViewModel() {

    /** Null while loading. */
    val uiState: StateFlow<DebugViewSettingsUiState?> =
        combine(
            debuggingRepository.isDebugViewEventStatsShown,
            debuggingRepository.isDebugViewActionsShown,
            debuggingRepository.isDebugViewHeldFingerShown,
        ) { showEventStats, showActions, showHeldFinger ->
            DebugViewSettingsUiState(
                showEventStats = showEventStats,
                showActions = showActions,
                showHeldFinger = showHeldFinger,
            )
        }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun toggleShowEventStats() {
        val current = uiState.value ?: return
        debuggingRepository.setDebugViewEventStatsShown(!current.showEventStats)
    }

    fun toggleShowActions() {
        val current = uiState.value ?: return
        debuggingRepository.setDebugViewActionsShown(!current.showActions)
    }

    fun toggleShowHeldFinger() {
        val current = uiState.value ?: return
        debuggingRepository.setDebugViewHeldFingerShown(!current.showHeldFinger)
    }
}

/**
 * State of the [DebugViewSettingsDialog].
 *
 * @param showEventStats true to show the event fulfilled count and processing duration.
 * @param showActions true to show the actions of the event.
 * @param showHeldFinger true to show the event currently holding a pointer on the screen.
 */
data class DebugViewSettingsUiState(
    val showEventStats: Boolean,
    val showActions: Boolean,
    val showHeldFinger: Boolean,
)
