package com.thesoftmax.aiclicker.feature.notifications

import com.thesoftmax.aiclicker.feature.notifications.model.ServiceNotificationAction

interface ServiceNotificationListener {
    fun onPlay(): Unit?
    fun onPause(): Unit?
    fun onShow(): Unit?
    fun onHide(): Unit?
    fun onShowScenarios(): Unit?
    fun onStop(): Unit?
}

internal fun ServiceNotificationListener.notifyAction(action: ServiceNotificationAction) =
    when (action) {
        ServiceNotificationAction.Play -> onPlay()
        ServiceNotificationAction.Pause -> onPause()
        ServiceNotificationAction.Show -> onShow()
        ServiceNotificationAction.Hide -> onHide()
        ServiceNotificationAction.Stop -> onStop()
        ServiceNotificationAction.Scenarios -> onShowScenarios()
    }