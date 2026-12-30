package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.counter

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.IEditionState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterReference

import io.mockk.every
import io.mockk.mockk

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetReferencedCountersUseCaseTest {

    private val countersFlow = MutableStateFlow<List<Counter>>(emptyList())
    private val readReferencesFlow = MutableStateFlow<Map<String, Set<CounterReference>>>(emptyMap())
    private val writeReferencesFlow = MutableStateFlow<Map<String, Set<CounterReference>>>(emptyMap())

    private val mockEditionState: IEditionState = mockk()
    private val mockEditionRepository: EditionRepository = mockk()
    private val mockGetReadReferences: GetCounterReadReferencesUseCase = mockk()
    private val mockGetWriteReferences: GetCounterWriteReferencesUseCase = mockk()

    private lateinit var useCase: GetReferencedCountersUseCase

    @Before
    fun setUp() {
        every { mockEditionRepository.editionState } returns mockEditionState
        every { mockEditionState.allEditedCountersFlow } returns countersFlow
        every { mockGetReadReferences() } returns readReferencesFlow
        every { mockGetWriteReferences() } returns writeReferencesFlow

        useCase = GetReferencedCountersUseCase(
            editionRepository = mockEditionRepository,
            getCounterReadReferencesUseCase = mockGetReadReferences,
            getCounterWriteReferencesUseCase = mockGetWriteReferences,
        )
    }

    @Test
    fun `no counters emits empty list`() = runTest {
        readReferencesFlow.value = mapOf(COUNTER_A to references(1))

        assertTrue(useCase().first().isEmpty())
    }

    @Test
    fun `counters are sorted by name`() = runTest {
        countersFlow.value = listOf(counter(COUNTER_B), counter(COUNTER_C), counter(COUNTER_A))

        assertEquals(
            listOf(COUNTER_A, COUNTER_B, COUNTER_C),
            useCase().first().map { it.counter.counterName },
        )
    }

    @Test
    fun `unreferenced counter has no references`() = runTest {
        countersFlow.value = listOf(counter(COUNTER_A))

        val result = useCase().first().single()
        assertTrue(result.readReferences.isEmpty())
        assertTrue(result.writeReferences.isEmpty())
        assertEquals(0, result.referencesCount)
        assertFalse(result.isReferenced)
    }

    @Test
    fun `references are associated with their counter`() = runTest {
        val readRefsA = references(2)
        val writeRefsA = references(1)
        val writeRefsB = references(3)
        countersFlow.value = listOf(counter(COUNTER_A), counter(COUNTER_B))
        readReferencesFlow.value = mapOf(COUNTER_A to readRefsA)
        writeReferencesFlow.value = mapOf(COUNTER_A to writeRefsA, COUNTER_B to writeRefsB)

        val (counterA, counterB) = useCase().first()

        assertEquals(readRefsA, counterA.readReferences)
        assertEquals(writeRefsA, counterA.writeReferences)
        assertEquals(3, counterA.referencesCount)
        assertTrue(counterA.isReferenced)

        assertTrue(counterB.readReferences.isEmpty())
        assertEquals(writeRefsB, counterB.writeReferences)
        assertEquals(3, counterB.referencesCount)
        assertTrue(counterB.isReferenced)
    }

    @Test
    fun `references of a deleted counter are ignored`() = runTest {
        countersFlow.value = listOf(counter(COUNTER_A))
        readReferencesFlow.value = mapOf(COUNTER_B to references(1))

        val result = useCase().first()

        assertEquals(listOf(COUNTER_A), result.map { it.counter.counterName })
        assertFalse(result.single().isReferenced)
    }

    @Test
    fun `emits again when the references change`() = runTest {
        countersFlow.value = listOf(counter(COUNTER_A))
        val flow = useCase()
        assertFalse(flow.first().single().isReferenced)

        writeReferencesFlow.value = mapOf(COUNTER_A to references(1))

        assertTrue(flow.first().single().isReferenced)
    }

    private fun counter(name: String): Counter =
        Counter(counterName = name, defaultValue = 0.0, scenarioId = SCENARIO_ID)

    private fun references(count: Int): Set<CounterReference> =
        List(count) { mockk<CounterReference>() }.toSet()

    private companion object {
        val SCENARIO_ID = Identifier(databaseId = 1L)
        const val COUNTER_A = "counterA"
        const val COUNTER_B = "counterB"
        const val COUNTER_C = "counterC"
    }
}
