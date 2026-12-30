package com.thesoftmax.aiclicker.feature.review.ui

import androidx.lifecycle.ViewModel
import com.thesoftmax.aiclicker.core.common.review.ReviewRepository

import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class ReviewViewModel @Inject constructor(private val reviewRepository: ReviewRepository) : ViewModel() {

    fun isUserCandidateForReview(): Boolean =
        reviewRepository.isUserCandidateForReview()

    fun updateLastReviewRequestTimestamp() {
        reviewRepository.updateLastReviewRequestTimestamp()
    }
}
