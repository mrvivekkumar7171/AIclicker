package com.thesoftmax.aiclicker.core.database.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

import com.thesoftmax.aiclicker.core.base.migrations.SQLiteColumn
import com.thesoftmax.aiclicker.core.base.migrations.getSQLiteTableReference
import com.thesoftmax.aiclicker.core.database.CONDITION_TABLE

/**
 * Migration from database v1 to v2.
 * Changes: conditions have now a threshold, allowing to detect images close to the detection one.
 */
internal object Migration1to2 : Migration(1, 2) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.getSQLiteTableReference(CONDITION_TABLE)
            .alterTableAddColumn(SQLiteColumn.Int("threshold", defaultValue = "1"))
    }
}