package com.thesoftmax.aiclicker.core.base.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UniqueNameGeneratorTest {

    @Test
    fun `returns baseName when not in existingNames`() {
        assertEquals("event", UniqueNameGenerator.nextUniqueName("event", emptyList()))
        assertEquals("event", UniqueNameGenerator.nextUniqueName("event", listOf("other")))
    }

    @Test
    fun `appends sequential index when baseName already exists`() {
        assertEquals("event_1", UniqueNameGenerator.nextUniqueName("event", listOf("event")))
        assertEquals("event_2", UniqueNameGenerator.nextUniqueName("event", listOf("event", "event_1")))
        assertEquals("event_1", UniqueNameGenerator.nextUniqueName("event", listOf("event", "event_2")))
    }

    @Test
    fun `nextUniqueName is case insensitive and trims`() {
        assertEquals("event_1", UniqueNameGenerator.nextUniqueName("event", listOf("  EVENT  ")))
        assertEquals("event_2", UniqueNameGenerator.nextUniqueName("event", listOf("Event", "EVENT_1")))
    }

    @Test
    fun `isUnique checks case insensitively and respects excludeName`() {
        val existing = listOf("alpha", "beta")
        assertTrue(UniqueNameGenerator.isUnique("gamma", existing))
        assertFalse(UniqueNameGenerator.isUnique(" ALPHA ", existing))
        assertTrue(UniqueNameGenerator.isUnique("alpha", existing, excludeName = "Alpha"))
        assertFalse(UniqueNameGenerator.isUnique("beta", existing, excludeName = "alpha"))
    }
}
