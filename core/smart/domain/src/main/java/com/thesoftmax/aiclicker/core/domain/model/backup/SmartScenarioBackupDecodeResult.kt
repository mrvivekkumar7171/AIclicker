package com.thesoftmax.aiclicker.core.domain.model.backup

/** Result of the decoding of a smart scenario backup. */
sealed interface SmartScenarioBackupDecodeResult {

    /** The backup has been decoded. */
    data class Decoded(val backup: SmartScenarioBackup) : SmartScenarioBackupDecodeResult

    /**
     * The backup has been created by a newer version of the application, and can't be read by this one.
     * @param version the version of the backup.
     * @param scenarioName the name of the scenario, if it can be read.
     */
    data class NewerVersion(val version: Int, val scenarioName: String?) : SmartScenarioBackupDecodeResult

    /**
     * The backup is damaged or from an unsupported old version.
     * @param scenarioName the name of the scenario, if it can be read.
     */
    data class Unreadable(val scenarioName: String?) : SmartScenarioBackupDecodeResult
}
