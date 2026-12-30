package com.thesoftmax.aiclicker.core.dumb.data.database

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

import javax.inject.Singleton


@Database(
    entities = [
        DumbScenarioEntity::class,
        DumbActionEntity::class,
        DumbScenarioStatsEntity::class,
        DumbGestureFingerEntity::class,
        DumbGestureFingerMotionEntity::class,
    ],
    version = DUMB_DATABASE_VERSION,
    exportSchema = true,
    autoMigrations = [
        AutoMigration (from = 1, to = 2),
    ]
)
@TypeConverters(
    DumbActionTypeStringConverter::class,
    DumbGestureFingerMotionTypeStringConverter::class,
)
@Singleton
abstract class DumbDatabase : RoomDatabase() {

    /** The data access object for the dumb scenario in the database. */
    abstract fun dumbScenarioDao(): DumbScenarioDao
}

/** Current version of the database. */
const val DUMB_DATABASE_VERSION = 3

const val DUMB_SCENARIO_TABLE = "dumb_scenario_table"
const val DUMB_ACTION_TABLE = "dumb_action_table"
const val DUMB_GESTURE_FINGER_TABLE = "dumb_gesture_finger_table"
const val DUMB_GESTURE_FINGER_MOTION_TABLE = "dumb_gesture_finger_motion_table"