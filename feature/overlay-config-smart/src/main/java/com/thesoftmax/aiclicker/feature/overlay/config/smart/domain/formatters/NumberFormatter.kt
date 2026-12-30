package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue

import java.math.BigDecimal
import java.math.RoundingMode


fun Double.toNaturalDisplayString(maxFractionDigits: Int? = null): String {
    if (!isFinite()) return toString()

    val value = maxFractionDigits
        ?.let { BigDecimal.valueOf(this).setScale(it, RoundingMode.HALF_UP) }
        ?: BigDecimal.valueOf(this)

    return value.stripTrailingZeros().toPlainString()
}
fun CounterOperationValue.toNaturalDisplayString(): String =
    when (this) {
        is CounterOperationValue.Counter -> counterName
        is CounterOperationValue.Number -> value.toNaturalDisplayString()
        is CounterOperationValue.Condition -> "?"
    }
