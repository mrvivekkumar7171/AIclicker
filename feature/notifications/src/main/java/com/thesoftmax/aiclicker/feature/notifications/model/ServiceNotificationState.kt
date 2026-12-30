package com.thesoftmax.aiclicker.feature.notifications.model

internal data class ServiceNotificationState(
    val scenarioName: String,
    val isScenarioRunning: Boolean,
    val isMenuVisible: Boolean,
    val isPlayable: Boolean,
    val isNightMode: Boolean,
) {
    /** A running scenario can always be paused. */
    val isPlayPauseEnabled: Boolean
        get() = isScenarioRunning || isPlayable

    val isShowHideEnabled: Boolean
        get() = true

    val isScenariosEnabled: Boolean
        get() = true
}