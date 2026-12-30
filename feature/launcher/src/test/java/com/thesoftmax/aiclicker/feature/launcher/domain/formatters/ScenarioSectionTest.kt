package com.thesoftmax.aiclicker.feature.launcher.domain.formatters

import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioSection.MostUsed
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioSection.Name
import com.thesoftmax.aiclicker.core.common.designsystem.components.scenario.ScenarioSection.Recent
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

import io.mockk.every
import io.mockk.mockk

import org.junit.Assert.assertEquals
import org.junit.Test

import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

class ScenarioSectionTest {

    private val paris = TimeZone.getTimeZone("Europe/Paris")
    /** A Wednesday. */
    private val now = Calendar.getInstance(paris).run {
        clear()
        set(2026, Calendar.NOVEMBER, 25, 15, 30)
        timeInMillis
    }

    @Test
    fun `section depends on the sort type`() {
        val item = mockk<ScenarioItem.Smart> {
            every { displayName } returns "farm"
            every { lastStartTimestamp } returns now
            every { startCount } returns 42
        }

        fun section(sortType: ScenarioSortType) = getScenarioSection(sortType, item, now, paris, Locale.FRANCE)
        assertEquals(Name("F"), section(ScenarioSortType.NAME))
        assertEquals(Recent.TODAY, section(ScenarioSortType.RECENT))
        assertEquals(MostUsed.FROM_10, section(ScenarioSortType.MOST_USED))
    }
}
