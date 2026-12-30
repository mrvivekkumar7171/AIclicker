package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.intent

import android.content.ComponentName
import android.content.Intent

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationInfo
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

import javax.inject.Inject

/** Resolves the name and icon of the application owning an activity, from the caller coroutine. */
class GetActivityApplicationInfoUseCase @Inject constructor(
    private val applicationsRepository: AndroidApplicationsRepository,
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
) {

    /** @return the info of the application of the activity, or null if it can't be found on the device. */
    suspend operator fun invoke(componentName: ComponentName): AndroidApplicationInfo? =
        withContext(ioDispatcher) {
            applicationsRepository.getApplicationInfo(
                Intent(Intent.ACTION_MAIN).setComponent(componentName)
            )
        }
}
