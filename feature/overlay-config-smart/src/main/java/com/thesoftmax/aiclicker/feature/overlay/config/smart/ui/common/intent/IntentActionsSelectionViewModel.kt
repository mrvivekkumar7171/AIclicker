package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.intent

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApi
import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApiRepository
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [IntentActionsSelectionScreen]. */
@OverlayViewModel
class IntentActionsSelectionViewModel @Inject constructor(
    destination: OverlayDestination,
    intentApiRepository: AndroidIntentApiRepository,
) : ViewModel() {

    private val args = destination as IntentActionsSelectionDestination

    private val androidActions: List<AndroidIntentApi<String>> =
        intentApiRepository.getStartActivityIntentActions().sortedBy { action -> action.displayName }

    private val selectedAction: MutableStateFlow<String?> = MutableStateFlow(args.currentAction?.trim())

    val uiState: StateFlow<IntentActionsSelectionUiState?> = selectedAction
        .map { selection -> toUiState(selection) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /** @return the selected action, or an empty string if there is none. */
    fun getSelectedAction(): String =
        selectedAction.value ?: ""

    fun setActionState(action: String, isSelected: Boolean) {
        selectedAction.value = if (isSelected) action else null
    }

    private fun toUiState(selection: String?): IntentActionsSelectionUiState =
        IntentActionsSelectionUiState(
            items = androidActions.map { action ->
                IntentActionUiItem(
                    value = action.value,
                    name = action.displayName,
                    helpUri = action.helpUri,
                    isSelected = action.value == selection,
                )
            }
        )
}
