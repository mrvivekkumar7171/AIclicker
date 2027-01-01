package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute

import com.thesoftmax.aiclicker.core.base.utils.UniqueNameGenerator
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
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
    dumbRepository: IDumbRepository,
    smartRepository: SmartRepository,
    private val copyScenarioUseCase: CopyScenarioUseCase,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<ScenarioCopyRoute>()

    private val name = MutableStateFlow(route.defaultName)
    private val copyState = MutableStateFlow(CopyState.CONFIGURING)
    private val existingNames = MutableStateFlow<List<String>>(emptyList())
    private var hasUserEditedName = false

    init {
        viewModelScope.launch {
            combine(
                dumbRepository.dumbScenarios,
                smartRepository.scenarios,
            ) { dumbList, smartList ->
                dumbList.map { it.name } + smartList.map { it.name }
            }.collect { names ->
                existingNames.value = names
                if (!hasUserEditedName) {
                    name.value = UniqueNameGenerator.nextUniqueName(route.defaultName, names)
                }
            }
        }
    }

    val uiState: StateFlow<ScenarioCopyUiState> =
        combine(name, copyState, existingNames, ::toUiState)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = toUiState(name.value, copyState.value, existingNames.value),
            )

    fun setName(newName: String) {
        hasUserEditedName = true
        name.value = newName
    }

    fun copyScenario() {
        val currentName = name.value
        if (!isValidName(currentName, existingNames.value) || copyState.value != CopyState.CONFIGURING) return

        copyState.value = CopyState.COPYING
        viewModelScope.launch {
            copyScenarioUseCase(route.scenarioId, route.isSmart, currentName.trim())
            copyState.value = CopyState.COPIED
        }
    }

    private fun toUiState(name: String, state: CopyState, names: List<String>): ScenarioCopyUiState {
        val isValid = isValidName(name, names)
        return ScenarioCopyUiState(
            name = name,
            nameError = !isValid,
            canBeSaved = isValid && state == CopyState.CONFIGURING,
            isCopied = state == CopyState.COPIED,
        )
    }

    private fun isValidName(name: String, names: List<String>): Boolean =
        name.isNotBlank() && UniqueNameGenerator.isUnique(name, names)

    private enum class CopyState {
        CONFIGURING,
        COPYING,
        COPIED,
    }
}
