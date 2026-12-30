package com.thesoftmax.aiclicker.core.common.backup.model

/** The steps of an export, in their execution order. */
enum class ExportStep {
    /** The scenario jsons are being written. */
    WRITING_SCENARIOS,
    /** The condition images of the smart scenarios are being written. */
    PACKING_IMAGES,
}

/** Progress of an export. */
sealed interface ExportProgress {

    /**
     * The export is running.
     *
     * @param step the current step.
     * @param done the number of items of the current step written.
     * @param total the number of items of the current step.
     * @param overallDone the number of scenarios and images written.
     * @param overallTotal the number of scenarios and images to write.
     */
    data class Running(
        val step: ExportStep,
        val done: Int,
        val total: Int,
        val overallDone: Int,
        val overallTotal: Int,
    ) : ExportProgress

    /**
     * The export is over.
     * @param file the backup file written.
     * @param scenarioCount the number of scenarios exported.
     */
    data class Done(val file: BackupFileInfo, val scenarioCount: Int) : ExportProgress

    /**
     * The export has failed. The partial file has been deleted (best effort).
     * @param cause the cause of the error.
     */
    data class Error(val cause: BackupError) : ExportProgress
}
