package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.migration

/** State of the [ConditionsMigrationDialog]. */
data class ConditionsMigrationUiState(
    val migrationState: MigrationState,
    /** Number of legacy image conditions still to migrate. */
    val conditionsCount: Int,
)

enum class MigrationState {
    NOT_STARTED,
    STARTED,
    FINISHED,
    FINISHED_WITH_ERROR,
}
