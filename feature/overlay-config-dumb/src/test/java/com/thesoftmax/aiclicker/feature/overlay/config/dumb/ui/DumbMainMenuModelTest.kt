package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui

import android.content.Context
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.getRevenueNavigator
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.dumb.engine.DumbEngine
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.DumbEditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu.DumbMainMenuModel
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu.DumbMainMenuUiState

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalCoroutinesApi::class)
class DumbMainMenuModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val isRunning = MutableStateFlow(false)
    private val dumbScenario = MutableStateFlow<DumbScenario?>(null)
    private val isEditionSynchronized = MutableStateFlow(true)

    private val mockContext: Context = mockk()
    private val mockRevenueNavigator: RevenueNavigator = mockk(relaxed = true)
    private val mockRevenueRepository: IRevenueRepository = mockk(relaxed = true) {
        every { tryAutoActivateAdFreeForPlayback() } returns true
    }
    private val mockDumbEngine: DumbEngine = mockk(relaxed = true) {
        every { isRunning } returns this@DumbMainMenuModelTest.isRunning
        every { dumbScenario } returns this@DumbMainMenuModelTest.dumbScenario
    }
    private val mockDumbEditionRepository: DumbEditionRepository = mockk(relaxed = true) {
        every { isEditionSynchronized } returns this@DumbMainMenuModelTest.isEditionSynchronized
    }

    private lateinit var viewModel: DumbMainMenuModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        mockkStatic(Context::getRevenueNavigator)
        every { any<Context>().getRevenueNavigator() } returns mockRevenueNavigator
        viewModel = DumbMainMenuModel(mockDumbEditionRepository, mockDumbEngine, mockRevenueRepository)
    }

    @After
    fun tearDown() {
        unmockkStatic(Context::getRevenueNavigator)
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_playButtonEnabled_whenScenarioValidAndSynchronized() {
        dumbScenario.value = mockScenario(isValid = true)

        assertEquals(DumbMainMenuUiState(isPlaying = false, isPlayButtonEnabled = true), viewModel.uiState.value)
    }

    @Test
    fun uiState_playButtonDisabled_whenNoScenario() {
        assertEquals(DumbMainMenuUiState(isPlaying = false, isPlayButtonEnabled = false), viewModel.uiState.value)
    }

    @Test
    fun uiState_playButtonDisabled_whenScenarioInvalid() {
        dumbScenario.value = mockScenario(isValid = false)

        assertFalse(viewModel.uiState.value!!.isPlayButtonEnabled)
    }

    @Test
    fun uiState_playButtonDisabled_whenEditionNotSynchronized() {
        dumbScenario.value = mockScenario(isValid = true)
        isEditionSynchronized.value = false

        assertFalse(viewModel.uiState.value!!.isPlayButtonEnabled)
    }

    @Test
    fun uiState_isPlaying_followsEngine() {
        isRunning.value = true

        assertTrue(viewModel.uiState.value!!.isPlaying)
    }

    @Test
    fun toggleScenarioPlay_startsScenario_whenNotRunningAndAdFreeActive() {
        viewModel.toggleScenarioPlay(mockContext)

        verify(exactly = 1) { mockDumbEngine.startDumbScenario() }
        verify(exactly = 0) { mockDumbEngine.stopDumbScenario() }
        verify(exactly = 0) { mockRevenueNavigator.startPaywallActivity(any()) }
    }

    @Test
    fun toggleScenarioPlay_opensSubscription_whenNotRunningAndAdFreeInactive() {
        every { mockRevenueRepository.tryAutoActivateAdFreeForPlayback() } returns false

        viewModel.toggleScenarioPlay(mockContext)

        verify(exactly = 1) { mockRevenueNavigator.startPaywallActivity(mockContext) }
        verify(exactly = 0) { mockDumbEngine.startDumbScenario() }
    }

    @Test
    fun toggleScenarioPlay_stopsScenario_whenRunning() {
        isRunning.value = true

        viewModel.toggleScenarioPlay(mockContext)

        verify(exactly = 1) { mockDumbEngine.stopDumbScenario() }
        verify(exactly = 0) { mockDumbEngine.startDumbScenario() }
        verify(exactly = 0) { mockRevenueNavigator.startPaywallActivity(any()) }
    }

    @Test
    fun stopScenarioPlay_stopsAndReturnsTrue_whenRunning() {
        isRunning.value = true

        assertTrue(viewModel.stopScenarioPlay())
        verify(exactly = 1) { mockDumbEngine.stopDumbScenario() }
    }

    @Test
    fun stopScenarioPlay_returnsFalse_whenNotRunning() {
        assertFalse(viewModel.stopScenarioPlay())
        verify(exactly = 0) { mockDumbEngine.stopDumbScenario() }
    }

    @Test
    fun startScenarioEdition_startsEditionOfEngineScenario() {
        dumbScenario.value = mockScenario(isValid = true)
        coEvery { mockDumbEditionRepository.startEdition(SCENARIO_DB_ID) } returns true
        val editionStarted = CountDownLatch(1)

        viewModel.startScenarioEdition { editionStarted.countDown() }

        assertTrue(editionStarted.await(1, TimeUnit.SECONDS))
        coVerify(exactly = 1) { mockDumbEditionRepository.startEdition(SCENARIO_DB_ID) }
    }

    @Test
    fun startScenarioEdition_doesNothing_whenNoScenario() {
        viewModel.startScenarioEdition {}

        coVerify(exactly = 0) { mockDumbEditionRepository.startEdition(any()) }
    }

    @Test
    fun saveScenarioChanges_savesEditions() {
        viewModel.saveScenarioChanges()

        coVerify(exactly = 1, timeout = 1000) { mockDumbEditionRepository.saveEditions() }
    }

    @Test
    fun cancelScenarioChanges_stopsEdition() {
        viewModel.cancelScenarioChanges()

        verify(exactly = 1) { mockDumbEditionRepository.stopEdition() }
    }

    private fun mockScenario(isValid: Boolean): DumbScenario = mockk {
        every { isValid() } returns isValid
        every { id } returns Identifier(databaseId = SCENARIO_DB_ID)
    }
}

private const val SCENARIO_DB_ID = 42L
