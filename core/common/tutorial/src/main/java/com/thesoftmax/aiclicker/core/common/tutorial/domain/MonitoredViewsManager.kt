package com.thesoftmax.aiclicker.core.common.tutorial.domain

import android.graphics.Rect

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredViewType

import kotlinx.coroutines.flow.StateFlow

/**
 * The composables monitored by the tutorials, reported by Modifier.tutorialMonitored. They can't be clicked by the
 * tutorials: the tutorial overlay forwards the touches to them, and then calls [notifyClick].
 */
interface MonitoredViewsManager {

    /**
     * Attach or update an element.
     *
     * @param screenPosition the position of the element on the screen, cutout included: the coordinates of the Compose
     * fullscreen overlay.
     * @return true if the element is monitored, false if no tutorial is running.
     */
    fun attach(type: MonitoredViewType, screenPosition: Rect): Boolean

    fun detach(type: MonitoredViewType)

    fun notifyClick(type: MonitoredViewType)

    /** Report the text of an attached text field, for the tutorial steps waiting for a specific input. */
    fun notifyTextChanged(type: MonitoredViewType, text: String)

    fun getViewPosition(type: MonitoredViewType): StateFlow<Rect>?
}
