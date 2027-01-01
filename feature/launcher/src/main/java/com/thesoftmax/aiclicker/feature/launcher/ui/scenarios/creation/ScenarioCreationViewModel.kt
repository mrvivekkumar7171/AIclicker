package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.creation

import android.content.Context

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.base.utils.UniqueNameGenerator
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserBillingState
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.CreateScenarioUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import javax.inject.Inject

@HiltViewModel
class ScenarioCreationViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    revenueRepository: IRevenueRepository,
    dumbRepository: IDumbRepository,
    smartRepository: SmartRepository,
    private val createScenarioUseCase: CreateScenarioUseCase,
) : ViewModel() {

    private val selectedType = MutableStateFlow(ScenarioType.SMART)
    private val name = MutableStateFlow(selectedType.value.defaultBaseName())
    private val creationState = MutableStateFlow(CreationState.CONFIGURING)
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
                    name.value = UniqueNameGenerator.nextUniqueName(selectedType.value.defaultBaseName(), names)
                }
            }
        }
    }

    val uiState: StateFlow<ScenarioCreationUiState> =
        combine(
            name,
            selectedType,
            creationState,
            revenueRepository.userBillingState,
            existingNames,
        ) { currentName, type, state, billing, names ->
            toUiState(currentName, type, state, billing, names)
        }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = toUiState(
                    name.value,
                    selectedType.value,
                    creationState.value,
                    revenueRepository.userBillingState.value,
                    existingNames.value,
                ),
            )

    fun setName(newName: String) {
        hasUserEditedName = true
        name.value = newName
    }

    fun setSelectedType(type: ScenarioType) {
        selectedType.value = type
        if (!hasUserEditedName) {
            name.value = UniqueNameGenerator.nextUniqueName(type.defaultBaseName(), existingNames.value)
        }
    }

    fun createScenario() {
        val currentName = name.value
        if (!isValidName(currentName, existingNames.value) || creationState.value != CreationState.CONFIGURING) return

        creationState.value = CreationState.CREATING
        viewModelScope.launch {
            createScenarioUseCase(context, currentName.trim(), selectedType.value)
            creationState.value = CreationState.CREATED
        }
    }

    private fun toUiState(
        name: String,
        type: ScenarioType,
        state: CreationState,
        billingState: UserBillingState,
        names: List<String>,
    ): ScenarioCreationUiState {
        val isValid = isValidName(name, names)
        return ScenarioCreationUiState(
            name = name,
            nameError = !isValid,
            selectedType = type,
            showPaidLimitationWarning = billingState != UserBillingState.PURCHASED,
            canBeSaved = isValid && state == CreationState.CONFIGURING,
            isCreated = state == CreationState.CREATED,
        )
    }

    private fun isValidName(name: String, names: List<String>): Boolean =
        name.isNotBlank() && UniqueNameGenerator.isUnique(name, names)

    private fun ScenarioType.defaultBaseName(): String =
        when (this) {
            ScenarioType.DUMB -> BASE_NAME_SIMPLE
            ScenarioType.SMART -> BASE_NAME_SMART
        }

    private enum class CreationState {
        CONFIGURING,
        CREATING,
        CREATED,
    }
}

internal const val BASE_NAME_SIMPLE = "simple_scenario"
internal const val BASE_NAME_SMART = "smart_scenario"
