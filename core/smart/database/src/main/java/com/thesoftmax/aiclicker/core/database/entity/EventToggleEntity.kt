package com.thesoftmax.aiclicker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

import com.thesoftmax.aiclicker.core.base.interfaces.EntityWithId
import com.thesoftmax.aiclicker.core.database.EVENT_TOGGLE_TABLE

import kotlinx.serialization.Serializable


/**
 * Entity defining an event toggle.
 *
 * An intent extra is linked with an action of type [ActionType.TOGGLE_EVENT] and contains the toggle to apply to an event
 * or to an event group. Exactly one of [toggleEventId] and [toggleEventGroupId] is set, the other one is null.
 *
 * @param id unique identifier for an event. Also the primary key in the table.
 * @param actionId unique identifier the action containing this toggle. Reference the key [ActionEntity.id] in action_table.
 * @param type the type of manipulation to apply to the target.
 * @param toggleEventId unique identifier of the event to apply the toggle to, or null if the toggle targets an event
 * group. Reference the key [EventEntity.id] in event_table.
 * @param toggleEventGroupId unique identifier of the event group to apply the toggle to, or null if the toggle targets
 * an event. Reference the key [EventGroupEntity.id] in event_group_table.
 */
@Entity(
    tableName = EVENT_TOGGLE_TABLE,
    indices = [Index("action_id"), Index("toggle_event_id"), Index("toggle_event_group_id")],
    foreignKeys = [
        ForeignKey(
            entity = ActionEntity::class,
            parentColumns = ["id"],
            childColumns = ["action_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = EventEntity::class,
            parentColumns = ["id"],
            childColumns = ["toggle_event_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = EventGroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["toggle_event_group_id"],
            onDelete = ForeignKey.CASCADE
        ),
    ]
)
@Serializable
internal data class EventToggleEntity(
    @PrimaryKey(autoGenerate = true) override var id: Long,
    @ColumnInfo(name = "action_id") var actionId: Long,
    @ColumnInfo(name = "toggle_type") val type: EventToggleType,
    @ColumnInfo(name = "toggle_event_id") var toggleEventId: Long?,
    @ColumnInfo(name = "toggle_event_group_id") var toggleEventGroupId: Long?,
) : EntityWithId
