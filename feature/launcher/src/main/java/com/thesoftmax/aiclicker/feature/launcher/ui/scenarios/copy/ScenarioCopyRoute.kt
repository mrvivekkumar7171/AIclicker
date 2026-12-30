package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy

import kotlinx.serialization.Serializable

/**
 * Navigation route of the [ScenarioCopyScreen].
 *
 * @param defaultName the name proposed for the copy.
 */
@Serializable
data class ScenarioCopyRoute(val scenarioId: Long, val isSmart: Boolean, val defaultName: String)
