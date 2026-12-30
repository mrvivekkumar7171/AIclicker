package com.thesoftmax.aiclicker.core.base

/**
 * Identifies a scenario on this device by its type and database identifier: a smart and a dumb scenario can share the
 * same identifier.
 */
sealed interface ScenarioRef {

    /** The database identifier of the scenario. */
    val id: Long

    data class Smart(override val id: Long) : ScenarioRef

    data class Dumb(override val id: Long) : ScenarioRef
}
