package com.thesoftmax.aiclicker.feature.review.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.viewModels

import com.google.android.gms.tasks.Task
import com.google.android.play.core.review.ReviewInfo
import com.google.android.play.core.review.ReviewManager
import com.google.android.play.core.review.ReviewManagerFactory

import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ReviewActivity : ComponentActivity() {

    private val viewModel: ReviewViewModel by viewModels()

    private val reviewManager: ReviewManager by lazy {
        ReviewManagerFactory.create(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!viewModel.isUserCandidateForReview()) {
            Log.w(TAG, "User is not candidate for review, activity will stop")
            finish()
            return
        }

        Log.i(TAG, "Requesting ReviewInfo")
        reviewManager.requestReviewFlow()
            .addOnCompleteListener(::onReviewInfoTaskCompleted)
    }

    private fun onReviewInfoTaskCompleted(reviewInfoTask: Task<ReviewInfo>) {
        if (!reviewInfoTask.isSuccessful) {
            Log.w(TAG, "Can't request ReviewInfo: ${reviewInfoTask.exception}")
            finish()
            return
        }

        Log.i(TAG, "Starting review UI flow with ReviewInfo: ${reviewInfoTask.result}")
        reviewManager.launchReviewFlow(this, reviewInfoTask.result)
            .addOnCompleteListener { onReviewUiFlowCompleted() }
    }

    private fun onReviewUiFlowCompleted() {
        Log.i(TAG, "Review UI flow completed")

        viewModel.updateLastReviewRequestTimestamp()
        finish()
    }
}

private const val TAG = "ReviewActivity"
