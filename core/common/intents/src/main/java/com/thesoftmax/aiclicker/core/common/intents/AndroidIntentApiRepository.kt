package com.thesoftmax.aiclicker.core.common.intents

/** Lists the constants of the Android [android.content.Intent] API available on this version of Android. */
interface AndroidIntentApiRepository {

    /** Get the actions of an intent starting an activity. */
    fun getStartActivityIntentActions(): List<AndroidIntentApi<String>>

    /** Get the flags of an intent starting an activity. */
    fun getStartActivityIntentFlags(): List<AndroidIntentApi<Int>>

    /** Get the flags of an intent sent as a broadcast. */
    fun getBroadcastIntentFlags(): List<AndroidIntentApi<Int>>
}
