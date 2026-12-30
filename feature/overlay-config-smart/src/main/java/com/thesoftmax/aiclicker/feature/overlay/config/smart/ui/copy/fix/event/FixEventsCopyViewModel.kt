package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.event

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.event.toUiEvent
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.unreachable.IsEventRelatedToUnreachableItemUseCase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

import javax.inject.Inject

/**
 * View model for the [FixEventsCopyScreen].
 * The events are copied into the edited scenario, so its edition state is used as reference.
 */
@OverlayViewModel
class FixEventsCopyViewModel @Inject constructor(
    destination: OverlayDestination,
    private val editionRepository: EditionRepository,
    private val isEventRelatedToUnreachableItemUseCase: IsEventRelatedToUnreachableItemUseCase,
) : ViewModel() {

    private val args = destination as FixEventsCopyDestination

    private val eventsToCopy: MutableStateFlow<List<Event>> = MutableStateFlow(args.eventsToCopy)

    val uiState: StateFlow<FixEventsCopyUiState?> = eventsToCopy
        .map { events -> events.toUiState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)


    fun updateEvent(newEvent: Event) {
        eventsToCopy.update { old ->
            old.map { event -> if (event.id == newEvent.id) newEvent else event }
        }
    }

    fun getFixedEventsToCopy(): List<Event> =
        eventsToCopy.value

    /** @return the events of the scenario once the copy is saved. */
    fun getResultingEventList(): List<Event> =
        eventsToCopy.value.toResultingEventList()

    private fun List<Event>.toResultingEventList(): List<Event> =
        this + editionRepository.editionState.getAllEditedEvents()

    private fun List<Event>.toUiState(): FixEventsCopyUiState {
        val resultingEvents = toResultingEventList()

        val items = map { event ->
            FixEventCopyItem(
                uiEvent = event.toUiEvent(inError = false),
                isValidForCopy = event.isComplete() && !isEventRelatedToUnreachableItemUseCase(event, resultingEvents),
            )
        }

        return FixEventsCopyUiState(
            items = items,
            canBeCopied = items.all { item -> item.isValidForCopy },
        )
    }
}
