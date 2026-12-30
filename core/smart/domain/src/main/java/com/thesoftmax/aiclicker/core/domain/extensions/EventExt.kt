package com.thesoftmax.aiclicker.core.domain.extensions

import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event


/** Tells if this event requires screen detection, i.e. has at least one [ScreenCondition]. */
fun Event.hasScreenConditions(): Boolean =
    conditions.any { condition -> condition is ScreenCondition }
