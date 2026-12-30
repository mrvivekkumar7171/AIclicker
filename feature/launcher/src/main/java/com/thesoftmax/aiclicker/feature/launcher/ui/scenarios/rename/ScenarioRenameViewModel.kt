package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.RenameScenarioUseCase

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import javax.inject.Inject

@HiltViewModel
class ScenarioRenameViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val renameScenarioUseCase: RenameScenarioUseCase,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<ScenarioRenameRoute>()

    private val name = MutableStateFlow(route.currentName)
    private val renameState = MutableStateFlow(RenameState.CONFIGURING)

    val uiState: StateFlow<ScenarioRenameUiState> =
        combine(name, renameState, ::toUiState)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = toUiState(name.value, renameState.value),
            )

    fun setName(newName: String) {
        name.value = newName
    }

    fun renameScenario() {
        if (!isValidName(name.value) || renameState.value != RenameState.CONFIGURING) return

        renameState.value = RenameState.RENAMING
        viewModelScope.launch {
            renameScenarioUseCase(route.scenarioId, route.isSmart, name.value)
            renameState.value = RenameState.RENAMED
        }
    }

    private fun toUiState(name: String, state: RenameState): ScenarioRenameUiState =
        ScenarioRenameUiState(
            name = name,
            nameError = name.isBlank(),
            canBeSaved = isValidName(name) && state == RenameState.CONFIGURING,
            isRenamed = state == RenameState.RENAMED,
        )

    private fun isValidName(name: String): Boolean =
        name.isNotBlank() && name != route.currentName

    private enum class RenameState {
        CONFIGURING,
        RENAMING,
        RENAMED,
    }
}
