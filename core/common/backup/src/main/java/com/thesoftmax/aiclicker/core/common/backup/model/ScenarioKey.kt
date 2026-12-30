package com.thesoftmax.aiclicker.core.common.backup.model

/**
 * Identifies a scenario by its type and database identifier.
 * In a backup, the identifier is the one of the scenario on the device that has created the backup: a smart and a
 * simple scenario can share the same identifier.
 *
 * @param type the type of the scenario.
 * @param id the database identifier of the scenario.
 */
data class ScenarioKey(val type: Type, val id: Long) {

    /** The types of scenario. */
    enum class Type {
        /** A scenario based on image and text detection. */
        SMART,
        /** A scenario repeating a list of actions, without detection. */
        DUMB,
    }

    override fun toString(): String = "${type.name.lowercase()}/$id"
}
