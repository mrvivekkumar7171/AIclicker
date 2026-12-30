package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.availability

import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.IEditionState

import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class IsEventCopyAvailableUseCaseTest {

    private val allEditedEventsFlow = MutableStateFlow<List<Event>>(emptyList())
    private val eventsCountFlow = MutableStateFlow(0)

    private val mockEditionState: IEditionState = mockk()
    private val mockEditionRepository: EditionRepository = mockk {
        every { editionState } returns mockEditionState
    }
    private val mockSmartRepository: SmartRepository = mockk()

    private lateinit var useCase: IsEventCopyAvailableUseCase

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setUp() {
        every { mockEditionState.allEditedEventsFlow } returns allEditedEventsFlow
        every { mockSmartRepository.eventsCount } returns eventsCountFlow
        useCase = IsEventCopyAvailableUseCase(
            dispatcherIo = UnconfinedTestDispatcher(),
            editionRepository = mockEditionRepository,
            smartRepository = mockSmartRepository,
        )
    }

    @Test
    fun `no edited events and no db events returns false`() = runTest {
        allEditedEventsFlow.value = emptyList()
        eventsCountFlow.value = 0

        assertFalse(useCase().first())
    }

    @Test
    fun `edited events exist returns true`() = runTest {
        allEditedEventsFlow.value = listOf(mockk(relaxed = true))
        eventsCountFlow.value = 0

        assertTrue(useCase().first())
    }

    @Test
    fun `database events exist returns true`() = runTest {
        allEditedEventsFlow.value = emptyList()
        eventsCountFlow.value = 3

        assertTrue(useCase().first())
    }
}
