package com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty

import android.content.Context

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp

import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

internal class MacroDroidConnector @Inject constructor(
    @ApplicationContext context: Context,
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
) : BroadcastThirdPartyConnector(
    context = context,
    ioDispatcher = ioDispatcher,
    app = ThirdPartyApp.MACRODROID,
    packageNames = listOf("com.arlosoft.macrodroid"),
)
