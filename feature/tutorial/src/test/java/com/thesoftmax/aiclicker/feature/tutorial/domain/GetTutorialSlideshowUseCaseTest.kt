package com.thesoftmax.aiclicker.feature.tutorial.domain

import com.thesoftmax.aiclicker.feature.tutorial.data.mapping.toTutorialSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class GetTutorialSlideshowUseCaseTest {

    private val useCase = GetTutorialSlideshowUseCase()

    private val type = TutorialSlideshow.Type.IMAGE_CONDITION_DETECTION_AREA
    private val fullSlideshow = type.toTutorialSlideshow()

    @Test
    fun `all pages without range`() {
        assertEquals(fullSlideshow, useCase(type))
    }

    @Test
    fun `only the pages in range`() {
        val result = useCase(type, 1..2)

        assertEquals(fullSlideshow.copy(slideshowItems = fullSlideshow.slideshowItems.subList(1, 3)), result)
    }

    @Test
    fun `single page range`() {
        val result = useCase(type, 1..1)

        assertEquals(listOf(fullSlideshow.slideshowItems[1]), result?.slideshowItems)
    }

    @Test
    fun `slideshow info kept with a range`() {
        val result = useCase(type, 0..0)

        assertEquals(fullSlideshow.type, result?.type)
        assertEquals(fullSlideshow.nameRes, result?.nameRes)
        assertEquals(fullSlideshow.shortDescriptionRes, result?.shortDescriptionRes)
    }

    @Test
    fun `null for a range starting before the first page`() {
        assertNull(useCase(type, -1..0))
    }

    @Test
    fun `null for a range ending after the last page`() {
        assertNull(useCase(type, 0..fullSlideshow.slideshowItems.size))
    }

    @Test
    fun `null for an empty range`() {
        assertNull(useCase(type, 1..0))
    }
}
