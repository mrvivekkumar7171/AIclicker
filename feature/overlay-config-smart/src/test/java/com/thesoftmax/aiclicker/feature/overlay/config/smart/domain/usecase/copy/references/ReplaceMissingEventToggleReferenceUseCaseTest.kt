package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.Pause
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.EventToggle
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.ToggleTarget

import android.util.Log

import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class ReplaceMissingEventToggleReferenceUseCaseTest {

    private lateinit var useCase: ReplaceMissingEventToggleReferenceUseCase

    @Before
    fun setUp() {
        mockkStatic(Log::class)
        every { Log.e(any(), any()) } returns 0
        useCase = ReplaceMissingEventToggleReferenceUseCase()
    }

    @Test
    fun `replace event toggles in toggle event action`() {
        val action = toggleEvent(toggles = listOf(eventToggle(toggleTargetId = OLD_EVENT_ID)))
        val replacementToggle = eventToggle(toggleTargetId = NEW_EVENT_ID)

        val result = useCase(action, listOf(replacementToggle)) as ToggleEvent
        assertEquals(listOf(replacementToggle), result.eventToggles)
    }

    @Test
    fun `replacement toggles replaces full list not just one toggle`() {
        val toggle1 = eventToggle(toggleTargetId = OLD_EVENT_ID)
        val toggle2 = eventToggle(toggleTargetId = Identifier(databaseId = 99L))
        val action = toggleEvent(toggles = listOf(toggle1, toggle2))
        val newToggle = eventToggle(toggleTargetId = NEW_EVENT_ID)

        val result = useCase(action, listOf(newToggle)) as ToggleEvent
        assertEquals(listOf(newToggle), result.eventToggles)
    }

    @Test
    fun `replacement contains both target kinds`() {
        val action = toggleEvent(toggles = listOf(
            eventToggle(toggleTargetId = OLD_EVENT_ID),
            eventToggle(toggleTargetId = GROUP_ID, target = ToggleTarget.EVENT_GROUP),
        ))
        val newEventToggle = eventToggle(toggleTargetId = NEW_EVENT_ID)
        val newGroupToggle = eventToggle(toggleTargetId = NEW_GROUP_ID, target = ToggleTarget.EVENT_GROUP)

        val result = useCase(action, listOf(newGroupToggle, newEventToggle)) as ToggleEvent
        assertEquals(listOf(newGroupToggle, newEventToggle), result.eventToggles)
    }

    @Test
    fun `non-toggle-event action returns null`() {
        val pause = mockk<Pause>(relaxed = true)

        assertNull(useCase(pause, emptyList()))
    }

    private fun eventToggle(toggleTargetId: Identifier?, target: ToggleTarget = ToggleTarget.EVENT) = EventToggle(
        id = Identifier(databaseId = 1L),
        actionId = ACTION_ID,
        toggleTarget = target,
        toggleTargetId = toggleTargetId,
        toggleType = ToggleEvent.ToggleType.ENABLE,
    )

    private fun toggleEvent(toggles: List<EventToggle>) = ToggleEvent(
        id = ACTION_ID,
        eventId = EVENT_ID,
        priority = 0,
        toggleAll = false,
        eventToggles = toggles,
    )

    private companion object {
        val ACTION_ID = Identifier(databaseId = 1L)
        val EVENT_ID = Identifier(databaseId = 10L)
        val OLD_EVENT_ID = Identifier(databaseId = 30L)
        val NEW_EVENT_ID = Identifier(databaseId = 31L)
        val GROUP_ID = Identifier(databaseId = 40L)
        val NEW_GROUP_ID = Identifier(databaseId = 41L)
    }
}
