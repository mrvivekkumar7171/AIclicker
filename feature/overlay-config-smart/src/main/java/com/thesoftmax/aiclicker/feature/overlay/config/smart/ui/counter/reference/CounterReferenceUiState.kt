package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.reference

import androidx.annotation.DrawableRes

/**
 * State of the [CounterReferenceDialog].
 *
 * @param references the actions or conditions reading or writing the counter, depending on the dialog type.
 */
data class CounterReferenceUiState(
    val references: List<CounterReferenceUiItem>,
)

/** An action or a condition referencing the counter, and the event containing it. */
data class CounterReferenceUiItem(
    @field:DrawableRes val elementIconRes: Int,
    val elementName: String,
    @field:DrawableRes val eventIconRes: Int,
    val eventName: String,
    val referenceDesc: String,
)
