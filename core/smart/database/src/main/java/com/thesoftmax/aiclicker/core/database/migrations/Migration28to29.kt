package com.thesoftmax.aiclicker.core.database.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

import com.thesoftmax.aiclicker.core.base.migrations.SQLiteColumn
import com.thesoftmax.aiclicker.core.base.migrations.getSQLiteTableReference
import com.thesoftmax.aiclicker.core.database.ACTION_TABLE
import com.thesoftmax.aiclicker.core.database.EVENT_TABLE
import com.thesoftmax.aiclicker.core.database.entity.ConditionTargetType
import com.thesoftmax.aiclicker.core.database.entity.CounterOperationValueType
import com.thesoftmax.aiclicker.core.database.entity.EventExecutionFlowType

/**
 * Migration from database v28 to v29.
 *
 * Replaces the event boolean `keep_detecting` by the [EventExecutionFlowType]: true becomes
 * [EventExecutionFlowType.CONTINUE], false and null become [EventExecutionFlowType.BREAK_FRAME]. The `keep_detecting`
 * column is dropped.
 *
 * The same conversion is applied to older backups, see `LegacyKeepDetecting.kt`.
 *
 * Adds the nullable action column `counter_operation_condition_target_type`, set to [ConditionTargetType.SPECIFIC] for
 * the change counter actions with a [CounterOperationValueType.CONDITION] operand on a condition. Backups without this
 * column are read the same way by the mapper: a condition id without a target type is a specific target.
 */
internal object Migration28to29 : Migration(28, 29) {

    private const val LEGACY_KEEP_DETECTING_COLUMN = "keep_detecting"

    private val executionFlowColumn =
        SQLiteColumn.Text("execution_flow", defaultValue = "'${EventExecutionFlowType.BREAK_FRAME.name}'")

    private const val COUNTER_OPERATION_VALUE_TYPE_COLUMN = "counter_operation_value_type"
    private const val COUNTER_OPERATION_CONDITION_ID_COLUMN = "counter_operation_condition_id"

    private val counterOperationConditionTargetTypeColumn =
        SQLiteColumn.Text("counter_operation_condition_target_type", isNotNull = false)

    override fun migrate(db: SupportSQLiteDatabase) {
        db.getSQLiteTableReference(EVENT_TABLE).apply {
            alterTableAddColumns(setOf(executionFlowColumn))
            execSQLite(
                """
                    UPDATE `$EVENT_TABLE` SET `${executionFlowColumn.name}` = '${EventExecutionFlowType.CONTINUE.name}'
                    WHERE `$LEGACY_KEEP_DETECTING_COLUMN` = 1
                """.trimIndent()
            )
            alterTableDropColumn(setOf(LEGACY_KEEP_DETECTING_COLUMN))
        }

        db.getSQLiteTableReference(ACTION_TABLE).apply {
            alterTableAddColumns(setOf(counterOperationConditionTargetTypeColumn))
            execSQLite(
                """
                    UPDATE `$ACTION_TABLE`
                    SET `${counterOperationConditionTargetTypeColumn.name}` = '${ConditionTargetType.SPECIFIC.name}'
                    WHERE `$COUNTER_OPERATION_VALUE_TYPE_COLUMN` = '${CounterOperationValueType.CONDITION.name}'
                    AND `$COUNTER_OPERATION_CONDITION_ID_COLUMN` IS NOT NULL
                """.trimIndent()
            )
        }
    }
}
