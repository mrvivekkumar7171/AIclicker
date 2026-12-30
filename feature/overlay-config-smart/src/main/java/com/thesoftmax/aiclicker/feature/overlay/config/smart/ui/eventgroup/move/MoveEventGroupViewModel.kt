package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.eventgroup.move

import android.content.Context

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events.UiEventGroup
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events.toUiEventGroup

import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [MoveEventGroupDialog]. */
@OverlayViewModel
class MoveEventGroupViewModel @Inject constructor(
    @param:ApplicationContext private val context: Context,
    destination: OverlayDestination,
    private val editionRepository: EditionRepository,
) : ViewModel() {

    private val args = destination as MoveEventGroupDestination

    /** Null while loading. */
    val uiState: StateFlow<MoveEventGroupUiState?> = editionRepository.editionState.allEditedEventGroupsFlow
        .map { groups ->
            MoveEventGroupUiState(
                groups = groups
                    .filter { group -> group.id != args.sourceGroupId }
                    .map { group -> group.toUiEventGroup() },
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /** Start the edition of a new event group, before displaying its configuration. */
    fun startNewEventGroupEdition() {
        editionRepository.startEventGroupEdition(
            editionRepository.editedItemsBuilder.createNewEventGroup(context)
        )
    }

    /** Move the events of the destination to the end of [group]. */
    fun moveEventsTo(group: UiEventGroup) {
        editionRepository.moveEventsToGroup(args.eventIds, group.group.id)
    }
}
