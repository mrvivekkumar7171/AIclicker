package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.CopyScenarioUseCase

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import javax.inject.Inject

@HiltViewModel
class ScenarioCopyViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val copyScenarioUseCase: CopyScenarioUseCase,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<ScenarioCopyRoute>()

    private val name = MutableStateFlow(route.defaultName)
    private val copyState = MutableStateFlow(CopyState.CONFIGURING)

    val uiState: StateFlow<ScenarioCopyUiState> =
        combine(name, copyState, ::toUiState)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = toUiState(name.value, copyState.value),
            )

    fun setName(newName: String) {
        name.value = newName
    }

    fun copyScenario() {
        if (name.value.isEmpty() || copyState.value != CopyState.CONFIGURING) return

        copyState.value = CopyState.COPYING
        viewModelScope.launch {
            copyScenarioUseCase(route.scenarioId, route.isSmart, name.value)
            copyState.value = CopyState.COPIED
        }
    }

    private fun toUiState(name: String, state: CopyState): ScenarioCopyUiState =
        ScenarioCopyUiState(
            name = name,
            nameError = name.isEmpty(),
            canBeSaved = name.isNotEmpty() && state == CopyState.CONFIGURING,
            isCopied = state == CopyState.COPIED,
        )

    private enum class CopyState {
        CONFIGURING,
        COPYING,
        COPIED,
    }
}
