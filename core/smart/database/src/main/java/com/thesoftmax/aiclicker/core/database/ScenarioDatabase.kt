package com.thesoftmax.aiclicker.core.database

import androidx.room.RoomDatabase
import com.thesoftmax.aiclicker.core.database.dao.ActionDao
import com.thesoftmax.aiclicker.core.database.dao.ConditionDao
import com.thesoftmax.aiclicker.core.database.dao.CountersDao
import com.thesoftmax.aiclicker.core.database.dao.EventDao
import com.thesoftmax.aiclicker.core.database.dao.EventGroupDao
import com.thesoftmax.aiclicker.core.database.dao.ScenarioDao

internal abstract class ScenarioDatabase : RoomDatabase() {

    /** The data access object for the scenario in the database. */
    abstract fun scenarioDao(): ScenarioDao
    /** The data access object for the events in the database. */
    abstract fun eventDao(): EventDao
    /** The data access object for the event groups in the database. */
    abstract fun eventGroupDao(): EventGroupDao
    /** The data access object for the conditions in the database. */
    abstract fun conditionDao(): ConditionDao
    /** The data access object for the actions in the database. */
    abstract fun actionDao(): ActionDao
    /** The data access object for the counters in the database. */
    abstract fun countersDao(): CountersDao
}