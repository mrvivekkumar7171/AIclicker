package com.thesoftmax.aiclicker.core.database.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

import com.thesoftmax.aiclicker.core.base.migrations.SQLiteColumn
import com.thesoftmax.aiclicker.core.base.migrations.getSQLiteTableReference
import com.thesoftmax.aiclicker.core.database.ACTION_TABLE

/**
 * Migration from database v24 to v25.
 *
 * Introduces the condition counter operation value, allowing a change counter action to use the position of a
 * condition detected in its event as operand.
 */
internal object Migration24to25 : Migration(24, 25) {

    private val actionCounterOperationConditionIdColumn =
        SQLiteColumn.Long("counter_operation_condition_id", isNotNull = false)
    private val actionCounterOperationConditionPositionTypeColumn =
        SQLiteColumn.Text("counter_operation_condition_position_type", isNotNull = false)

    override fun migrate(db: SupportSQLiteDatabase) {
        db.getSQLiteTableReference(ACTION_TABLE).alterTableAddColumns(
            setOf(actionCounterOperationConditionIdColumn, actionCounterOperationConditionPositionTypeColumn)
        )
    }
}
