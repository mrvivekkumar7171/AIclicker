package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.common

import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.maxLengthReject
import androidx.compose.foundation.text.input.then

import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.digits

/** Restricts a text field to at most [maxLength] digits. */
internal fun digitsWithMaxLength(maxLength: Int): InputTransformation =
    InputTransformation.digits().then(InputTransformation.maxLengthReject(maxLength))

/** @return the user input as an Int capped at [max]. Empty or invalid input is kept as 0 to display the field error. */
internal fun String.toBoundedInt(max: Int): Int =
    toIntOrNull()?.coerceAtMost(max) ?: 0

/** @return the user input as a Long capped at [max]. Empty or invalid input is kept as 0 to display the field error. */
internal fun String.toBoundedLong(max: Long): Long =
    toLongOrNull()?.coerceAtMost(max) ?: 0
