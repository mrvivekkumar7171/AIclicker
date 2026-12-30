package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.counter

import android.content.Context
import android.os.Build

import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugEventOccurrenceCounterState
import com.thesoftmax.aiclicker.core.smart.debugging.domain.usecase.GetDebugOccurrenceAllCounterStateUseCase
import com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase.GetOccurrenceEventUseCase
import com.thesoftmax.aiclicker.feature.overlay.debugging.testEvent
import com.thesoftmax.aiclicker.feature.overlay.debugging.testEventOccurrence
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.DebugReportEventOccurrenceDetailsDestination

import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.Dispatchers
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
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class DebugCounterStateContentViewModelTest {

    private val mockGetOccurrenceEvent: GetOccurrenceEventUseCase = mockk()
    private val mockGetAllCounterState: GetDebugOccurrenceAllCounterStateUseCase = mockk()

    private val occurrence = testEventOccurrence(eventId = EVENT_ID)
    private val countersState = MutableStateFlow<List<DebugEventOccurrenceCounterState>>(emptyList())

    private lateinit var context: Context
    private lateinit var viewModel: DebugCounterStateContentViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        context = RuntimeEnvironment.getApplication()

        coEvery { mockGetOccurrenceEvent(SCENARIO_ID, occurrence) } returns testEvent(id = EVENT_ID)
        every { mockGetAllCounterState(occurrence) } returns countersState

        viewModel = DebugCounterStateContentViewModel(
            context = context,
            destination = DebugReportEventOccurrenceDetailsDestination(scenarioId = SCENARIO_ID, occurrence = occurrence),
            getOccurrenceEvent = mockGetOccurrenceEvent,
            getAllCounterState = mockGetAllCounterState,
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loading before the counters are read`() {
        assertEquals(DebugCounterStateContentUiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `loading when the event doesn't exist anymore`() = runTest {
        coEvery { mockGetOccurrenceEvent(SCENARIO_ID, occurrence) } returns null
        countersState.value = listOf(DebugEventOccurrenceCounterState(counterName = "Level", currentValue = 1.0))
        collectUiState()

        assertEquals(DebugCounterStateContentUiState.Loading, viewModel.uiState.value)
    }

    @Test
    fun `empty without counters`() = runTest {
        collectUiState()

        assertEquals(DebugCounterStateContentUiState.Empty, viewModel.uiState.value)
    }

    @Test
    fun `counters values with the previous value when changed`() = runTest {
        countersState.value = listOf(
            DebugEventOccurrenceCounterState(counterName = "Level", currentValue = 12.0),
            DebugEventOccurrenceCounterState(counterName = "Rewards", currentValue = 126.5, previousValue = 125.0),
        )
        collectUiState()

        assertEquals(
            DebugCounterStateContentUiState.Available(
                listOf(
                    CounterStateItem(counterName = "Level", valueText = "12"),
                    CounterStateItem(counterName = "Rewards", valueText = "125 » 126.5"),
                ),
            ),
            viewModel.uiState.value,
        )
    }

    @Test
    fun `counters values are updated`() = runTest {
        collectUiState()

        countersState.value = listOf(DebugEventOccurrenceCounterState(counterName = "Level", currentValue = 2.0))

        assertEquals(
            DebugCounterStateContentUiState.Available(listOf(CounterStateItem(counterName = "Level", valueText = "2"))),
            viewModel.uiState.value,
        )
    }

    private fun TestScope.collectUiState() {
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect {} }
    }
}

private const val SCENARIO_ID = 10L
private const val EVENT_ID = 1L
