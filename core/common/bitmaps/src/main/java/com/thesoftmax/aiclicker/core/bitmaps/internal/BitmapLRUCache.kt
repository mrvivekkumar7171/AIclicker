package com.thesoftmax.aiclicker.core.bitmaps.internal

import android.graphics.Bitmap
import android.util.LruCache
import javax.inject.Inject


internal class BitmapLRUCache @Inject constructor() : LruCache<String, Bitmap>(DEFAULT_CACHE_SIZE_KB) {

    override fun sizeOf(key: String, bitmap: Bitmap): Int {
        // The cache size will be measured in kilobytes rather than number of items.
        return bitmap.byteCount / 1024
    }

    fun resizeForWorkingSet(requiredBytes: Long) {
        val requiredKb = (requiredBytes * WORKING_SET_MARGIN / 1024).toLong()
        resize(requiredKb.coerceIn(1L, MAX_CACHE_SIZE_KB.toLong()).toInt())
    }

    fun resetSize() {
        resize(DEFAULT_CACHE_SIZE_KB)
    }

    fun putImageConditionBitmap(path: String, width: Int, height: Int, bitmap: Bitmap) {
        put(getImageConditionKey(path, width, height), bitmap)
    }

    fun getImageConditionBitmapOrDefault(path: String, width: Int, height: Int, insert: () -> Bitmap?) =
        getOrDefault(getImageConditionKey(path, width, height), insert)

    fun getDisplayRecorderBitmapOrDefault(width: Int, height: Int, insert: () -> Bitmap?) =
        getOrDefault(getDisplayRecorderKey(width, height), insert)

    private fun getOrDefault(key: String, insert: () -> Bitmap?) =
        get(key) ?: insert()?.also { newBitmap ->
            put(key, newBitmap)
        }

    private fun getDisplayRecorderKey(width: Int, height: Int): String =
        "key:DISPLAY_RECORDER:$width:$height"

    private fun getImageConditionKey(path: String, width: Int, height: Int): String =
        "key:IMAGE_CONDITION:$path:$width:$height"
}

private val maxMemoryKb: Long = Runtime.getRuntime().maxMemory() / 1024

/** Cache size when no detection is running, used by the configuration UI. */
private val DEFAULT_CACHE_SIZE_KB: Int = (maxMemoryKb / 8).toInt()
/** Upper bound for the detection working set, to avoid being an easy target for the low memory killer. */
private val MAX_CACHE_SIZE_KB: Int = (maxMemoryKb / 4).toInt()
private const val WORKING_SET_MARGIN = 1.1
