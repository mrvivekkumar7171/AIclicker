package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition

data class ConditionsForCopy<T: Condition>(
    val thisEvent: List<T>,
    val thisScenario: List<T>,
    val otherScenario: List<T>,
)