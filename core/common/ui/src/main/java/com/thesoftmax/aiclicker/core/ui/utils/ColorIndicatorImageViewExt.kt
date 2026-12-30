package com.thesoftmax.aiclicker.core.ui.utils

import android.content.Context
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import androidx.annotation.ColorInt
import androidx.core.content.ContextCompat
import com.thesoftmax.aiclicker.core.ui.R


fun Context.createColorIndicatorDrawable(@ColorInt color: Int? = null): Drawable? {
    val indicatorDrawable = ContextCompat.getDrawable(
        this,
        R.drawable.ic_color_indicator,
    )?.mutate() as? LayerDrawable ?: return null

    if (color != null) indicatorDrawable.setColorIndicatorDrawableColor(color)

    return indicatorDrawable
}

private fun Drawable.setColorIndicatorDrawableColor(@ColorInt color: Int) {
    ((this as? LayerDrawable)?.findDrawableByLayerId(R.id.background_circle) as? GradientDrawable)
        ?.setColor(color)
}