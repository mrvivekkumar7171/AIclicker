package com.thesoftmax.aiclicker.feature.tutorial.domain

import com.thesoftmax.aiclicker.feature.tutorial.data.mapping.toTutorialSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

import javax.inject.Inject

class GetTutorialSlideshowUseCase @Inject constructor() {

    /**
     * @param pageRange the pages of the slideshow to keep, null to keep them all.
     * @return the slideshow with only the pages in [pageRange], or null if the range is out of the slideshow pages.
     */
    operator fun invoke(type: TutorialSlideshow.Type, pageRange: IntRange? = null): TutorialSlideshow? {
        val slideshow = type.toTutorialSlideshow()
        if (pageRange == null) return slideshow
        if (pageRange.isEmpty() || pageRange.first < 0 || pageRange.last > slideshow.slideshowItems.lastIndex) return null

        return slideshow.copy(slideshowItems = slideshow.slideshowItems.slice(pageRange))
    }
}
