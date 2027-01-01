package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename

import android.app.Application
import android.os.Build

import androidx.lifecycle.SavedStateHandle
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.RenameScenarioUseCase

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q], application = Application::class)
class ScenarioRenameViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val dumbScenariosFlow = MutableStateFlow<List<DumbScenario>>(emptyList())
    private val smartScenariosFlow = MutableStateFlow<List<Scenario>>(emptyList())

    private val mockDumbRepository: IDumbRepository = mockk()
    private val mockSmartRepository: SmartRepository = mockk()
    private val mockRenameScenarioUseCase: RenameScenarioUseCase = mockk()

    private lateinit var viewModel: ScenarioRenameViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { mockDumbRepository.dumbScenarios } returns dumbScenariosFlow
        every { mockSmartRepository.scenarios } returns smartScenariosFlow
        coEvery { mockRenameScenarioUseCase(any(), any(), any()) } returns Unit
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state uses the current name and can't be saved`() {
        createViewModel()

        val state = viewModel.uiState.value
        assertEquals(CURRENT_NAME, state.name)
        assertFalse(state.nameError)
        assertFalse(state.canBeSaved)
        assertFalse(state.isRenamed)
    }

    @Test
    fun `setName updates the name`() = runTest {
        createViewModel()
        collectUiState()

        viewModel.setName("My new name")

        val state = viewModel.uiState.value
        assertEquals("My new name", state.name)
        assertFalse(state.nameError)
        assertTrue(state.canBeSaved)
    }

    @Test
    fun `empty name is in error and can't be saved`() = runTest {
        createViewModel()
        collectUiState()

        viewModel.setName("")

        val state = viewModel.uiState.value
        assertTrue(state.nameError)
        assertFalse(state.canBeSaved)
    }

    @Test
    fun `blank name is in error and can't be saved`() = runTest {
        createViewModel()
        collectUiState()

        viewModel.setName("  ")

        val state = viewModel.uiState.value
        assertTrue(state.nameError)
        assertFalse(state.canBeSaved)
    }

    @Test
    fun `current name typed again is not in error but can't be saved`() = runTest {
        createViewModel()
        collectUiState()
        viewModel.setName("My new name")

        viewModel.setName(CURRENT_NAME)

        val state = viewModel.uiState.value
        assertFalse(state.nameError)
        assertFalse(state.canBeSaved)
    }

    @Test
    fun `renameScenario renames the scenario of the route with the selected name`() = runTest {
        createViewModel(isSmart = true)
        collectUiState()
        viewModel.setName("My new name")

        viewModel.renameScenario()

        coVerify(exactly = 1) { mockRenameScenarioUseCase(SCENARIO_ID, true, "My new name") }
        val state = viewModel.uiState.value
        assertTrue(state.isRenamed)
        assertFalse(state.canBeSaved)
    }

    @Test
    fun `renameScenario renames a dumb scenario`() = runTest {
        createViewModel(isSmart = false)
        collectUiState()
        viewModel.setName("My new name")

        viewModel.renameScenario()

        coVerify(exactly = 1) { mockRenameScenarioUseCase(SCENARIO_ID, false, "My new name") }
    }

    @Test
    fun `renameScenario with a blank name does nothing`() = runTest {
        createViewModel()
        collectUiState()
        viewModel.setName("  ")

        viewModel.renameScenario()

        coVerify(exactly = 0) { mockRenameScenarioUseCase(any(), any(), any()) }
        assertFalse(viewModel.uiState.value.isRenamed)
    }

    @Test
    fun `renameScenario with the current name does nothing`() = runTest {
        createViewModel()
        collectUiState()

        viewModel.renameScenario()

        coVerify(exactly = 0) { mockRenameScenarioUseCase(any(), any(), any()) }
        assertFalse(viewModel.uiState.value.isRenamed)
    }

    @Test
    fun `scenario can't be renamed twice while it is renamed`() = runTest {
        val rename = CompletableDeferred<Unit>()
        coEvery { mockRenameScenarioUseCase(any(), any(), any()) } coAnswers { rename.await() }
        createViewModel()
        collectUiState()
        viewModel.setName("My new name")

        viewModel.renameScenario()
        val renamingState = viewModel.uiState.value
        viewModel.renameScenario()

        assertFalse(renamingState.canBeSaved)
        assertFalse(renamingState.isRenamed)
        coVerify(exactly = 1) { mockRenameScenarioUseCase(any(), any(), any()) }

        rename.complete(Unit)
        assertTrue(viewModel.uiState.value.isRenamed)
    }

    @Test
    fun `duplicate name of another scenario is in error and can't be saved`() = runTest {
        smartScenariosFlow.value = listOf(
            Scenario(id = Identifier(databaseId = 1), name = "Other", detectionQuality = 1200),
            Scenario(id = Identifier(databaseId = SCENARIO_ID), name = CURRENT_NAME, detectionQuality = 1200),
        )
        createViewModel()
        collectUiState()

        viewModel.setName("other")

        val state = viewModel.uiState.value
        assertTrue(state.nameError)
        assertFalse(state.canBeSaved)
    }

    private fun createViewModel(isSmart: Boolean = true) {
        viewModel = ScenarioRenameViewModel(
            savedStateHandle = SavedStateHandle(
                mapOf(
                    "scenarioId" to SCENARIO_ID,
                    "isSmart" to isSmart,
                    "currentName" to CURRENT_NAME,
                )
            ),
            dumbRepository = mockDumbRepository,
            smartRepository = mockSmartRepository,
            renameScenarioUseCase = mockRenameScenarioUseCase,
        )
    }

    private fun TestScope.collectUiState() {
        backgroundScope.launch(testDispatcher) { viewModel.uiState.collect {} }
    }
}

private const val SCENARIO_ID = 42L
private const val CURRENT_NAME = "Scenario name"
