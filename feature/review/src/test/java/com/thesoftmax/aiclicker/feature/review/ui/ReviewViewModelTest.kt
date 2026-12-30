package com.thesoftmax.aiclicker.feature.review.ui

import com.thesoftmax.aiclicker.core.common.review.ReviewRepository

import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReviewViewModelTest {

    private val mockReviewRepository: ReviewRepository = mockk(relaxed = true)

    @Test
    fun `user is candidate for review`() {
        every { mockReviewRepository.isUserCandidateForReview() } returns true

        assertTrue(ReviewViewModel(mockReviewRepository).isUserCandidateForReview())
    }

    @Test
    fun `user is not candidate for review`() {
        every { mockReviewRepository.isUserCandidateForReview() } returns false

        assertFalse(ReviewViewModel(mockReviewRepository).isUserCandidateForReview())
    }

    @Test
    fun `last review request timestamp is updated`() {
        ReviewViewModel(mockReviewRepository).updateLastReviewRequestTimestamp()

        verify { mockReviewRepository.updateLastReviewRequestTimestamp() }
    }
}
