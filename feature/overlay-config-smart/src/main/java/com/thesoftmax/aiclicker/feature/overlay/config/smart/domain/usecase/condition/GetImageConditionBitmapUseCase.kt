package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import android.graphics.Bitmap

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.bitmaps.BitmapRepository
import com.thesoftmax.aiclicker.core.domain.extensions.getConditionBitmap
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

/** Loads the bitmap of an image condition, from the caller coroutine. */
class GetImageConditionBitmapUseCase @Inject constructor(
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val bitmapRepository: BitmapRepository,
) {

    /** @return the bitmap of the condition, or null if it can't be loaded. */
    suspend operator fun invoke(condition: ScreenCondition.Image): Bitmap? =
        withContext(ioDispatcher) {
            bitmapRepository.getConditionBitmap(condition)
        }
}
