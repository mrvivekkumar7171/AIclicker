package com.thesoftmax.aiclicker.core.common.review.engine.scheduling

import android.content.Context


internal fun isLastReviewRequestOldEnough(context: Context, lastRequestTs: Long?): Boolean =
    if (lastRequestTs == null)
        (context.appInstallTimestamp + DELAY_BEFORE_FIRST_REVIEW_REQUEST_MS) < System.currentTimeMillis()
    else
        (lastRequestTs + DELAY_BETWEEN_REVIEW_REQUEST_MS) < System.currentTimeMillis()


private val Context.appInstallTimestamp: Long
    get() = packageManager.getPackageInfo(packageName, 0).firstInstallTime
