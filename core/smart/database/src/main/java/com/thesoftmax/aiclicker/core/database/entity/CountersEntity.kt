package com.thesoftmax.aiclicker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import com.thesoftmax.aiclicker.core.database.COUNTERS_TABLE
import kotlinx.serialization.Serializable


@Entity(
    tableName = COUNTERS_TABLE,
    primaryKeys = ["counterName", "scenarioId"],
    indices = [Index("scenarioId")],
    foreignKeys = [ForeignKey(
        entity = ScenarioEntity::class,
        parentColumns = ["id"],
        childColumns = ["scenarioId"],
        onDelete = ForeignKey.CASCADE
    )]
)
@Serializable
internal data class CountersEntity(
    @ColumnInfo(name= "counterName") val name: String,
    @ColumnInfo(name = "scenarioId") val scenarioId: Long,
    @ColumnInfo(name = "startingValue") val startingValue: Double,
)