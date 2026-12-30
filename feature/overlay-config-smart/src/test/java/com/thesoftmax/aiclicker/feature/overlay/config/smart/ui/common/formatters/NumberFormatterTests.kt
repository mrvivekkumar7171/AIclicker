package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.formatters

import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toNaturalDisplayString

import org.junit.Assert.assertEquals
import org.junit.Test

class NumberFormatterTests {

    @Test
    fun wholeNumber_removesUselessDecimal() {
        assertEquals("1", 1.0.toNaturalDisplayString())
    }

    @Test
    fun zero_removesUselessDecimal() {
        assertEquals("0", 0.0.toNaturalDisplayString())
    }

    @Test
    fun negativeWholeNumber_removesUselessDecimal() {
        assertEquals("-5", (-5.0).toNaturalDisplayString())
    }

    @Test
    fun decimalValue_keepsMeaningfulDecimal() {
        assertEquals("1.25", 1.25.toNaturalDisplayString())
    }

    @Test
    fun trailingZeroDecimal_removesOnlyUselessZero() {
        assertEquals("1.5", 1.50.toNaturalDisplayString())
    }

    @Test
    fun longDecimal_keepsMeaningfulDecimals() {
        assertEquals("1.234567", 1.234567.toNaturalDisplayString())
    }

    @Test
    fun maxFractionDigits_keepsNaturalDisplayAfterRounding() {
        assertEquals("1.23", 1.234.toNaturalDisplayString(maxFractionDigits = 2))
        assertEquals("1.2", 1.20.toNaturalDisplayString(maxFractionDigits = 2))
        assertEquals("1", 1.0.toNaturalDisplayString(maxFractionDigits = 2))
    }

    @Test
    fun counterOperationNumber_formatsWrappedNumber() {
        assertEquals("1.5", CounterOperationValue.Number(1.50).toNaturalDisplayString())
    }

    @Test
    fun counterOperationCounter_keepsCounterName() {
        assertEquals("Counter A", CounterOperationValue.Counter("Counter A").toNaturalDisplayString())
    }
}
