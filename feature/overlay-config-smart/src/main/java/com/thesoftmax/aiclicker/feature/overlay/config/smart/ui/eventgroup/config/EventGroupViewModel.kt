package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.eventgroup.config

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.EditedElementState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [EventGroupScreen]. The event group edition must be started before creating it. */
@OverlayViewModel
class EventGroupViewModel @Inject constructor(
    private val editionRepository: EditionRepository,
) : ViewModel() {

    private val editedGroupHasChanged: StateFlow<Boolean> = editionRepository.editionState.editedEventGroupState
        .map { it.hasChanged }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    /** Tells if the user is currently editing an event group. If that's not the case, dialog should be closed. */
    val isEditingEventGroup: Flow<Boolean> = editionRepository.isEditingEventGroup

    /** Null while loading. */
    val uiState: StateFlow<EventGroupUiState?> = editionRepository.editionState.editedEventGroupState
        .map { it.toUiState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun hasUnsavedModifications(): Boolean =
        editedGroupHasChanged.value

    fun getGroupEventCount(): Int =
        editionRepository.editionState.getEditedEventGroup()?.events?.size ?: 0

    /** Tells if deleting the edited group will also delete actions of other groups referencing its events. */
    fun isGroupHaveRelatedActions(): Boolean =
        editionRepository.editionState.isEditedEventGroupReferencedByAction()

    fun setName(name: String) {
        updateEditedGroup { oldValue -> oldValue.copy(name = name) }
    }

    fun toggleEnabledOnStart() {
        updateEditedGroup { oldValue -> oldValue.copy(enabledOnStart = !oldValue.enabledOnStart) }
    }

    /** Add the edited group to the scenario, or update it if it is already in it. Ends the group edition. */
    fun saveGroup() {
        editionRepository.upsertEditedEventGroup()
    }

    /** Remove the edited group and its events from the scenario. Ends the group edition. */
    fun deleteGroup() {
        editionRepository.deleteEditedEventGroup()
    }

    /** Drop all changes made to the edited group. Ends the group edition. */
    fun discardGroup() {
        editionRepository.stopEventGroupEdition()
    }

    private fun updateEditedGroup(closure: (oldValue: EventGroup) -> EventGroup) {
        editionRepository.editionState.getEditedEventGroup()?.let { group ->
            editionRepository.updateEditedEventGroup(closure(group))
        }
    }

    private fun EditedElementState<EventGroup>.toUiState(): EventGroupUiState? {
        val group = value ?: return null

        return EventGroupUiState(
            canBeSaved = canBeSaved,
            name = group.name,
            nameError = group.name.isEmpty(),
            enabledOnStart = group.enabledOnStart,
        )
    }
}
