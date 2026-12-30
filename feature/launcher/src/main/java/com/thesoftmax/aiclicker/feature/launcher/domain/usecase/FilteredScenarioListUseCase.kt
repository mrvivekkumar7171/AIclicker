package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import com.thesoftmax.aiclicker.core.common.qstile.domain.QSTileRepository
import com.thesoftmax.aiclicker.core.common.qstile.domain.model.TileBinding
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortSettings
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

/**
 * @param items the items matching the search query or the filters.
 * @param totalCount the number of scenarios, before the search and the filters.
 */
data class FilteredScenarioList(
    val items: List<Item>,
    val totalCount: Int,
)

class FilteredScenarioListUseCase @Inject constructor(
    dumbRepository: IDumbRepository,
    private val settingsRepository: SettingsRepository,
    smartRepository: SmartRepository,
    qsTileRepository: QSTileRepository,
) {

    /** Dumb & Smart scenario together. */
    private val allScenarios: Flow<List<ScenarioItem>> =
        combine(
            dumbRepository.dumbScenarios,
            smartRepository.scenarios,
            qsTileRepository.tileBindings,
        ) { dumbList, smartList, tileBindings ->
            dumbList.map { it.toItem(tileBindings) } + smartList.map { it.toItem(tileBindings) }
        }

    /** Flow upon the list of Dumb & Smart scenarios, filtered with the search query and ordered with the sort config */
    operator fun invoke(searchQuery: Flow<String?>): Flow<FilteredScenarioList> =
        combine(
            allScenarios,
            searchQuery,
            settingsRepository.scenarioSortSettings,
            settingsRepository.isFilterScenarioUiEnabledFlow,
        ) { scenarios, searchQuery, sortConfig, filtersEnabled ->
            FilteredScenarioList(
                items = when {
                    searchQuery != null -> scenarios.filterByName(searchQuery)
                    !filtersEnabled || scenarios.isEmpty() -> scenarios
                    else -> listOf(sortConfig.toItem()) + scenarios.sortAndFilter(sortConfig)
                },
                totalCount = scenarios.size,
            )
        }

    private fun ScenarioSortSettings.toItem(): Item.SortItem =
        Item.SortItem(
            sortType = type,
            smartVisible = showSmartScenario,
            dumbVisible = showDumbScenario,
            changeOrderChecked = inverted,
        )

    private fun Scenario.toItem(tileBindings: List<TileBinding>): ScenarioItem.Smart =
        ScenarioItem.Smart(
            scenario = this,
            lastStartTimestamp = stats?.lastStartTimestampMs ?: 0,
            startCount = stats?.startCount ?: 0,
            tileSlot = tileBindings.find { it.isSmart && it.scenarioId == id.databaseId }?.slot,
            groups = eventGroups,
            eventCount = eventCount,
        )

    private fun DumbScenario.toItem(tileBindings: List<TileBinding>): ScenarioItem.Dumb =
        ScenarioItem.Dumb(
            scenario = this,
            lastStartTimestamp = stats?.lastStartTimestampMs ?: 0,
            startCount = stats?.startCount ?: 0,
            tileSlot = tileBindings.find { !it.isSmart && it.scenarioId == id.databaseId }?.slot,
            clickCount = dumbActions.count { it is DumbAction.DumbClick },
            swipeCount = dumbActions.count { it is DumbAction.DumbGesture },
            pauseCount = dumbActions.count { it is DumbAction.DumbPause },
            repeatCount = if (isRepeatInfinite) null else repeatCount,
            maxDurationMin = if (isDurationInfinite) null else maxDurationMin,
        )
}

private fun List<ScenarioItem>.filterByName(filter: String): List<ScenarioItem> =
    filter { scenario -> scenario.displayName.contains(filter, ignoreCase = true) }

private fun List<ScenarioItem>.sortAndFilter(sortConfig: ScenarioSortSettings): List<ScenarioItem> {
    val filteredList = filter { item ->
        when (item) {
            is ScenarioItem.Smart -> sortConfig.showSmartScenario
            is ScenarioItem.Dumb -> sortConfig.showDumbScenario
        }
    }

    return when (sortConfig.type) {
        ScenarioSortType.NAME -> {
            val comparator = compareBy(String.CASE_INSENSITIVE_ORDER) { item: ScenarioItem -> item.displayName }
            filteredList.sortedWith(if (sortConfig.inverted) comparator.reversed() else comparator)
        }

        ScenarioSortType.RECENT ->
            if (sortConfig.inverted) filteredList.sortedBy { it.lastStartTimestamp }
            else filteredList.sortedByDescending { it.lastStartTimestamp }

        ScenarioSortType.MOST_USED ->
            if (sortConfig.inverted) filteredList.sortedBy { it.startCount }
            else filteredList.sortedByDescending { it.startCount }
    }
}
