package com.thesoftmax.aiclicker.core.detection.utils

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Test
import java.io.File

/**
 * One-shot utility; not a real test.
 * Run it once on the emulator to regenerate screen_text_conditions.png, then pull with:
 *   adb pull /sdcard/Android/data/com.thesoftmax.aiclicker.core.detection.test/files/number_test_images/screen_text_conditions.png
 * and copy it into core/smart/detection/src/androidTest/res/raw/.
 *
 * Layout: numbers from [NUMBERS] stacked vertically, each row [ROW_HEIGHT]px tall,
 * with [ROW_GAP]px between rows. Detection areas match [TestImage.NumberConditionsScreen.numberTestCases].
 */
class NumberBitmapGenerator {

    @Test
    fun generateNumberImages() {
        // /data/local/tmp is only writable by the shell user, not by the instrumented app.
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val outputDir = File(context.getExternalFilesDir(null), "number_test_images").also { it.mkdirs() }
        val outputFile = File(outputDir, "screen_text_conditions.png")
        val bitmap = renderNumberScreen()
        outputFile.outputStream().use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        android.util.Log.i("NumberBitmapGenerator", "Saved ${outputFile.absolutePath} (${bitmap.width}x${bitmap.height})")
    }
}

private val NUMBERS = listOf(
    "42",
    "42.5",
    "42,5",
    "42.588",
    "42,588",
    "1.234.567,890",
    "1,234,567.890",
)

private const val FONT_SIZE = 48f
private const val PADDING   = 20
private const val ROW_GAP   = 20

internal fun renderNumberScreen(): Bitmap {
    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        textSize = FONT_SIZE
        typeface = Typeface.MONOSPACE
    }

    val fm = paint.fontMetrics
    val rowHeight = (-fm.ascent + fm.descent).toInt() + PADDING * 2
    val canvasW = NUMBERS.maxOf { paint.measureText(it).toInt() } + PADDING * 2
    val canvasH = rowHeight * NUMBERS.size + ROW_GAP * (NUMBERS.size - 1)

    val bitmap = Bitmap.createBitmap(canvasW, canvasH, Bitmap.Config.ARGB_8888)
    Canvas(bitmap).apply {
        drawColor(Color.WHITE)
        NUMBERS.forEachIndexed { index, text ->
            val rowY = index * (rowHeight + ROW_GAP)
            val baseline = rowY + PADDING + (-fm.ascent)
            drawText(text, PADDING.toFloat(), baseline, paint)
        }
    }
    return bitmap
}
