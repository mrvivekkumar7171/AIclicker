package com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow

import android.os.Build
import androidx.compose.ui.unit.dp
import androidx.lifecycle.SavedStateHandle

import com.thesoftmax.aiclicker.feature.tutorial.domain.GetTutorialSlideshowUseCase
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class TutorialSlideshowFullScreenViewModelTest {

    private val mockGetTutorialSlideshow: GetTutorialSlideshowUseCase = mockk()

    @Test
    fun `slideshow of the route type`() {
        every { mockGetTutorialSlideshow(TYPE) } returns slideshow(items = emptyList())

        createViewModel()

        verify { mockGetTutorialSlideshow(TYPE) }
    }

    @Test
    fun `slideshow name as title`() {
        every { mockGetTutorialSlideshow(TYPE) } returns slideshow(items = emptyList())

        assertEquals(NAME_RES, createViewModel().uiState.value.titleRes)
    }

    @Test
    fun `one page per slideshow item, in order`() {
        every { mockGetTutorialSlideshow(TYPE) } returns slideshow(
            items = listOf(
                item(TutorialSlideshow.ImageFormat.IMAGE_LARGE, textRes = 1, imageRes = 10),
                item(TutorialSlideshow.ImageFormat.ICON, textRes = 2, imageRes = 20),
            ),
        )

        assertEquals(
            listOf(
                TutorialSlideshowPageUiState(
                    textRes = 1,
                    imageRes = 10,
                    imageWidth = 256.dp,
                    imageHeight = 128.dp,
                    imageMargin = 0.dp,
                ),
                TutorialSlideshowPageUiState(
                    textRes = 2,
                    imageRes = 20,
                    imageWidth = 48.dp,
                    imageHeight = 48.dp,
                    imageMargin = 16.dp,
                ),
            ),
            createViewModel().uiState.value.pages,
        )
    }

    private fun createViewModel(): TutorialSlideshowFullScreenViewModel =
        TutorialSlideshowFullScreenViewModel(
            savedStateHandle = SavedStateHandle(mapOf("slideshowType" to TYPE)),
            getTutorialSlideshow = mockGetTutorialSlideshow,
        )

    private fun slideshow(items: List<TutorialSlideshow.SlideshowItem>) =
        TutorialSlideshow(
            type = TYPE,
            nameRes = NAME_RES,
            shortDescriptionRes = 0,
            slideshowItems = items,
        )

    private fun item(format: TutorialSlideshow.ImageFormat, textRes: Int, imageRes: Int) =
        TutorialSlideshow.SlideshowItem(
            tutorialTextRes = textRes,
            tutorialImage = imageRes,
            tutorialImageFormat = format,
        )
}

private val TYPE = TutorialSlideshow.Type.CLICK_ACTION_TARGET
private const val NAME_RES = 42
