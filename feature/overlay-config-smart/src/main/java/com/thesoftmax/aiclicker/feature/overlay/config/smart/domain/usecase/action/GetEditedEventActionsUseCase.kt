package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

import javax.inject.Inject

/** The actions of the edited event, with their items for the UI. Empty when no event is edited. */
class GetEditedEventActionsUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
    private val getActionUiItem: GetActionUiItemUseCase,
) {

    operator fun invoke(): Flow<EditedEventActions> = combine(
        editionRepository.editionState.editedEventState,
        editionRepository.editionState.editedEventActionsState,
    ) { eventState, actionsState ->
        val actions = actionsState.value.orEmpty()
        EditedEventActions(
            actions = actions,
            items = actions.mapIndexed { index, action ->
                getActionUiItem(
                    action = action,
                    parent = eventState.value,
                    isInError = !actionsState.itemValidity.getOrElse(index) { true },
                )
            },
        )
    }
}

/** @param items the UI items of [actions], in the same order. */
data class EditedEventActions(
    val actions: List<Action>,
    val items: List<ActionUiItem>,
)
