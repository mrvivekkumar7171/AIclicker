package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.system

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.action.SystemAction
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.EditedElementState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.EditActionUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.updateEditedAction

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [SystemActionScreen]. The action edition must be started before creating it. */
@OverlayViewModel
class SystemActionViewModel @Inject constructor(
    private val editAction: EditActionUseCase,
) : ViewModel() {

    private val editedActionHasChanged: StateFlow<Boolean> = editAction.editedActionState
        .map { it.hasChanged }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    /** Tells if the user is currently editing an action. If that's not the case, dialog should be closed. */
    val isEditingAction: Flow<Boolean> = editAction.isEditingAction

    /** Null while loading. */
    val uiState: StateFlow<SystemActionUiState?> = editAction.editedActionState
        .map { state -> state.toUiState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun hasUnsavedModifications(): Boolean =
        editedActionHasChanged.value

    fun setName(name: String) {
        editAction.setName(name)
    }

    fun setType(typeItem: SystemActionTypeItem) {
        editAction.updateEditedAction<SystemAction> { oldValue -> oldValue.copy(type = typeItem.toSystemActionType()) }
    }

    /** Add the edited action to the event, or update it if it is already in it. Ends the action edition. */
    fun saveAction() {
        editAction.saveEditedAction()
    }

    /** Remove the edited action from the event. Ends the action edition. */
    fun deleteAction() {
        editAction.deleteEditedAction()
    }

    /** Drop all changes made to the edited action. Ends the action edition. */
    fun discardAction() {
        editAction.discardEditedAction()
    }

    private fun EditedElementState<Action>.toUiState(): SystemActionUiState? {
        val action = value as? SystemAction ?: return null

        return SystemActionUiState(
            canBeSaved = canBeSaved,
            name = action.name ?: "",
            nameError = action.name.isNullOrEmpty(),
            type = action.type.toTypeItem(),
        )
    }
}
