package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.EditedElementState

import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged

import javax.inject.Inject
import kotlin.reflect.KClass
import kotlin.reflect.safeCast
import kotlin.time.Duration.Companion.milliseconds

/** The edition of the action being edited, shared by the configuration dialogs of each action type. */
@OptIn(FlowPreview::class)
class EditActionUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
) {

    val editedActionState: Flow<EditedElementState<Action>> =
        editionRepository.editionState.editedActionState

    /** Tells if the user is currently editing an action. If that's not the case, the dialog should be closed. */
    val isEditingAction: Flow<Boolean> = editionRepository.isEditingAction
        .distinctUntilChanged()
        .debounce(1000.milliseconds)

    /** @return the action currently edited, null if there is none. */
    fun getEditedAction(): Action? =
        editionRepository.editionState.getEditedAction<Action>()

    /** Replace the edited action with the result of [closure]. Ignored if the edited action isn't a [type]. */
    fun <T : Action> updateEditedAction(type: KClass<T>, closure: (oldValue: T) -> T) {
        val action = type.safeCast(editionRepository.editionState.getEditedAction<Action>()) ?: return
        editionRepository.updateEditedAction(closure(action))
    }

    fun setName(name: String) {
        updateEditedAction(Action::class) { action -> action.copyBase(name = name) }
    }

    /** Add the edited action to the edited event, or update it if it is already in it. Ends the edition. */
    fun saveEditedAction() {
        editionRepository.upsertEditedAction()
    }

    /** Remove the edited action from the edited event. Ends the edition. */
    fun deleteEditedAction() {
        editionRepository.deleteEditedAction()
    }

    /** Drop all changes made to the edited action. Ends the edition. */
    fun discardEditedAction() {
        editionRepository.stopActionEdition()
    }
}

/** Replace the edited action with the result of [closure]. Ignored if the edited action isn't a [T]. */
inline fun <reified T : Action> EditActionUseCase.updateEditedAction(
    noinline closure: (oldValue: T) -> T,
): Unit = updateEditedAction(T::class, closure)
