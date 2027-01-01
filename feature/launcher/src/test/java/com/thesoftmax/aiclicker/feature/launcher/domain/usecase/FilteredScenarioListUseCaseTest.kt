package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import android.app.Application
import android.graphics.Point
import android.os.Build

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.qstile.domain.QSTileRepository
import com.thesoftmax.aiclicker.core.common.qstile.domain.model.TileBinding
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroupSummary
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortSettings
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState.Item.ScenarioItem

import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q], application = Application::class)
class FilteredScenarioListUseCaseTest {

    private val dumbScenariosFlow = MutableStateFlow<List<DumbScenario>>(emptyList())
    private val smartScenariosFlow = MutableStateFlow<List<Scenario>>(emptyList())
    private val sortSettingsFlow = MutableStateFlow(DEFAULT_SORT_SETTINGS)
    private val searchQueryFlow = MutableStateFlow<String?>(null)
    private val tileBindingsFlow = MutableStateFlow<List<TileBinding>>(emptyList())

    private val mockDumbRepository: IDumbRepository = mockk()
    private val mockSmartRepository: SmartRepository = mockk()
    private val mockSettingsRepository: SettingsRepository = mockk()
    private val mockQSTileRepository: QSTileRepository = mockk()

    private lateinit var useCase: FilteredScenarioListUseCase

    @Before
    fun setUp() {
        every { mockDumbRepository.dumbScenarios } returns dumbScenariosFlow
        every { mockSmartRepository.scenarios } returns smartScenariosFlow
        every { mockSettingsRepository.scenarioSortSettings } returns sortSettingsFlow
        every { mockQSTileRepository.tileBindings } returns tileBindingsFlow
        useCase = FilteredScenarioListUseCase(
            dumbRepository = mockDumbRepository,
            settingsRepository = mockSettingsRepository,
            smartRepository = mockSmartRepository,
            qsTileRepository = mockQSTileRepository,
        )
    }

    @Test
    fun `no scenarios, no search returns empty list`() = runTest {
        val result = items()
        assertTrue(result.isEmpty())
    }

    @Test
    fun `no search returns all scenarios without SortItem`() = runTest {
        dumbScenariosFlow.value = listOf(dumbScenario(id = 1, name = "Bravo"))
        smartScenariosFlow.value = listOf(smartScenario(id = 2, name = "Alpha"))

        val result = items()

        assertEquals(2, result.size)
        assertTrue(result.none { it is ScenarioListUiState.Item.SortItem })
    }

    @Test
    fun `search query filters by name case-insensitively`() = runTest {
        smartScenariosFlow.value = listOf(
            smartScenario(id = 1, name = "Alpha click"),
            smartScenario(id = 2, name = "Beta swipe"),
            smartScenario(id = 3, name = "ALPHA run"),
        )

        searchQueryFlow.value = "alpha"
        val result = items()

        assertTrue(result.none { it is ScenarioListUiState.Item.SortItem })
        val names = scenarioItems(result).map { it.displayName }
        assertEquals(listOf("Alpha click", "ALPHA run"), names)
    }

    @Test
    fun `total count includes the scenarios not matching the search`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Alpha"), smartScenario(id = 2, name = "Beta"))
        searchQueryFlow.value = "alpha"

        val result = useCase(searchQueryFlow).first()

        assertEquals(2, result.totalCount)
        assertEquals(1, result.items.size)
    }

    @Test
    fun `no tile scenario`() = runTest {
        dumbScenariosFlow.value = listOf(dumbScenario(id = 1, name = "Dumb"))
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Smart"))

        assertTrue(scenarioItems(items()).all { it.tileSlot == null })
    }

    @Test
    fun `tile slot matches the id and the type of the scenario`() = runTest {
        dumbScenariosFlow.value = listOf(dumbScenario(id = 1, name = "Dumb"))
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Smart"), smartScenario(id = 2, name = "Other"))

        tileBindingsFlow.value = listOf(tileBinding(slot = 2, scenarioId = 1, isSmart = true))
        assertEquals(mapOf("smart/1" to 2), tileSlots(items()))

        tileBindingsFlow.value = listOf(tileBinding(slot = 3, scenarioId = 1, isSmart = false))
        assertEquals(mapOf("dumb/1" to 3), tileSlots(items()))
    }

    @Test
    fun `tile scenario that has been deleted matches no scenario`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Smart"))
        tileBindingsFlow.value = listOf(tileBinding(slot = 1, scenarioId = 42, isSmart = true))

        assertTrue(scenarioItems(items()).all { it.tileSlot == null })
    }

    @Test
    fun `every scenario bound to a tile has its slot`() = runTest {
        dumbScenariosFlow.value = listOf(dumbScenario(id = 1, name = "Dumb"), dumbScenario(id = 2, name = "Free"))
        smartScenariosFlow.value = listOf(smartScenario(id = 3, name = "Smart"))
        tileBindingsFlow.value = listOf(
            tileBinding(slot = 1, scenarioId = 3, isSmart = true),
            tileBinding(slot = 4, scenarioId = 1, isSmart = false),
        )

        assertEquals(mapOf("smart/3" to 1, "dumb/1" to 4), tileSlots(items()))
    }

    @Test
    fun `smart scenario content is its groups, in order, including the empty ones`() = runTest {
        val groups = listOf(group(id = 10, eventCount = 2), group(id = 11, eventCount = 0))
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Alpha", eventCount = 2, groups = groups))

        val item = items().single() as ScenarioItem.Smart

        assertEquals(groups, item.groups)
        assertEquals(2, item.eventCount)
        assertFalse(item.isEmpty)
    }

    @Test
    fun `smart scenario without events is empty, even with a group`() = runTest {
        smartScenariosFlow.value = listOf(
            smartScenario(id = 1, name = "Alpha", eventCount = 0, groups = listOf(group(id = 10, eventCount = 0))),
        )

        assertTrue((items().single() as ScenarioItem).isEmpty)
    }

    @Test
    fun `dumb scenario content is the count of each action type`() = runTest {
        dumbScenariosFlow.value = listOf(
            dumbScenario(
                id = 1,
                name = "Dumb",
                actions = listOf(
                    dumbClick(id = 1),
                    dumbGesture(id = 2),
                    dumbClick(id = 3),
                    dumbPause(id = 4),
                    dumbClick(id = 5),
                ),
            ),
        )

        val item = items().single() as ScenarioItem.Dumb

        assertEquals(3, item.clickCount)
        assertEquals(1, item.swipeCount)
        assertEquals(1, item.pauseCount)
        assertEquals(5, item.actionCount)
        assertFalse(item.isEmpty)
    }

    @Test
    fun `dumb scenario without actions is empty`() = runTest {
        dumbScenariosFlow.value = listOf(dumbScenario(id = 1, name = "Dumb"))

        assertTrue((items().single() as ScenarioItem).isEmpty)
    }

    @Test
    fun `dumb scenario limits are null when infinite`() = runTest {
        dumbScenariosFlow.value = listOf(
            dumbScenario(id = 1, name = "Dumb", repeatCount = 10, maxDurationMin = 5)
                .copy(isRepeatInfinite = true, isDurationInfinite = true),
        )

        val item = items().single() as ScenarioItem.Dumb

        assertNull(item.repeatCount)
        assertNull(item.maxDurationMin)
    }

    @Test
    fun `dumb scenario limits are kept when finite`() = runTest {
        dumbScenariosFlow.value = listOf(dumbScenario(id = 1, name = "Dumb", repeatCount = 10, maxDurationMin = 5))

        val item = items().single() as ScenarioItem.Dumb

        assertEquals(10, item.repeatCount)
        assertEquals(5, item.maxDurationMin)
    }

    @Test
    fun `scenario without stats was never started`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Alpha").copy(stats = null))

        val item = items().single() as ScenarioItem

        assertEquals(0L, item.lastStartTimestamp)
        assertEquals(0L, item.startCount)
    }

    private fun tileSlots(items: List<ScenarioListUiState.Item>): Map<String, Int> =
        scenarioItems(items).mapNotNull { item -> item.tileSlot?.let { item.key to it } }.toMap()

    private suspend fun items(): List<ScenarioListUiState.Item> =
        useCase(searchQueryFlow).first().items

    private fun scenarioItems(items: List<ScenarioListUiState.Item>): List<ScenarioItem> =
        items.filterIsInstance<ScenarioItem>()

    private fun smartScenario(
        id: Long,
        name: String,
        lastStart: Long = 0L,
        startCount: Long = 0L,
        eventCount: Int = 0,
        groups: List<EventGroupSummary> = emptyList(),
    ): Scenario =
        Scenario(
            id = Identifier(databaseId = id),
            name = name,
            detectionQuality = 1200,
            eventCount = eventCount,
            stats = ScenarioStats(lastStartTimestampMs = lastStart, startCount = startCount),
            eventGroups = groups,
        )

    private fun dumbScenario(
        id: Long,
        name: String,
        actions: List<DumbAction> = emptyList(),
        repeatCount: Int = 1,
        maxDurationMin: Int = 1,
    ): DumbScenario =
        DumbScenario(
            id = Identifier(databaseId = id),
            name = name,
            dumbActions = actions,
            repeatCount = repeatCount,
            isRepeatInfinite = false,
            maxDurationMin = maxDurationMin,
            isDurationInfinite = false,
            randomize = true,
        )

    private fun dumbClick(id: Long): DumbAction.DumbClick =
        DumbAction.DumbClick(
            id = Identifier(databaseId = id),
            scenarioId = Identifier(databaseId = 1),
            name = "Click $id",
            repeatCount = 1,
            isRepeatInfinite = false,
            repeatDelayMs = 0,
            position = Point(1, 1),
            pressDurationMs = 1,
        )

    private fun dumbGesture(id: Long): DumbAction.DumbGesture =
        DumbAction.DumbGesture(
            id = Identifier(databaseId = id),
            scenarioId = Identifier(databaseId = 1),
            name = "Gesture $id",
            repeatCount = 1,
            isRepeatInfinite = false,
            repeatDelayMs = 0,
            fingers = emptyList(),
        )

    private fun dumbPause(id: Long): DumbAction.DumbPause =
        DumbAction.DumbPause(
            id = Identifier(databaseId = id),
            scenarioId = Identifier(databaseId = 1),
            name = "Pause $id",
            pauseDurationMs = 1,
        )

    private fun tileBinding(slot: Int, scenarioId: Long, isSmart: Boolean): TileBinding =
        TileBinding(slot = slot, scenarioId = scenarioId, isSmart = isSmart, autoStart = false, hideOverlay = false)

    private fun group(id: Long, eventCount: Int): EventGroupSummary =
        EventGroupSummary(id = Identifier(databaseId = id), name = "Group $id", eventCount = eventCount)

    private companion object {
        val DEFAULT_SORT_SETTINGS = ScenarioSortSettings(
            type = ScenarioSortType.NAME,
            inverted = false,
            showSmartScenario = true,
            showDumbScenario = true,
        )
    }
}
