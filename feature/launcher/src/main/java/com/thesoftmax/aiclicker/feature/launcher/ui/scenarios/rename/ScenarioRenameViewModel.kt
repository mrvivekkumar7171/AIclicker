package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute

import com.thesoftmax.aiclicker.core.base.utils.UniqueNameGenerator
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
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
    dumbRepository: IDumbRepository,
    smartRepository: SmartRepository,
    private val renameScenarioUseCase: RenameScenarioUseCase,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<ScenarioRenameRoute>()

    private val name = MutableStateFlow(route.currentName)
    private val renameState = MutableStateFlow(RenameState.CONFIGURING)
    private val existingNames = MutableStateFlow<List<String>>(emptyList())

    init {
        viewModelScope.launch {
            combine(
                dumbRepository.dumbScenarios,
                smartRepository.scenarios,
            ) { dumbList, smartList ->
                dumbList.map { it.name } + smartList.map { it.name }
            }.collect { names ->
                existingNames.value = names
            }
        }
    }

    val uiState: StateFlow<ScenarioRenameUiState> =
        combine(name, renameState, existingNames, ::toUiState)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = toUiState(name.value, renameState.value, existingNames.value),
            )

    fun setName(newName: String) {
        name.value = newName
    }

    fun renameScenario() {
        val currentName = name.value
        if (!isValidName(currentName, existingNames.value) || renameState.value != RenameState.CONFIGURING) return

        renameState.value = RenameState.RENAMING
        viewModelScope.launch {
            renameScenarioUseCase(route.scenarioId, route.isSmart, currentName.trim())
            renameState.value = RenameState.RENAMED
        }
    }

    private fun toUiState(name: String, state: RenameState, names: List<String>): ScenarioRenameUiState {
        val isDuplicate = name.isNotBlank() && !UniqueNameGenerator.isUnique(name, names, excludeName = route.currentName)
        return ScenarioRenameUiState(
            name = name,
            nameError = name.isBlank() || isDuplicate,
            canBeSaved = isValidName(name, names) && state == RenameState.CONFIGURING,
            isRenamed = state == RenameState.RENAMED,
        )
    }

    private fun isValidName(name: String, names: List<String>): Boolean =
        name.isNotBlank() &&
            name != route.currentName &&
            UniqueNameGenerator.isUnique(name, names, excludeName = route.currentName)

    private enum class RenameState {
        CONFIGURING,
        RENAMING,
        RENAMED,
    }
}
