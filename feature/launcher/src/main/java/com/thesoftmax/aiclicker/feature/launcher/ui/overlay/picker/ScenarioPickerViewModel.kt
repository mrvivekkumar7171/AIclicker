package com.thesoftmax.aiclicker.feature.launcher.ui.overlay.picker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.base.ScenarioRef
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.FilteredScenarioListUseCase
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/**
 * ViewModel of the [ScenarioPickerScreen]. The sort and filters are the ones of the launcher scenario list.
 * [setCurrentScenario] must be called once created, the state stays null until then.
 */
@OverlayViewModel
internal class ScenarioPickerViewModel @Inject constructor(
    filteredScenarioListUseCase: FilteredScenarioListUseCase,
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    private val currentScenario = MutableStateFlow<ScenarioRef?>(null)

    /** The searched scenario name. Null if there is no search, the sort row is then displayed. */
    private val searchQuery = MutableStateFlow<String?>(null)

    /** The state of the ui. Null while loading. */
    val uiState: StateFlow<ScenarioPickerUiState?> =
        combine(
            filteredScenarioListUseCase(searchQuery),
            currentScenario.filterNotNull(),
        ) { scenarioList, current ->
            ScenarioPickerUiState(
                listContent = scenarioList.items.map { item -> item.toPickerItem(current) },
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun setCurrentScenario(scenario: ScenarioRef) {
        currentScenario.value = scenario
    }

    /** @param query the searched name, empty if there is no search. */
    fun updateSearchQuery(query: String) {
        searchQuery.value = query.ifEmpty { null }
    }

    fun updateSortType(type: ScenarioSortType) {
        settingsRepository.setScenarioSortType(type)
    }

    fun updateSortOrder(isChecked: Boolean) {
        settingsRepository.setScenarioSortOrder(isChecked)
    }

    fun updateDumbVisible(show: Boolean) {
        settingsRepository.setScenarioSortShowDumb(show)
    }

    fun updateSmartVisible(show: Boolean) {
        settingsRepository.setScenarioSortShowSmart(show)
    }

    fun getPickResult(item: Item.ScenarioItem): ScenarioPickResult {
        val scenario = item.toScenarioRef()
        return if (scenario == currentScenario.value) ScenarioPickResult.Dismissed
        else ScenarioPickResult.Picked(scenario)
    }

    private fun Item.toPickerItem(current: ScenarioRef): Item =
        when (this) {
            is Item.ScenarioItem.Smart -> copy(expanded = false, highlighted = toScenarioRef() == current)
            is Item.ScenarioItem.Dumb -> copy(expanded = false, highlighted = toScenarioRef() == current)
            is Item.SortItem -> this
        }
}
