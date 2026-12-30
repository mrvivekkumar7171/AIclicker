package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.creation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** ViewModel for the [CounterCreationDialog]. */
@OverlayViewModel
class CounterCreationViewModel @Inject constructor(
    private val editionRepository: EditionRepository,
) : ViewModel() {

    private val name = MutableStateFlow("")
    private val startingValue = MutableStateFlow(DEFAULT_STARTING_VALUE)

    /** Once added, the new counter is in the edited ones: its name would be in error while the dialog closes. */
    private var isCreated = false

    val uiState: StateFlow<CounterCreationUiState> = combine(
        name,
        startingValue,
        editionRepository.editionState.allEditedCountersFlow,
    ) { name, startingValue, counters ->
        toUiState(name, startingValue, isNameUsed = counters.any { it.counterName == name })
    }.filterNot { isCreated }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = toUiState(name.value, startingValue.value, isNameUsed = false),
    )

    fun setName(counterName: String) {
        name.value = counterName
    }

    fun setStartingValue(value: String) {
        startingValue.value = value
    }

    /** @return true if the counter was added to the edited scenario, false if the user input is invalid. */
    fun createCounter(): Boolean {
        val scenarioId = editionRepository.editionState.getScenario()?.id ?: return false
        val counterName = name.value
        val defaultValue = startingValue.value.toDoubleOrNull() ?: return false

        if (counterName.isBlank() || editionRepository.editionState.getCounter(counterName) != null) return false

        isCreated = true
        editionRepository.addNewCounter(
            Counter(
                counterName = counterName,
                defaultValue = defaultValue,
                scenarioId = scenarioId,
            )
        )
        return true
    }

    private fun toUiState(name: String, startingValue: String, isNameUsed: Boolean): CounterCreationUiState =
        CounterCreationUiState(
            name = name,
            nameError = isNameUsed,
            startingValue = startingValue,
            canBeSaved = name.isNotBlank() && !isNameUsed && startingValue.toDoubleOrNull() != null,
        )
}

private const val DEFAULT_STARTING_VALUE = "0"
