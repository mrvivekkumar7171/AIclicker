package com.thesoftmax.aiclicker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

import com.thesoftmax.aiclicker.core.base.interfaces.EntityWithId
import com.thesoftmax.aiclicker.core.database.SCENARIO_TABLE

import kotlinx.serialization.Serializable

/**
 * Entity defining a scenario of events.
 *
 * A scenario has a relation "one to many" with [EventEntity], which is represented by [ScenarioWithEvents].
 *
 * @param id the unique identifier for a scenario.
 * @param name the name of the scenario.
 * @param computeRate the maximum amount of event loop per seconds. If 0.0, limit is disabled.
 * @param detectionQuality the quality of the detection algorithm. Lower value means faster detection but poorer
 *                         quality, while higher values means better and slower detection.
 * @param randomize if true, the action values such as timers, positions will be shifted by a small random value in
 *                  order to avoid behaving like a bot.
 * @param keepScreenOn if true, a wakelock will be taken while the scenario is running, preventing the screen to
 *                     turn off.
 */
@Entity(tableName = SCENARIO_TABLE)
@Serializable
internal data class ScenarioEntity(
    @PrimaryKey(autoGenerate = true) override val id: Long,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "detection_quality") val detectionQuality: Int,
    @ColumnInfo(name = "compute_rate", defaultValue="0.0") val computeRate: Double = 0.0,
    @ColumnInfo(name = "randomize", defaultValue="0") val randomize: Boolean = false,
    @ColumnInfo(name = "keep_screen_on", defaultValue="0") val keepScreenOn: Boolean = false,
) : EntityWithId

/**
 * Entity embedding a scenario and its events.
 *
 * Automatically do the junction between scenario_table, event_group_table and event_table, and provide this
 * representation of the one to many relations between scenario, event groups and events entity.
 *
 * @param scenario the scenario entity.
 * @param eventGroups the list of event groups for this scenario, with their events.
 * @param stats the usage stats of this scenario.
 */
internal data class ScenarioWithEvents(
    @Embedded val scenario: ScenarioEntity,
    @Relation(
        entity = EventGroupEntity::class,
        parentColumn = "id",
        entityColumn = "scenario_id"
    )
    val eventGroups: List<EventGroupWithEvents>,
    @Relation(
        parentColumn = "id",
        entityColumn = "scenario_id"
    )
    val stats: ScenarioStatsEntity?,
)

/**
 * Entity embedding all entities for a scenario.
 * This object can be huge and must be used only for backup purpose.
 *
 * @param scenario the scenario entity.
 * @param eventGroups the complete event group list for this scenario.
 * @param counters the counters of this scenario.
 */
@Serializable
internal data class CompleteScenario(
    @Embedded val scenario: ScenarioEntity,

    @Relation(
        entity = EventGroupEntity::class,
        parentColumn = "id",
        entityColumn = "scenario_id"
    )
    val eventGroups: List<CompleteEventGroupEntity>,

    @Relation(
        entity = CountersEntity::class,
        parentColumn = "id",
        entityColumn = "scenarioId"
    )
    val counters: List<CountersEntity>,
)
