package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.legacy

import android.content.Context

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.availability.IsActionCopyAvailableUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.selection.ActionType
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.CreateNewActionUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.GetEditedEventActionsUseCase

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [SmartActionsLegacyScreen]. The event edition must be started before creating it. */
@OverlayViewModel
class SmartActionsLegacyViewModel @Inject constructor(
    isActionCopyAvailableUseCase: IsActionCopyAvailableUseCase,
    getEditedEventActions: GetEditedEventActionsUseCase,
    private val editionRepository: EditionRepository,
    private val createNewActionUseCase: CreateNewActionUseCase,
) : ViewModel() {

    /** Null while loading. */
    val uiState: StateFlow<SmartActionsLegacyUiState?> = combine(
        getEditedEventActions(),
        isActionCopyAvailableUseCase(),
    ) { editedActions, isCopyAvailable ->
        SmartActionsLegacyUiState(
            actions = editedActions.items,
            isCopyVisible = isCopyAvailable,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /**
     * Create a new action with the default values from configuration.
     *
     * @param context the Android Context, for the default action name.
     * @param type the type of action to create.
     */
    fun createNewAction(context: Context, type: ActionType): Action =
        createNewActionUseCase(context, type)

    /** @return the action of the edited event with this [id], null if it doesn't exist. */
    fun getAction(id: Identifier): Action? =
        editionRepository.editionState.getEditedEventActions<Action>()?.find { it.id == id }

    /** Start the edition of [action], before pushing its configuration dialog. */
    fun startActionEdition(action: Action) {
        editionRepository.startActionEdition(action)
    }

    /**
     * Update the execution order of the actions of the edited event.
     *
     * @param orderedItems all the actions items, in their new order. Ignored if they don't match the edited actions,
     * as they may have changed during the reordering.
     */
    fun updateActionsOrder(orderedItems: List<ActionUiItem>) {
        val actionsById = editionRepository.editionState.getEditedEventActions<Action>()
            ?.associateBy { it.id }
            ?: return

        val orderedIds = orderedItems.map { it.id }
        if (orderedIds.size != actionsById.size || orderedIds.toSet() != actionsById.keys) return

        editionRepository.updateActionsOrder(orderedIds.map(actionsById::getValue))
    }
}
