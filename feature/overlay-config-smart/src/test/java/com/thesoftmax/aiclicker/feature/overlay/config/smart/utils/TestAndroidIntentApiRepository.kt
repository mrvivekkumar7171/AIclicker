package com.thesoftmax.aiclicker.feature.overlay.config.smart.utils

import android.content.Intent
import android.net.Uri

import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApi
import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApiRepository

/** Provides a few actions and flags, in no particular order. [Intent.ACTION_DEFAULT] is an alias of [Intent.ACTION_VIEW]. */
internal class TestAndroidIntentApiRepository : AndroidIntentApiRepository {

    override fun getStartActivityIntentActions(): List<AndroidIntentApi<String>> = listOf(
        intentApi(Intent.ACTION_VIEW, "VIEW"),
        intentApi(Intent.ACTION_MAIN, "MAIN"),
        intentApi(Intent.ACTION_DEFAULT, "DEFAULT"),
        intentApi(Intent.ACTION_DIAL, "DIAL"),
    )

    override fun getStartActivityIntentFlags(): List<AndroidIntentApi<Int>> = listOf(
        intentApi(Intent.FLAG_ACTIVITY_NO_HISTORY, "ACTIVITY NO HISTORY"),
        intentApi(Intent.FLAG_ACTIVITY_NEW_TASK, "ACTIVITY NEW TASK"),
        intentApi(Intent.FLAG_ACTIVITY_CLEAR_TOP, "ACTIVITY CLEAR TOP"),
    )

    override fun getBroadcastIntentFlags(): List<AndroidIntentApi<Int>> = listOf(
        intentApi(Intent.FLAG_RECEIVER_NO_ABORT, "RECEIVER NO ABORT"),
        intentApi(Intent.FLAG_RECEIVER_FOREGROUND, "RECEIVER FOREGROUND"),
    )

    private fun <T> intentApi(value: T, displayName: String): AndroidIntentApi<T> =
        AndroidIntentApi(value, displayName, Uri.parse("https://test.com/$displayName"))
}
