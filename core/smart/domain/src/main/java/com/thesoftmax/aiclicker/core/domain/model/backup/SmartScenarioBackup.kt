package com.thesoftmax.aiclicker.core.domain.model.backup

import com.thesoftmax.aiclicker.core.domain.model.scenario.ScenarioContent

/**
 * A smart scenario backup.
 *
 * @param version the version of the backup.
 * @param screenWidth the width of the screen of the device that have generated this backup.
 * @param screenHeight the height of the screen of the device that have generated this backup.
 * @param scenario the scenario being exported/imported.
 */
data class SmartScenarioBackup(
    val version: Int,
    val screenWidth: Int,
    val screenHeight: Int,
    val scenario: SmartBackupScenario,
)

/**
 * A smart scenario in a backup.
 * Instances are only created by a [com.thesoftmax.aiclicker.core.domain.SmartScenarioBackupCodec], which keeps the stored representation for the export.
 */
interface SmartBackupScenario {

    /** The database identifier of the scenario on the device that has created it. */
    val scenarioId: Long

    /** The paths of the image condition files used by this scenario, relative to the app data directory. */
    val imageConditionPaths: Set<String>

    /** The content of the scenario, with temporary identifiers, ready to be inserted as a new scenario. */
    val content: ScenarioContent
}
