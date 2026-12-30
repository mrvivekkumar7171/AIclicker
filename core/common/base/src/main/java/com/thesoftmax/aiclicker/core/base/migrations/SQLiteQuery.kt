package com.thesoftmax.aiclicker.core.base.migrations

import android.database.Cursor

class SQLiteQueryResult internal constructor(
    private val cursor: Cursor,
    private val columns: Collection<SQLiteColumn<*>>,
) : Cursor by cursor {

    private val columnsNamesToInfo: Map<String, Pair<SQLiteColumn<*>, Int>> = buildMap {
        if (count == 0) return@buildMap

        moveToFirst()
        columns.forEach { column ->
            val columnIndex = getColumnIndex(column.name)
            if (columnIndex < 0) throw IllegalStateException("Can't find column ${column.name}")

            put(column.name, column to columnIndex)
        }
    }

    fun forEachRow(closure: (Row) -> Unit) {
        if (isClosed || count == 0) return

        moveToFirst()
        do {
            closure(Row())
        } while (moveToNext())
    }

    inner class Row internal constructor() {

        fun getInt(columnName: String): Int = cursor.getInt(getColumnIndex(columnName))

        fun getLong(columnName: String): Long = cursor.getLong(getColumnIndex(columnName))

        fun getDouble(columnName: String): Double = cursor.getDouble(getColumnIndex(columnName))

        fun getString(columnName: String): String? = cursor.getString(getColumnIndex(columnName))

        fun getBoolean(columnName: String): Boolean = cursor.getInt(getColumnIndex(columnName)) != 0

        fun isNull(columnName: String): Boolean = cursor.isNull(getColumnIndex(columnName))

        inline fun <reified ColumnType : Any> getValue(column: SQLiteColumn<ColumnType>): ColumnType? =
            when (column) {
                is SQLiteColumn.Boolean -> getBoolean(column.name)
                is SQLiteColumn.Text -> getString(column.name)
                is SQLiteColumn.Int -> getInt(column.name)
                is SQLiteColumn.PrimaryKey,
                is SQLiteColumn.ForeignKey,
                is SQLiteColumn.Long -> getLong(column.name)
                is SQLiteColumn.Double -> getDouble(column.name)
            } as ColumnType?

        /**
         * [getValue] returns 0 for a null numeric column; use this instead when the column is nullable and the
         * difference between null and 0 matters.
         */
        inline fun <reified ColumnType : Any> getNullableValue(column: SQLiteColumn<ColumnType>): ColumnType? =
            if (isNull(column.name)) null else getValue(column)

        private fun getColumnIndex(columnName: String): Int =
            columnsNamesToInfo[columnName]?.second
                ?: throw IllegalArgumentException("Can't get Int value, column $columnName doesn't exist")
    }
}

