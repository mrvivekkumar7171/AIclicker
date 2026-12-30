package com.thesoftmax.aiclicker.core.database

internal const val SCENARIO_TABLE = "scenario_table"
internal const val EVENT_GROUP_TABLE = "event_group_table"
internal const val EVENT_TABLE = "event_table"
internal const val ACTION_TABLE = "action_table"
internal const val CONDITION_TABLE = "condition_table"
internal const val INTENT_EXTRA_TABLE = "intent_extra_table"
internal const val EVENT_TOGGLE_TABLE = "event_toggle_table"
internal const val SCENARIO_USAGE_TABLE = "scenario_usage_table"
internal const val COUNTERS_TABLE = "counters_table"
internal const val GESTURE_FINGER_TABLE = "gesture_finger_table"
internal const val GESTURE_FINGER_MOTION_TABLE = "gesture_finger_motion_table"

/** DELETED but kept because referenced in migrations. */
internal const val END_CONDITION_TABLE = "end_condition_table"

/** Current version of the database. */
internal const val DATABASE_VERSION = 29