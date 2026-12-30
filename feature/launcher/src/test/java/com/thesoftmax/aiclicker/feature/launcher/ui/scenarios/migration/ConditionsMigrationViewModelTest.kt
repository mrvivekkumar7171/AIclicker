package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.migration

import com.thesoftmax.aiclicker.core.domain.SmartRepository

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
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ConditionsMigrationViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val legacyConditionsCountFlow = MutableStateFlow(CONDITIONS_COUNT)
    private val mockSmartRepository: SmartRepository = mockk()

    private lateinit var viewModel: ConditionsMigrationViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { mockSmartRepository.legacyConditionsCount } returns legacyConditionsCountFlow
        coEvery { mockSmartRepository.migrateLegacyImageConditions() } returns true

        viewModel = ConditionsMigrationViewModel(
            ioDispatcher = testDispatcher,
            smartRepository = mockSmartRepository,
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is not started with the legacy conditions count`() = runTest {
        collectUiState()

        assertEquals(
            ConditionsMigrationUiState(MigrationState.NOT_STARTED, CONDITIONS_COUNT),
            viewModel.uiState.value,
        )
    }

    @Test
    fun `conditions count follows the repository`() = runTest {
        collectUiState()

        legacyConditionsCountFlow.value = 3

        assertEquals(3, viewModel.uiState.value.conditionsCount)
    }

    @Test
    fun `migration is started until the repository returns`() = runTest {
        val migration = CompletableDeferred<Boolean>()
        coEvery { mockSmartRepository.migrateLegacyImageConditions() } coAnswers { migration.await() }
        collectUiState()

        viewModel.startMigration()
        assertEquals(MigrationState.STARTED, viewModel.uiState.value.migrationState)

        migration.complete(true)
        assertEquals(MigrationState.FINISHED, viewModel.uiState.value.migrationState)
    }

    @Test
    fun `successful migration is finished`() = runTest {
        collectUiState()

        viewModel.startMigration()

        coVerify(exactly = 1) { mockSmartRepository.migrateLegacyImageConditions() }
        assertEquals(MigrationState.FINISHED, viewModel.uiState.value.migrationState)
    }

    @Test
    fun `failed migration is finished with error`() = runTest {
        coEvery { mockSmartRepository.migrateLegacyImageConditions() } returns false
        collectUiState()

        viewModel.startMigration()

        assertEquals(MigrationState.FINISHED_WITH_ERROR, viewModel.uiState.value.migrationState)
    }

    @Test
    fun `migration can't be started twice`() = runTest {
        val migration = CompletableDeferred<Boolean>()
        coEvery { mockSmartRepository.migrateLegacyImageConditions() } coAnswers { migration.await() }
        collectUiState()

        viewModel.startMigration()
        viewModel.startMigration()
        migration.complete(true)
        viewModel.startMigration()

        coVerify(exactly = 1) { mockSmartRepository.migrateLegacyImageConditions() }
    }

    private fun TestScope.collectUiState() {
        backgroundScope.launch(testDispatcher) { viewModel.uiState.collect {} }
    }
}

private const val CONDITIONS_COUNT = 12
