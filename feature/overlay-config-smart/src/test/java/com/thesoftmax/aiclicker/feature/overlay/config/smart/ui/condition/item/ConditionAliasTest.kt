package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import org.junit.Assert.assertEquals
import org.junit.Test

class ConditionAliasTest {

    @Test
    fun `first round is a single letter`() {
        assertEquals("A", conditionAlias(0))
        assertEquals("B", conditionAlias(1))
        assertEquals("Z", conditionAlias(25))
    }

    @Test
    fun `following rounds are suffixed by their number`() {
        assertEquals("A1", conditionAlias(26))
        assertEquals("B1", conditionAlias(27))
        assertEquals("Z1", conditionAlias(51))
        assertEquals("A2", conditionAlias(52))
    }
}
