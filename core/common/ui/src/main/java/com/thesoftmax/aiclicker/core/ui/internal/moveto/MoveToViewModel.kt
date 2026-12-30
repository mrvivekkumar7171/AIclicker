package com.thesoftmax.aiclicker.core.ui.internal.moveto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.ui.navigation.MoveToDialogDestination

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [MoveToScreen]. */
@OverlayViewModel
internal class MoveToViewModel @Inject constructor(
    destination: OverlayDestination,
) : ViewModel() {

    private val args = destination as MoveToDialogDestination

    private val position: MutableStateFlow<String> = MutableStateFlow((args.currentIndex + 1).toString())

    val uiState: StateFlow<MoveToUiState> = position
        .map(::toUiState)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), toUiState(position.value))

    fun setPosition(value: String) {
        position.value = value
    }

    /** @return the index of the position entered by the user, or null if it isn't valid. */
    fun getSelectedIndex(): Int? =
        position.value.toValidPositionOrNull()?.minus(1)

    private fun toUiState(position: String): MoveToUiState =
        MoveToUiState(
            position = position,
            maxPosition = args.itemCount,
            isPositionValid = position.toValidPositionOrNull() != null,
        )

    private fun String.toValidPositionOrNull(): Int? =
        toIntOrNull()?.takeIf { it in 1..args.itemCount }
}
