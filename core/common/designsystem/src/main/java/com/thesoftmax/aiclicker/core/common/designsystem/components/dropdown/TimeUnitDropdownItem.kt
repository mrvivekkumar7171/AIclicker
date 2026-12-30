package com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.designsystem.R

import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

/** @param unitMs the duration of one of this unit, in milliseconds. */
sealed class TimeUnitDropdownItem(@StringRes title: Int, val unitMs: Long) : DropdownItem(title) {
    data object Milliseconds : TimeUnitDropdownItem(R.string.ds_dropdown_label_time_unit_ms, 1L)
    data object Seconds : TimeUnitDropdownItem(R.string.ds_dropdown_label_time_unit_s, 1.seconds.inWholeMilliseconds)
    data object Minutes : TimeUnitDropdownItem(R.string.ds_dropdown_label_time_unit_min, 1.minutes.inWholeMilliseconds)
    data object Hours : TimeUnitDropdownItem(R.string.ds_dropdown_label_time_unit_h, 1.hours.inWholeMilliseconds)
}

/** All time units, from the smallest to the largest. Use a sub list of it to restrict the units visible to the user. */
val timeUnitDropdownItems: List<TimeUnitDropdownItem> =
    listOf(
        TimeUnitDropdownItem.Milliseconds,
        TimeUnitDropdownItem.Seconds,
        TimeUnitDropdownItem.Minutes,
        TimeUnitDropdownItem.Hours,
    )

fun Long?.toDurationMs(unit: TimeUnitDropdownItem): Long =
    if (this == null) -1 else this * unit.unitMs

/**
 * Find the largest unit of [units] expressing this duration without decimals.
 *
 * @param units the units visible to the user. Must not be empty.
 * @return the largest unit of [units] dividing this duration, or the smallest one of [units] if there is none.
 */
fun Long?.findAppropriateTimeUnit(units: List<TimeUnitDropdownItem> = timeUnitDropdownItems): TimeUnitDropdownItem {
    val sortedUnits = units.sortedBy { it.unitMs }
    if (this == null || this <= 0L) return sortedUnits.first()

    return sortedUnits.lastOrNull { unit -> this % unit.unitMs == 0L } ?: sortedUnits.first()
}

fun TimeUnitDropdownItem.formatDuration(durationMs: Long): String =
    (durationMs / unitMs).toString()
