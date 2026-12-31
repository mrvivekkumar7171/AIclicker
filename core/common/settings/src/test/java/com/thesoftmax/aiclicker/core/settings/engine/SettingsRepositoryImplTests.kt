package com.thesoftmax.aiclicker.core.settings.engine

import com.thesoftmax.aiclicker.core.settings.engine.data.ScenarioSortSettingsDataSource
import com.thesoftmax.aiclicker.core.settings.engine.data.SettingsDataSource

import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsRepositoryImplTests {

    private val showOnLockScreenFlow = MutableStateFlow(false)
    private val inputBlockWorkaroundFlow = MutableStateFlow(false)

    private val mockDataSource: SettingsDataSource = mockk(relaxed = true)
    private val mockSortDataSource: ScenarioSortSettingsDataSource = mockk()

    private lateinit var repository: SettingsRepositoryImpl

    @Before
    fun setUp() {
        every { mockDataSource.isLegacyActionUiEnabled() } returns MutableStateFlow(false)
        every { mockDataSource.isLegacyNotificationUiEnabled() } returns MutableStateFlow(false)
        every { mockDataSource.isEntireScreenCaptureForced() } returns MutableStateFlow(false)
        every { mockDataSource.isFilterScenarioUiEnabled() } returns MutableStateFlow(false)
        every { mockDataSource.isInputBlockWorkaroundEnabled() } returns inputBlockWorkaroundFlow
        every { mockDataSource.showOnLockScreen() } returns showOnLockScreenFlow
        every { mockDataSource.showDescriptions() } returns MutableStateFlow(false)
        every { mockSortDataSource.getSortConfig() } returns emptyFlow()

        repository = SettingsRepositoryImpl(
            ioDispatcher = UnconfinedTestDispatcher(),
            dataSource = mockDataSource,
            scenarioSortSettingsDatasource = mockSortDataSource,
        )
    }

    @Test
    fun `showOnLockScreen defaults to false`() {
        assertFalse(repository.showOnLockScreen())
    }

    @Test
    fun `showOnLockScreen reflects data source value`() {
        showOnLockScreenFlow.value = true

        assertTrue(repository.showOnLockScreen())
    }

    @Test
    fun `showOnLockScreenFlow reflects data source value`() = runTest {
        showOnLockScreenFlow.value = true

        assertTrue(repository.showOnLockScreenFlow.first())
    }

    @Test
    fun `showOnLockScreen is independent from input block workaround`() {
        inputBlockWorkaroundFlow.value = true

        assertFalse(repository.showOnLockScreen())
    }

    @Test
    fun `toggleShowOnLockScreenFlow toggles data source`() {
        repository.toggleShowOnLockScreenFlow()

        coVerify(exactly = 1) { mockDataSource.toggleShowOnLockScreen() }
        coVerify(exactly = 0) { mockDataSource.toggleInputBlockWorkaround() }
    }
}
