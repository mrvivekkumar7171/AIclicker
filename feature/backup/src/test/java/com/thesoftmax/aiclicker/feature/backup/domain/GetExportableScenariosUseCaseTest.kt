package com.thesoftmax.aiclicker.feature.backup.domain

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.backup.model.ScenarioKey
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroupSummary
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortSettings
import com.thesoftmax.aiclicker.core.settings.domain.model.ScenarioSortType

import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class GetExportableScenariosUseCaseTest {

    private val dumbScenariosFlow = MutableStateFlow<List<DumbScenario>>(emptyList())
    private val smartScenariosFlow = MutableStateFlow<List<Scenario>>(emptyList())
    private val sortSettingsFlow = MutableStateFlow(SORT_BY_NAME)

    private val mockDumbRepository: IDumbRepository = mockk()
    private val mockSmartRepository: SmartRepository = mockk()
    private val mockSettingsRepository: SettingsRepository = mockk()

    private lateinit var useCase: GetExportableScenariosUseCase

    @Before
    fun setUp() {
        every { mockDumbRepository.dumbScenarios } returns dumbScenariosFlow
        every { mockSmartRepository.scenarios } returns smartScenariosFlow
        every { mockSettingsRepository.scenarioSortSettings } returns sortSettingsFlow

        useCase = GetExportableScenariosUseCase(mockDumbRepository, mockSmartRepository, mockSettingsRepository)
    }

    @Test
    fun `empty scenarios are not exportable`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Empty smart", eventCount = 0))
        dumbScenariosFlow.value = listOf(dumbScenario(id = 2, name = "Empty dumb", actionCount = 0))

        val result = useCase().first()

        assertEquals(emptyList<ExportableScenario>(), result.scenarios)
        assertEquals(0, result.exportableCount)
    }

    @Test
    fun `scenarios are mapped with their summary`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "Smart", eventCount = 4, groupCount = 2))
        dumbScenariosFlow.value = listOf(
            dumbScenario(id = 1, name = "Dumb", actionCount = 3, repeatCount = 5),
            dumbScenario(id = 2, name = "Endless", actionCount = 1, isRepeatInfinite = true),
        )

        val result = useCase().first().scenarios.associateBy { it.key }

        assertEquals(
            ExportableScenario.Smart(
                key = ScenarioKey(ScenarioKey.Type.SMART, 1),
                name = "Smart",
                lastStartTimestamp = 0,
                startCount = 0,
                eventCount = 4,
                groupCount = 2,
            ),
            result[ScenarioKey(ScenarioKey.Type.SMART, 1)],
        )
        assertEquals(
            ExportableScenario.Dumb(
                key = ScenarioKey(ScenarioKey.Type.DUMB, 1),
                name = "Dumb",
                lastStartTimestamp = 0,
                startCount = 0,
                actionCount = 3,
                repeatCount = 5,
            ),
            result[ScenarioKey(ScenarioKey.Type.DUMB, 1)],
        )
        assertNull((result[ScenarioKey(ScenarioKey.Type.DUMB, 2)] as ExportableScenario.Dumb).repeatCount)
    }

    @Test
    fun `scenarios are returned unsorted without sort settings`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(id = 1, name = "B smart"))
        dumbScenariosFlow.value = listOf(dumbScenario(id = 2, name = "A dumb"))

        val result = useCase().first()

        assertNull(result.sortSettings)
        assertEquals(listOf("A dumb", "B smart"), result.scenarios.map { it.name })
    }

    private suspend fun names(): List<String> =
        useCase().first().scenarios.map { it.name }

    private fun smartScenario(
        id: Long,
        name: String,
        eventCount: Int = 1,
        groupCount: Int = 1,
        lastStart: Long = 0,
        startCount: Long = 0,
    ): Scenario =
        Scenario(
            id = Identifier(databaseId = id),
            name = name,
            detectionQuality = 1200,
            eventCount = eventCount,
            stats = ScenarioStats(lastStartTimestampMs = lastStart, startCount = startCount),
            eventGroups = List(groupCount) { index ->
                EventGroupSummary(id = Identifier(databaseId = index + 1L), name = "Group $index", eventCount = 1)
            },
        )

    private fun dumbScenario(
        id: Long,
        name: String,
        actionCount: Int = 1,
        repeatCount: Int = 1,
        isRepeatInfinite: Boolean = false,
        lastStart: Long = 0,
        startCount: Long = 0,
    ): DumbScenario =
        DumbScenario(
            id = Identifier(databaseId = id),
            name = name,
            dumbActions = List(actionCount) { mockk<DumbAction>() },
            repeatCount = repeatCount,
            isRepeatInfinite = isRepeatInfinite,
            maxDurationMin = 1,
            isDurationInfinite = false,
            randomize = false,
            stats = ScenarioStats(lastStartTimestampMs = lastStart, startCount = startCount),
        )
}

private val SORT_BY_NAME = ScenarioSortSettings(
    type = ScenarioSortType.NAME,
    inverted = false,
    showSmartScenario = true,
    showDumbScenario = true,
)
