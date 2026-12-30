package com.thesoftmax.aiclicker.core.base.extensions

import android.util.Log
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException

fun File.safeRecreate() {
    safeDelete()
    safeCreate()
}

fun File.safeCreate() {
    if (safeExists()) return

    try {
        createNewFile()
    } catch (sEx: SecurityException) {
        Log.e(LOG_TAG, "Cannot create file $name, permission denied", sEx)
    } catch (ioEx: IOException) {
        Log.e(LOG_TAG, "Cannot create file $name, IOException", ioEx)
    }
}

fun File.safeDelete() {
    if (!safeExists()) return

    try {
        delete()
    } catch (sEx: SecurityException) {
        Log.e(LOG_TAG, "Cannot delete file $name, permission denied", sEx)
    } catch (ioEx: IOException) {
        Log.e(LOG_TAG, "Cannot delete file $name, IOException", ioEx)
    }
}

fun File.safeBufferedOutputStream(append: Boolean = true): BufferedOutputStream? {
    if (!safeExists()) return null

    try {
        return FileOutputStream(this, append).buffered()
    } catch (sEx: SecurityException) {
        Log.e(LOG_TAG, "Cannot open file $name, permission denied", sEx)
    } catch (fnfEx: FileNotFoundException) {
        Log.e(LOG_TAG, "Cannot open file $name, file is not found", fnfEx)
    }

    return null
}

fun File.safeInputStream(): FileInputStream? {
    if (!safeExists()) return null

    try {
        return FileInputStream(this)
    } catch (sEx: SecurityException) {
        Log.e(LOG_TAG, "Cannot open file $name, permission denied", sEx)
    } catch (fnfEx: FileNotFoundException) {
        Log.e(LOG_TAG, "Cannot open file $name, file is not found", fnfEx)
    }

    return null
}

fun File.safeExists(): Boolean =
    try {
        exists()
    } catch (sEx: SecurityException) {
        Log.e(LOG_TAG, "Cannot check if file $name exists, permission denied", sEx)
        false
    }

private const val LOG_TAG = "FileExt"