package com.thesoftmax.aiclicker.feature.notifications.model

internal data class ServiceNotificationState(
    val scenarioName: String,
    val isScenarioRunning: Boolean,
    val isMenuVisible: Boolean,
    val isPlayable: Boolean,
    val isTutorialRunning: Boolean,
    val isNightMode: Boolean,
) {
    /** A running scenario can always be paused. */
    val isPlayPauseEnabled: Boolean
        get() = isScenarioRunning || isPlayable

    /** The tutorial controls the menu visibility and the loaded scenario. */
    val isShowHideEnabled: Boolean
        get() = !isTutorialRunning

    val isScenariosEnabled: Boolean
        get() = !isTutorialRunning
}