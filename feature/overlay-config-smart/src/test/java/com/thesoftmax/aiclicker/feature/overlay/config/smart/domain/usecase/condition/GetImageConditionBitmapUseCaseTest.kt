package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import android.graphics.Bitmap
import android.graphics.Rect
import android.os.Build

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.bitmaps.BitmapRepository
import com.thesoftmax.aiclicker.core.domain.model.EXACT
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition

import io.mockk.coEvery
import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class GetImageConditionBitmapUseCaseTest {

    private val mockBitmapRepository: BitmapRepository = mockk()

    @Test
    fun `bitmap is loaded from the condition path and area`() = runTest {
        val bitmap = mockk<Bitmap>()
        coEvery { mockBitmapRepository.getImageConditionBitmap(PATH, WIDTH, HEIGHT) } returns bitmap

        assertSame(bitmap, createUseCase().invoke(imageCondition()))
    }

    @Test
    fun `missing bitmap is null`() = runTest {
        coEvery { mockBitmapRepository.getImageConditionBitmap(any(), any(), any()) } returns null

        assertNull(createUseCase().invoke(imageCondition()))
    }

    private fun TestScope.createUseCase() =
        GetImageConditionBitmapUseCase(UnconfinedTestDispatcher(testScheduler), mockBitmapRepository)

    private fun imageCondition() = ScreenCondition.Image(
        id = Identifier(id = 1L),
        eventId = Identifier(id = 2L),
        name = "Condition",
        threshold = 4,
        shouldBeDetected = true,
        priority = 0,
        path = PATH,
        area = Rect(0, 0, WIDTH, HEIGHT),
        detectionType = EXACT,
    )
}

private const val PATH = "/path/condition.png"
private const val WIDTH = 20
private const val HEIGHT = 10
