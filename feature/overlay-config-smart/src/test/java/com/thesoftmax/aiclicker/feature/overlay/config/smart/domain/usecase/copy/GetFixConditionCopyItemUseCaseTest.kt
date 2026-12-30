package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.ItemWithMissingReferences
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references.GetConditionMissingReferencesUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getConditionIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.condition.FixConditionCopyItem

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GetFixConditionCopyItemUseCaseTest {

    private val mockGetConditionMissingReferences: GetConditionMissingReferencesUseCase = mockk()

    private val useCase = GetFixConditionCopyItemUseCase(mockGetConditionMissingReferences)

    private val condition = TriggerCondition.OnTimerReached(
        id = Identifier(databaseId = 1L),
        eventId = Identifier(databaseId = 10L),
        priority = 0,
        name = "timer",
        durationMs = 500L,
        restartWhenReached = false,
    )

    @Test
    fun `condition without missing references is valid`() {
        mockMissingReferences(emptyList())

        assertEquals(
            FixConditionCopyItem(
                id = condition.id,
                icon = condition.getConditionIconRes(),
                name = "timer",
                missingReferences = emptyList(),
            ),
            useCase(condition),
        )
        assertTrue(useCase(condition).isValidForCopy)
    }

    @Test
    fun `condition with missing references is not valid`() {
        val missing = listOf(MissingCopyReference.CounterReference(name = "counter"))
        mockMissingReferences(missing)

        val item = useCase(condition)

        assertEquals(missing, item.missingReferences)
        assertFalse(item.isValidForCopy)
    }

    @Test
    fun `references are resolved against the copied events`() {
        val eventsToCopy: List<Event> = listOf(mockk())
        mockMissingReferences(emptyList())

        useCase(condition, eventsToCopy)

        verify { mockGetConditionMissingReferences(condition, eventsToCopy) }
    }

    @Test
    fun `references are resolved against no events by default`() {
        mockMissingReferences(emptyList())

        useCase(condition)

        verify { mockGetConditionMissingReferences(condition, emptyList()) }
    }

    private fun mockMissingReferences(missing: List<MissingCopyReference>) {
        every { mockGetConditionMissingReferences(condition, any()) } returns
                ItemWithMissingReferences.ConditionItem(condition, missing)
    }
}
