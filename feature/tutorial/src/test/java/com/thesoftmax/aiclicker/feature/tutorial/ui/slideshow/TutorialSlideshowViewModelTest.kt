package com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow

import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

import org.junit.Assert.assertEquals
import org.junit.Test

class TutorialSlideshowViewModelTest {

    @Test
    fun `slideshow name as title`() {
        val viewModel = createViewModel(slideshow(items = listOf(item(TutorialSlideshow.ImageFormat.ICON))))

        assertEquals(NAME_RES, viewModel.uiState.value.titleRes)
    }

    @Test
    fun `one page per slideshow item, in order`() {
        val viewModel = createViewModel(
            slideshow(
                items = listOf(
                    item(TutorialSlideshow.ImageFormat.ICON, textRes = 1, imageRes = 10),
                    item(TutorialSlideshow.ImageFormat.IMAGE_SQUARE, textRes = 2, imageRes = 20),
                ),
            ),
        )

        assertEquals(
            listOf(
                TutorialSlideshowPageUiState(
                    textRes = 1,
                    imageRes = 10,
                    imageWidth = 48.dp,
                    imageHeight = 48.dp,
                    imageMargin = 16.dp,
                ),
                TutorialSlideshowPageUiState(
                    textRes = 2,
                    imageRes = 20,
                    imageWidth = 128.dp,
                    imageHeight = 128.dp,
                    imageMargin = 0.dp,
                ),
            ),
            viewModel.uiState.value.pages,
        )
    }

    @Test
    fun `image size from the image format`() {
        TutorialSlideshow.ImageFormat.entries.forEach { format ->
            val page = createViewModel(slideshow(items = listOf(item(format)))).uiState.value.pages.single()

            assertEquals(format.widthDp.dp, page.imageWidth)
            assertEquals(format.heightDp.dp, page.imageHeight)
            assertEquals(format.marginDp.dp, page.imageMargin)
        }
    }

    private fun createViewModel(slideshow: TutorialSlideshow): TutorialSlideshowViewModel =
        TutorialSlideshowViewModel(TutorialSlideshowDestination(slideshow, onDismissed = {}))

    private fun slideshow(items: List<TutorialSlideshow.SlideshowItem>) =
        TutorialSlideshow(
            type = TutorialSlideshow.Type.ACTIONS_LIST,
            nameRes = NAME_RES,
            shortDescriptionRes = 0,
            slideshowItems = items,
        )

    private fun item(format: TutorialSlideshow.ImageFormat, textRes: Int = 1, imageRes: Int = 2) =
        TutorialSlideshow.SlideshowItem(
            tutorialTextRes = textRes,
            tutorialImage = imageRes,
            tutorialImageFormat = format,
        )
}

private const val NAME_RES = 42
