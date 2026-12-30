package com.thesoftmax.aiclicker.core.dumb.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.thesoftmax.aiclicker.core.base.interfaces.EntityWithId
import kotlinx.serialization.Serializable

/**
 * Entity defining the usage of a dumb scenario.
 *
 * A scenario has a relation "one to one" with [DumbScenarioEntity].
 *
 * @param scenarioId the unique identifier for a scenario.
 * @param lastStartTimestampMs timestamp of the last start for this scenario.
 * @param startCount the number of time this scenario has been started.
 */
@Entity(
    tableName = "dumb_scenario_stats_table",
    indices = [Index("dumb_scenario_id")],
    foreignKeys = [ForeignKey(
        entity = DumbScenarioEntity::class,
        parentColumns = ["id"],
        childColumns = ["dumb_scenario_id"],
        onDelete = ForeignKey.CASCADE
    )]
)
@Serializable
data class DumbScenarioStatsEntity(
    @PrimaryKey(autoGenerate = true) override val id: Long,
    @ColumnInfo(name = "dumb_scenario_id") val scenarioId: Long,
    @ColumnInfo(name = "last_start_timestamp_ms") val lastStartTimestampMs: Long,
    @ColumnInfo(name = "start_count") val startCount: Long,
) : EntityWithId