package com.thesoftmax.aiclicker.core.dumb.utils

import android.database.Cursor

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

/** Check the number of items in a cursor. */
fun Cursor.assertCountEquals(expectedCount: Int) =
    assertEquals("Invalid list size", expectedCount, count)

fun Cursor.assertColumnEquals(expected: Int?, actualColumn: String) =
    if (expected == null) assertColumnNull(actualColumn)
    else assertEquals(
        "Invalid column value for $actualColumn",
        expected,
        getInt(getColumnIndex(actualColumn))
    )

fun Cursor.assertColumnEquals(expected: Long?, actualColumn: String) =
    if (expected == null) assertColumnNull(actualColumn)
    else assertEquals(
        "Invalid column value for $actualColumn",
        expected,
        getLong(getColumnIndex(actualColumn))
    )

fun Cursor.assertColumnEquals(expected: String?, actualColumn: String) =
    if (expected == null) assertColumnNull(actualColumn)
    else assertEquals(
        "Invalid column value for $actualColumn",
        expected,
        getString(getColumnIndex(actualColumn))
    )

fun Cursor.assertColumnNull(actualColumn: String) =
    assertTrue(
        "Invalid column value for $actualColumn",
        isNull(getColumnIndex(actualColumn)),
    )

fun Cursor.assertColumnMissing(column: String) =
    assertEquals("Column $column should not exist", -1, getColumnIndex(column))
