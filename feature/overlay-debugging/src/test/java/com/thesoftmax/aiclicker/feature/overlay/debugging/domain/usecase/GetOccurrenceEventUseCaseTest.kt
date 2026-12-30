package com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase

import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportHoldReleaseReason
import com.thesoftmax.aiclicker.feature.overlay.debugging.testEvent
import com.thesoftmax.aiclicker.feature.overlay.debugging.testEventOccurrence
import com.thesoftmax.aiclicker.feature.overlay.debugging.testHeldEventCheck

import io.mockk.coEvery
import io.mockk.mockk

import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class GetOccurrenceEventUseCaseTest {

    private val mockSmartRepository: SmartRepository = mockk()

    private val event = testEvent(id = 1L)

    private lateinit var useCase: GetOccurrenceEventUseCase

    @Before
    fun setUp() {
        coEvery { mockSmartRepository.getEvents(SCENARIO_ID) } returns listOf(testEvent(id = 2L), event, testEvent(id = 3L))

        useCase = GetOccurrenceEventUseCase(mockSmartRepository)
    }

    @Test
    fun `event of an occurrence`() = runTest {
        assertEquals(event, useCase(SCENARIO_ID, testEventOccurrence(eventId = 1L)))
    }

    @Test
    fun `event of a held event check`() = runTest {
        val occurrence = testHeldEventCheck(eventId = 1L, releaseReason = DebugReportHoldReleaseReason.UNFULFILLED)

        assertEquals(event, useCase(SCENARIO_ID, occurrence))
    }

    @Test
    fun `null when the event doesn't exist anymore`() = runTest {
        assertNull(useCase(SCENARIO_ID, testEventOccurrence(eventId = 42L)))
    }
}

private const val SCENARIO_ID = 10L
