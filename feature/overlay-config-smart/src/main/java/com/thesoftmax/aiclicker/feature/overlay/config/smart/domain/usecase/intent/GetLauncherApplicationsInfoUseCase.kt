package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.intent

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationInfo
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

import javax.inject.Inject

/** Lists the activities visible on the Android launcher, from the caller coroutine. */
class GetLauncherApplicationsInfoUseCase @Inject constructor(
    private val applicationsRepository: AndroidApplicationsRepository,
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
) {

    /** @return the info of the launcher activities, sorted by application name, ignoring the case. */
    suspend operator fun invoke(): List<AndroidApplicationInfo> =
        withContext(ioDispatcher) {
            applicationsRepository.getLauncherApplicationsInfo()
                .sortedBy { it.name.lowercase() }
        }
}
