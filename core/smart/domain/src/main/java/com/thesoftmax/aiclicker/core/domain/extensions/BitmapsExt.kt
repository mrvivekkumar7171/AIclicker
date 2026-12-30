package com.thesoftmax.aiclicker.core.domain.extensions

import android.graphics.Bitmap
import com.thesoftmax.aiclicker.core.bitmaps.BitmapRepository
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition


suspend fun BitmapRepository.getConditionBitmap(
    condition: ScreenCondition.Image,
    targetWidth: Int = condition.area.width(),
    targetHeight: Int = condition.area.height(),
): Bitmap? = getImageConditionBitmap(
    path = condition.path,
    width = targetWidth,
    height = targetHeight,
)
