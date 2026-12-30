package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.events

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase.GetLastReportScenarioUseCase
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.DebugReportTimelineFilter

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

import javax.inject.Inject

/** ViewModel for the [FilteredEventsSelectorScreen]. */
@OverlayViewModel
class FilteredEventsSelectorViewModel @Inject constructor(
    destination: OverlayDestination,
    getLastReportScenario: GetLastReportScenarioUseCase,
) : ViewModel() {

    private val args = destination as FilteredEventsSelectorDestination

    /** Contains the ids of the events to be filtered. Basically the inverse of the checkbox state. */
    private val filteredIds: MutableStateFlow<Set<Long>> = MutableStateFlow(args.eventsFilter.filteredIds)

    /** The events of the scenario referenced by the last debug report. Null if not found or no reports. */
    private val allEvents: Flow<List<Event>?> = getLastReportScenario.events()

    /** Null while the events are loading. */
    val uiState: StateFlow<FilteredEventsSelectorUiState?> = combine(allEvents, filteredIds, ::toUiState)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun setFilteredState(eventId: Long, state: Boolean) {
        filteredIds.update { ids -> if (state) ids - eventId else ids + eventId }
    }

    fun getFilter(): DebugReportTimelineFilter.Events =
        args.eventsFilter.copy(filteredIds = filteredIds.value)

    private fun toUiState(events: List<Event>?, ids: Set<Long>): FilteredEventsSelectorUiState =
        FilteredEventsSelectorUiState(
            items = events?.map { event ->
                FilteredEventsSelectorItem(
                    eventId = event.id.databaseId,
                    eventName = event.name,
                    eventState = !ids.contains(event.id.databaseId),
                )
            } ?: emptyList(),
        )
}
