package com.thesoftmax.aiclicker.core.dumb.data.database

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

import com.thesoftmax.aiclicker.core.base.interfaces.EntityWithId

import kotlinx.serialization.Serializable

/**
 * Entity defining the behaviour of a finger during a dumb gesture action.
 *
 * Each gesture action can have up to 5 gesture fingers.
 * Each gesture finger is associated with a list of [DumbGestureFingerMotionEntity].
 *
 * @param id unique identifier of the entity.
 * @param dumbActionId the gesture action using this finger.
 * @param index the index of the finger within the finger list of the gesture action. Max is 4.
 * @param startTimeMs the time at which the finger should start its motions, relative to the gesture begin. Should
 * always be 0 when the [index] is 0, as the first finger always starts the gesture.
 */
@Entity(
    tableName = DUMB_GESTURE_FINGER_TABLE,
    indices = [Index("dumb_action_id")],
    foreignKeys = [
        ForeignKey(
            entity = DumbActionEntity::class,
            parentColumns = ["id"],
            childColumns = ["dumb_action_id"],
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
@Serializable
data class DumbGestureFingerEntity(
    @PrimaryKey(autoGenerate = true) override val id: Long,
    @ColumnInfo(name = "dumb_action_id") val dumbActionId: Long,
    @ColumnInfo(name = "index") val index: Int,
    @ColumnInfo(name = "start_time_ms") val startTimeMs: Long,
) : EntityWithId

/** A [DumbGestureFingerEntity] with its [DumbGestureFingerMotionEntity]. */
@Serializable
data class DumbGestureFingerWithMotions(
    @Embedded val finger: DumbGestureFingerEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "finger_id"
    )
    val motions: List<DumbGestureFingerMotionEntity>,
)
