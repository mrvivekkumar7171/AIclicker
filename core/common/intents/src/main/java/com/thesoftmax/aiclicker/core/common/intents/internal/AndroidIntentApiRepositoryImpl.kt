package com.thesoftmax.aiclicker.core.common.intents.internal

import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApi
import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApiRepository
import com.thesoftmax.aiclicker.core.common.intents.internal.actions.getAndroidAPIStartActivityIntentActions
import com.thesoftmax.aiclicker.core.common.intents.internal.actions.toAndroidIntentActions
import com.thesoftmax.aiclicker.core.common.intents.internal.flags.getAndroidAPIBroadcastIntentFlags
import com.thesoftmax.aiclicker.core.common.intents.internal.flags.getAndroidAPIStartActivityIntentFlags
import com.thesoftmax.aiclicker.core.common.intents.internal.flags.toAndroidIntentFlags

import javax.inject.Inject

internal class AndroidIntentApiRepositoryImpl @Inject constructor() : AndroidIntentApiRepository {

    override fun getStartActivityIntentActions(): List<AndroidIntentApi<String>> =
        getAndroidAPIStartActivityIntentActions().toAndroidIntentActions()

    override fun getStartActivityIntentFlags(): List<AndroidIntentApi<Int>> =
        getAndroidAPIStartActivityIntentFlags().toAndroidIntentFlags()

    override fun getBroadcastIntentFlags(): List<AndroidIntentApi<Int>> =
        getAndroidAPIBroadcastIntentFlags().toAndroidIntentFlags()
}
