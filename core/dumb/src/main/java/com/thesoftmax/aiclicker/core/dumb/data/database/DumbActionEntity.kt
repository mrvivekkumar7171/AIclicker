package com.thesoftmax.aiclicker.core.dumb.data.database

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation
import androidx.room.TypeConverter
import com.thesoftmax.aiclicker.core.base.interfaces.EntityWithId
import kotlinx.serialization.Serializable

/**
 * Entity defining an action from an action.
 */
@Entity(
    tableName = DUMB_ACTION_TABLE,
    indices = [Index("dumb_scenario_id")],
    foreignKeys = [
        ForeignKey(
            entity = DumbScenarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["dumb_scenario_id"],
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
@Serializable
data class DumbActionEntity(
    @PrimaryKey(autoGenerate = true) override var id: Long,
    @ColumnInfo(name = "dumb_scenario_id") var dumbScenarioId: Long,
    @ColumnInfo(name = "priority") var priority: Int = 0,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "type") val type: DumbActionType,

    // Only for repeatable actions
    @ColumnInfo(name = "repeat_count") val repeatCount: Int? = null,
    @ColumnInfo(name = "is_repeat_infinite") val isRepeatInfinite: Boolean? = null,
    @ColumnInfo(name = "repeat_delay") val repeatDelay: Long? = null,

    // ActionType.CLICK
    @ColumnInfo(name = "press_duration") val pressDuration: Long? = null,
    @ColumnInfo(name = "x") val x: Int? = null,
    @ColumnInfo(name = "y") val y: Int? = null,

    // ActionType.PAUSE
    @ColumnInfo(name = "pause_duration") val pauseDuration: Long? = null,

    // ActionType.GESTURE
    // No specific columns, specificities contained in DumbGestureFingerEntity relation
) : EntityWithId

/**
 * Entity embedding a dumb action and its relations.
 * Only [DumbActionType.GESTURE] actions have [gestureFingers], the list is empty for all other types.
 */
@Serializable
data class DumbActionWithFingers(
    @Embedded val action: DumbActionEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "dumb_action_id",
        entity = DumbGestureFingerEntity::class,
    )
    val gestureFingers: List<DumbGestureFingerWithMotions>,
)

/**
 * Type of [DumbActionEntity].
 * For each type there is a set of values that will be available in the database, all others will always be null. Refers
 * to the [DumbActionEntity] documentation for values/type association.
 *
 * /!\ DO NOT RENAME: ActionType enum name is used in the database.
 */
enum class DumbActionType {
    /** A single tap on the screen. */
    CLICK,
    /** A complex gesture to execute on the screen. */
    GESTURE,
    /** A pause, waiting before the next action. */
    PAUSE,
}

/** Type converter to read/write the [DumbActionType] into the database. */
internal class DumbActionTypeStringConverter {
    @TypeConverter
    fun fromString(value: String): DumbActionType = DumbActionType.valueOf(value)
    @TypeConverter
    fun toString(action: DumbActionType): String = action.toString()
}