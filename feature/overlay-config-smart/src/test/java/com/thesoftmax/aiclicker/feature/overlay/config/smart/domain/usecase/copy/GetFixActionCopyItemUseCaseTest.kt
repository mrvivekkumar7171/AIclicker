package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.Pause
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.ItemWithMissingReferences
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references.GetActionMissingReferencesUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.GetActionUiItemUseCase

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class GetFixActionCopyItemUseCaseTest {

    private val mockGetActionMissingReferences: GetActionMissingReferencesUseCase = mockk()
    private val mockGetActionUiItem: GetActionUiItemUseCase = mockk()

    private val useCase = GetFixActionCopyItemUseCase(mockGetActionMissingReferences, mockGetActionUiItem)

    private val action = Pause(
        id = Identifier(databaseId = 1L),
        eventId = Identifier(databaseId = 10L),
        name = "pause",
        priority = 0,
        pauseDuration = 500L,
    )
    private val uiAction: ActionUiItem = mockk()

    @Test
    fun `action without missing references is valid`() = runTest {
        mockMissingReferences(emptyList())
        every { mockGetActionUiItem(action, null, false) } returns uiAction

        val item = useCase(action, emptyList())

        assertSame(uiAction, item.uiAction)
        assertTrue(item.missingReferences.isEmpty())
        assertTrue(item.isValidForCopy)
    }

    @Test
    fun `action with missing references is displayed in error`() = runTest {
        val missing = listOf(MissingCopyReference.CounterReference(name = "counter"))
        mockMissingReferences(missing)
        every { mockGetActionUiItem(action, null, true) } returns uiAction

        val item = useCase(action, emptyList())

        assertSame(uiAction, item.uiAction)
        assertEquals(missing, item.missingReferences)
        assertFalse(item.isValidForCopy)
    }

    @Test
    fun `references are resolved against the copied events and described with the parent`() = runTest {
        val eventsToCopy: List<Event> = listOf(mockk())
        val parent: Event = mockk()
        mockMissingReferences(emptyList())
        every { mockGetActionUiItem(action, parent, false) } returns uiAction

        useCase(action, eventsToCopy, parent)

        coVerify { mockGetActionMissingReferences(action, eventsToCopy) }
        verify { mockGetActionUiItem(action, parent, false) }
    }

    private fun mockMissingReferences(missing: List<MissingCopyReference>) {
        coEvery { mockGetActionMissingReferences(action, any()) } returns
                ItemWithMissingReferences.ActionItem(action, missing)
    }
}
