package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.more

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@OverlayViewModel
class MoreViewModel @Inject constructor(
    @ApplicationContext context: Context,
    editionRepository: EditionRepository,
    private val debuggingRepository: DebuggingRepository,
) : ViewModel() {

    /** Null until read from the repository. */
    private val isDebugViewEnabled = MutableStateFlow<Boolean?>(null)
    /** Null until read from the repository. */
    private val isDebugReportEnabled = MutableStateFlow<Boolean?>(null)

    private val countersDescription: Flow<String> = editionRepository.editionState.allEditedCountersFlow
        .map { counters ->
            if (counters.isEmpty()) context.getString(R.string.field_counters_desc_empty)
            else context.resources.getQuantityString(R.plurals.field_counters_desc, counters.size, counters.size)
        }

    /** Null while loading. */
    val uiState: StateFlow<MoreUiState?> = combine(
        countersDescription,
        isDebugViewEnabled,
        isDebugReportEnabled,
        debuggingRepository.isDebugReportAvailable,
    ) { description, debugViewEnabled, debugReportEnabled, debugReportAvailable ->
        if (debugViewEnabled == null || debugReportEnabled == null) return@combine null

        MoreUiState(
            countersDescription = description,
            isDebugViewEnabled = debugViewEnabled,
            isDebugReportEnabled = debugReportEnabled,
            isDebugReportAvailable = debugReportAvailable && debugReportEnabled,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    init {
        viewModelScope.launch {
            isDebugViewEnabled.value = debuggingRepository.isDebugViewEnabled()
            isDebugReportEnabled.value = debuggingRepository.isDebugReportEnabled()
        }
    }

    fun toggleIsDebugViewEnabled() {
        isDebugViewEnabled.update { isEnabled -> isEnabled?.not() }
    }

    fun toggleIsDebugReportEnabled() {
        isDebugReportEnabled.update { isEnabled -> isEnabled?.not() }
    }

    fun saveConfig() {
        val debugView = isDebugViewEnabled.value ?: return
        val debugReport = isDebugReportEnabled.value ?: return

        debuggingRepository.setDebuggingConfig(debugView, debugReport)
    }
}
