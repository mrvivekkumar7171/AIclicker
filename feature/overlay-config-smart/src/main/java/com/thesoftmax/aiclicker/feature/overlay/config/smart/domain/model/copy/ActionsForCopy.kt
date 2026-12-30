package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy

import com.thesoftmax.aiclicker.core.domain.model.action.Action

data class ActionsForCopy(
    val thisEvent: List<Action>,
    val thisScenario: List<Action>,
    val otherScenario: List<Action>,
)