package com.thesoftmax.aiclicker.core.common.designsystem.components.text

import androidx.annotation.PluralsRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.pluralStringResource

import java.text.NumberFormat

/** @param plurals the resource to format, with the text of the count as only argument. */
@Composable
fun countText(@PluralsRes plurals: Int, count: Long): String =
    pluralStringResource(plurals, count.coerceAtMost(Int.MAX_VALUE.toLong()).toInt(), numberText(count))

/** The [number] with the digits and the grouping of the current locale. */
@Composable
fun numberText(number: Long): String =
    NumberFormat.getIntegerInstance(LocalConfiguration.current.locales[0]).format(number)
