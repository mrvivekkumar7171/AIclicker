package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.event

import com.thesoftmax.aiclicker.core.domain.model.event.Event

data class UiEvent(
    val event: Event,
    val name: String,
    val conditionsCountText: String,
    val actionsCountText: String,
    val haveError: Boolean,
)

fun Event.toUiEvent(inError: Boolean): UiEvent =
    UiEvent(
        event = this,
        name = name,
        conditionsCountText = conditions.size.toString(),
        actionsCountText = actions.size.toString(),
        haveError = inError,
    )
