package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename

import kotlinx.serialization.Serializable

/**
 * Navigation route of the [ScenarioRenameScreen].
 *
 * @param currentName the name of the scenario when the dialog is opened.
 */
@Serializable
data class ScenarioRenameRoute(val scenarioId: Long, val isSmart: Boolean, val currentName: String)
