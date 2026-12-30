package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import android.content.Context
import android.graphics.Rect

import com.thesoftmax.aiclicker.feature.overlay.config.smart.R


internal fun Rect.toAreaDisplayText(context: Context): String =
    if (isEmpty) context.getString(R.string.generic_detection_area_desc_empty)
    else context.getString(R.string.generic_area_desc, left, top, right, bottom)