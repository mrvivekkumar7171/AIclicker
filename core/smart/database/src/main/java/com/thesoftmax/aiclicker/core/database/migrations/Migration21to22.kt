package com.thesoftmax.aiclicker.core.database.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

import com.thesoftmax.aiclicker.core.database.COUNTERS_TABLE

/**
 * Migration from database v21 to v22.
 *
 * Hotfix: removes blank counters (counterName is empty or whitespace-only) that were incorrectly
 * created during Migration19to20 when a v19 database had empty-string values in counter-name
 * columns instead of NULL.
 */
internal object Migration21to22 : Migration(21, 22) {

    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("DELETE FROM `$COUNTERS_TABLE` WHERE length(trim(`counterName`)) = 0")
    }
}
