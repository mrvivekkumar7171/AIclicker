package com.thesoftmax.aiclicker.core.common.navigation

import kotlinx.serialization.Serializable

/** Route of the backup home screen, contributed by feature:backup through [ScreenEntries]. */
@Serializable
data object BackupRoute

/**
 * Route of the sheet binding a scenario to a Quick Settings tile slot, contributed by feature:quick-settings-tile
 * through [ScreenEntries].
 *
 * @param scenarioName the name of the scenario to bind to a tile.
 */
@Serializable
data class ScenarioTileRoute(val scenarioId: Long, val isSmart: Boolean, val scenarioName: String)

/** Route of the tutorials, opened on their root category. Contributed by feature:tutorial through [ScreenEntries]. */
@Serializable
data object TutorialRoute
