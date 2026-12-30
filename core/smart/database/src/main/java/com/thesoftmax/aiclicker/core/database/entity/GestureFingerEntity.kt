package com.thesoftmax.aiclicker.core.database.entity

import android.annotation.SuppressLint
import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

import com.thesoftmax.aiclicker.core.base.interfaces.EntityWithId
import com.thesoftmax.aiclicker.core.database.GESTURE_FINGER_TABLE

import kotlinx.serialization.Serializable

/**
 * Entity defining the behaviour of a finger during a gesture action.
 *
 * Each gesture action can have up to 5 gesture fingers.
 * Each gesture finger is associated with a list of GestureFingerMotionEntity.
 *
 * @param id unique identifier of the entity.
 * @param actionId the gesture action using this finger.
 * @param index the index of the finger within the finger list of the gesture action. Max is 4.
 * @param startTimeMs the time at which the finger should start its motions, relative to the gesture begin. Should
 * always be 0 when the [index] is 0, as the first finger always starts the gesture.
 */
@SuppressLint("UnsafeOptInUsageError")
@Entity(
    tableName = GESTURE_FINGER_TABLE,
    indices = [Index("action_id")],
    foreignKeys = [
        ForeignKey(
            entity = ActionEntity::class,
            parentColumns = ["id"],
            childColumns = ["action_id"],
            onDelete = ForeignKey.CASCADE
        ),
    ]
)
@Serializable
internal data class GestureFingerEntity(
    @PrimaryKey(autoGenerate = true) override val id: Long,
    @ColumnInfo(name = "action_id") val actionId: Long,
    @ColumnInfo(name = "index") val index: Int,
    @ColumnInfo(name = "start_time_ms") val startTimeMs: Long,
) : EntityWithId

/** A [GestureFingerEntity] with its [GestureFingerMotionEntity] */
@SuppressLint("UnsafeOptInUsageError")
@Serializable
internal data class GestureFingerWithMotions(
    @Embedded val finger: GestureFingerEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "finger_id"
    )
    val motions: List<GestureFingerMotionEntity>,
)
