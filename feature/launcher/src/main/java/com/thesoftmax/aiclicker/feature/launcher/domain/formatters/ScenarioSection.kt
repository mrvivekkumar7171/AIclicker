package com.thesoftmax.aiclicker.feature.launcher.domain.formatters

import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioSection
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.getMostUsedSection
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.getNameSection
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.getRecentSection
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

import java.util.Locale
import java.util.TimeZone

/** @param locale defines the first day of the week. */
internal fun getScenarioSection(
    sortType: ScenarioSortType,
    item: ScenarioItem,
    now: Long,
    timeZone: TimeZone,
    locale: Locale,
): ScenarioSection =
    when (sortType) {
        ScenarioSortType.NAME -> getNameSection(item.displayName)
        ScenarioSortType.RECENT -> getRecentSection(item.lastStartTimestamp, now, timeZone, locale)
        ScenarioSortType.MOST_USED -> getMostUsedSection(item.startCount)
    }
