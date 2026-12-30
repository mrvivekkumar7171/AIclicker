package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.flags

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
import kotlinx.coroutines.flow.update

import javax.inject.Inject

/** ViewModel for the [FlagsSelectionScreen]. */
@OverlayViewModel
class FlagsSelectionViewModel @Inject constructor(
    destination: OverlayDestination,
    intentApiRepository: AndroidIntentApiRepository,
) : ViewModel() {

    private val args = destination as FlagsSelectionDestination

    private val androidFlags: List<AndroidIntentApi<Int>> =
        (if (args.startActivityFlags) intentApiRepository.getStartActivityIntentFlags()
        else intentApiRepository.getBroadcastIntentFlags())
            .sortedBy { flag -> flag.displayName }

    private val selectedFlags: MutableStateFlow<Int> = MutableStateFlow(args.currentFlags)

    val uiState: StateFlow<FlagsSelectionUiState?> = selectedFlags
        .map { selection -> toUiState(selection) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun getSelectedFlags(): Int =
        selectedFlags.value

    fun setFlagState(flag: Int, isSelected: Boolean) {
        selectedFlags.update { selection ->
            if (isSelected) selection or flag
            else selection and flag.inv()
        }
    }

    private fun toUiState(selection: Int): FlagsSelectionUiState =
        FlagsSelectionUiState(
            items = androidFlags.map { flag ->
                FlagUiItem(
                    value = flag.value,
                    name = flag.displayName,
                    helpUri = flag.helpUri,
                    isSelected = (selection and flag.value) != 0,
                )
            }
        )
}
