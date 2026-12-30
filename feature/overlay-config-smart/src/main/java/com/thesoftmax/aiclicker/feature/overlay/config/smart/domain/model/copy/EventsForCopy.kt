package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy

import com.thesoftmax.aiclicker.core.domain.model.event.Event

data class EventsForCopy(
    val thisScenario: List<Event>,
    val otherScenario: List<Event>,
)