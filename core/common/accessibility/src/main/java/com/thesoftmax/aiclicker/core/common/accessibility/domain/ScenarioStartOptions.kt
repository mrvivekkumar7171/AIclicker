package com.thesoftmax.aiclicker.core.common.accessibility.domain

/**
 * Options applied once the scenario is loaded.
 *
 * @param autoStart true to start playing the scenario as soon as it is loaded.
 * @param hideOverlay true to hide the overlay once the scenario is playing. Ignored without [autoStart].
 */
data class ScenarioStartOptions(
    val autoStart: Boolean = false,
    val hideOverlay: Boolean = false,
)
