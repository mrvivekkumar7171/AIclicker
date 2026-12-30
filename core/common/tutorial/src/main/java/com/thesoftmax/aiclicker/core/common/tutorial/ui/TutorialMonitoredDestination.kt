package com.thesoftmax.aiclicker.core.common.tutorial.ui

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredOverlayType

/**
 * An [OverlayDestination] the tutorials can wait for: a step with a
 * [com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStepStartCondition.MonitoredOverlayDisplayed]
 * start condition starts once a destination of its [monitoredOverlayType] is on top of the back stack.
 */
interface TutorialMonitoredDestination : OverlayDestination {
    val monitoredOverlayType: MonitoredOverlayType
}

internal val OverlayDestination?.monitoredOverlayType: MonitoredOverlayType?
    get() = (this as? TutorialMonitoredDestination)?.monitoredOverlayType
