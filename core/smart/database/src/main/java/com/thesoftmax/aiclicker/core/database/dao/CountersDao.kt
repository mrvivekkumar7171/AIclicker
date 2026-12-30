package com.thesoftmax.aiclicker.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

import com.thesoftmax.aiclicker.core.database.COUNTERS_TABLE
import com.thesoftmax.aiclicker.core.database.entity.CountersEntity
import kotlinx.coroutines.flow.Flow

/** Allows to access the counters in the database. */
@Dao
internal interface CountersDao {

    @Query("SELECT * FROM $COUNTERS_TABLE WHERE scenarioId=:scenarioId")
    fun getScenarioCountersFlow(scenarioId: Long): Flow<List<CountersEntity>>

    @Query("SELECT * FROM $COUNTERS_TABLE WHERE scenarioId=:scenarioId")
    suspend fun getScenarioCounters(scenarioId: Long): List<CountersEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCounter(counter: CountersEntity)

    @Query("DELETE FROM $COUNTERS_TABLE WHERE counterName = :counterName AND scenarioId = :scenarioId")
    suspend fun deleteCounter(counterName: String, scenarioId: Long)
}