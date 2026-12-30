package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.selection

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toNaturalDisplayString

import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** ViewModel for the [CounterSelectionDialog]. */
@OverlayViewModel
class CounterSelectionViewModel @Inject constructor(
    @param:ApplicationContext private val context: Context,
    editionRepository: EditionRepository,
) : ViewModel() {

    /** Null while loading. */
    val uiState: StateFlow<CounterSelectionUiState?> = editionRepository.editionState.allEditedCountersFlow
        .map { counters ->
            CounterSelectionUiState(
                counters = counters
                    .sortedBy { it.counterName }
                    .map { it.toUiItem(context) },
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}

private fun Counter.toUiItem(context: Context): CounterSelectionUiItem =
    CounterSelectionUiItem(
        counterName = counterName,
        counterStartingValueDesc = context.getString(
            R.string.field_counter_selection_desc,
            defaultValue.toNaturalDisplayString(maxFractionDigits = 2),
        ),
    )
