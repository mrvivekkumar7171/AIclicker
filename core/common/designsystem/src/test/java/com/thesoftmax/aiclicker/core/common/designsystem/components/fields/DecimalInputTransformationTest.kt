package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DecimalInputTransformationTest {

    @Test
    fun `accepts numbers and partially typed numbers`() {
        listOf("", "0", "42", "42.", "42.5", ".5", "-", "-3", "-3.5").forEach { input ->
            assertTrue(input, input.isDecimalInput(allowNegative = true))
        }
    }

    @Test
    fun `rejects anything that is not a number`() {
        listOf("a", "1a", "1.2.3", "--1", "1-", " 1", "1,5", "1e5", "NaN", "Infinity").forEach { input ->
            assertFalse(input, input.isDecimalInput(allowNegative = true))
        }
    }

    @Test
    fun `rejects minus sign when negative values are not allowed`() {
        listOf("-", "-3", "-3.5").forEach { input ->
            assertFalse(input, input.isDecimalInput(allowNegative = false))
        }
        assertTrue("3.5".isDecimalInput(allowNegative = false))
    }
}
