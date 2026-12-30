package com.thesoftmax.aiclicker.feature.review.navigation

import android.content.Context
import android.content.Intent
import com.thesoftmax.aiclicker.core.common.navigation.navigator.ReviewNavigator
import com.thesoftmax.aiclicker.feature.review.ui.ReviewActivity

import javax.inject.Inject

internal class ReviewNavigatorImpl @Inject constructor() : ReviewNavigator {

    override fun startReviewActivity(context: Context) {
        context.startActivity(
            Intent(context, ReviewActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
        )
    }
}
