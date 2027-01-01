package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.creation

import android.content.Context

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserBillingState
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.CreateScenarioUseCase

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs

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

@OptIn(ExperimentalCoroutinesApi::class)
class ScenarioCreationViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val userBillingStateFlow = MutableStateFlow(UserBillingState.AD_REQUESTED)
    private val dumbScenariosFlow = MutableStateFlow<List<DumbScenario>>(emptyList())
    private val smartScenariosFlow = MutableStateFlow<List<Scenario>>(emptyList())

    private val mockContext: Context = mockk(relaxed = true)
    private val mockRevenueRepository: IRevenueRepository = mockk()
    private val mockDumbRepository: IDumbRepository = mockk()
    private val mockSmartRepository: SmartRepository = mockk()
    private val mockCreateScenarioUseCase: CreateScenarioUseCase = mockk()

    private lateinit var viewModel: ScenarioCreationViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)

        every { mockRevenueRepository.userBillingState } returns userBillingStateFlow
        every { mockDumbRepository.dumbScenarios } returns dumbScenariosFlow
        every { mockSmartRepository.scenarios } returns smartScenariosFlow
        coEvery { mockCreateScenarioUseCase(any(), any(), any()) } just runs

        viewModel = ScenarioCreationViewModel(
            mockContext,
            mockRevenueRepository,
            mockDumbRepository,
            mockSmartRepository,
            mockCreateScenarioUseCase,
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is a smart scenario with smart_scenario name`() {
        val state = viewModel.uiState.value

        assertEquals(BASE_NAME_SMART, state.name)
        assertFalse(state.nameError)
        assertEquals(ScenarioType.SMART, state.selectedType)
        assertTrue(state.canBeSaved)
        assertFalse(state.isCreated)
    }

    @Test
    fun `default name increments sequentially when base name exists`() = runTest {
        smartScenariosFlow.value = listOf(
            smartScenario(1, "smart_scenario"),
            smartScenario(2, "smart_scenario_1"),
        )
        dumbScenariosFlow.value = listOf(dumbScenario(3, "simple_scenario"))
        collectUiState()

        assertEquals("smart_scenario_2", viewModel.uiState.value.name)

        viewModel.setSelectedType(ScenarioType.DUMB)
        assertEquals("simple_scenario_1", viewModel.uiState.value.name)
    }

    @Test
    fun `duplicate name is in error and cannot be saved`() = runTest {
        smartScenariosFlow.value = listOf(smartScenario(1, "Existing"))
        collectUiState()

        viewModel.setName("  existing ")

        val state = viewModel.uiState.value
        assertTrue(state.nameError)
        assertFalse(state.canBeSaved)

        viewModel.createScenario()
        coVerify(exactly = 0) { mockCreateScenarioUseCase(any(), any(), any()) }
    }

    @Test
    fun `paid limitation warning is shown when pro mode is not purchased`() = runTest {
        collectUiState()

        assertTrue(viewModel.uiState.value.showPaidLimitationWarning)
    }

    @Test
    fun `paid limitation warning is hidden when pro mode is purchased`() = runTest {
        collectUiState()
        userBillingStateFlow.value = UserBillingState.PURCHASED

        assertFalse(viewModel.uiState.value.showPaidLimitationWarning)
    }

    @Test
    fun `setName updates the name and stops auto-updating on type switch`() = runTest {
        collectUiState()
        viewModel.setName("My scenario")
        viewModel.setSelectedType(ScenarioType.DUMB)

        assertEquals("My scenario", viewModel.uiState.value.name)
    }

    @Test
    fun `empty name is in error and can't be saved`() = runTest {
        collectUiState()
        viewModel.setName("")

        val state = viewModel.uiState.value
        assertTrue(state.nameError)
        assertFalse(state.canBeSaved)
    }

    @Test
    fun `setSelectedType updates the selected type`() = runTest {
        collectUiState()
        viewModel.setSelectedType(ScenarioType.DUMB)

        assertEquals(ScenarioType.DUMB, viewModel.uiState.value.selectedType)
    }

    @Test
    fun `createScenario creates the scenario with the selected values`() = runTest {
        collectUiState()
        viewModel.setName("My scenario")
        viewModel.setSelectedType(ScenarioType.DUMB)

        viewModel.createScenario()

        coVerify(exactly = 1) { mockCreateScenarioUseCase(mockContext, "My scenario", ScenarioType.DUMB) }
        val state = viewModel.uiState.value
        assertTrue(state.isCreated)
        assertFalse(state.canBeSaved)
    }

    @Test
    fun `createScenario with an empty name does nothing`() = runTest {
        collectUiState()
        viewModel.setName("")

        viewModel.createScenario()

        coVerify(exactly = 0) { mockCreateScenarioUseCase(any(), any(), any()) }
        assertFalse(viewModel.uiState.value.isCreated)
    }

    @Test
    fun `scenario can't be saved twice while it is created`() = runTest {
        val creation = CompletableDeferred<Unit>()
        coEvery { mockCreateScenarioUseCase(any(), any(), any()) } coAnswers { creation.await() }
        collectUiState()

        viewModel.createScenario()
        val creatingState = viewModel.uiState.value
        viewModel.createScenario()

        assertFalse(creatingState.canBeSaved)
        assertFalse(creatingState.isCreated)
        coVerify(exactly = 1) { mockCreateScenarioUseCase(any(), any(), any()) }

        creation.complete(Unit)
        assertTrue(viewModel.uiState.value.isCreated)
    }

    private fun smartScenario(id: Long, name: String): Scenario =
        Scenario(id = Identifier(databaseId = id), name = name, detectionQuality = 1200)

    private fun dumbScenario(id: Long, name: String): DumbScenario =
        DumbScenario(
            id = Identifier(databaseId = id),
            name = name,
            dumbActions = emptyList(),
            repeatCount = 1,
            isRepeatInfinite = false,
            maxDurationMin = 1,
            isDurationInfinite = false,
            randomize = true,
        )

    private fun TestScope.collectUiState() {
        backgroundScope.launch(testDispatcher) { viewModel.uiState.collect {} }
    }
}
