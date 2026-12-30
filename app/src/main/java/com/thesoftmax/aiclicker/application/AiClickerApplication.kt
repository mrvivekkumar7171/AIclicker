/*
 * Copyright (C) 2025 Kevin Buzeau
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.thesoftmax.aiclicker.application

import android.app.Application
import android.content.ComponentName
import com.thesoftmax.aiclicker.AiClickerService
import com.thesoftmax.aiclicker.BuildConfig
import com.thesoftmax.aiclicker.core.base.data.AppComponentsManager
import com.thesoftmax.aiclicker.core.base.lifecycle.ActivityLifecycleTracker
import com.thesoftmax.aiclicker.core.common.qstile.QSTileComponentsSync
import com.thesoftmax.aiclicker.core.common.quality.domain.ProcessExitReporter
import com.thesoftmax.aiclicker.feature.qstile.QSTileSlot1Service
import com.thesoftmax.aiclicker.feature.qstile.QSTileSlot2Service
import com.thesoftmax.aiclicker.feature.qstile.QSTileSlot3Service
import com.thesoftmax.aiclicker.feature.qstile.QSTileSlot4Service
import com.google.android.material.color.DynamicColors
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class AiClickerApplication : Application() {

    @Inject lateinit var appComponentsManager: AppComponentsManager
    @Inject lateinit var activityLifecycleTracker: ActivityLifecycleTracker
    @Inject lateinit var qsTileComponentsSync: QSTileComponentsSync
    @Inject lateinit var processExitReporter: ProcessExitReporter

    override fun onCreate() {
        super.onCreate()
        processExitReporter.reportPreviousExits()
        activityLifecycleTracker.register(this)

        val context = this
        appComponentsManager.apply {
            registerOriginalAppId(BuildConfig.APPLICATION_ID)
            registerAiClickerService(ComponentName(context, AiClickerService::class.java))
            registerTileServices(
                listOf(
                    ComponentName(context, QSTileSlot1Service::class.java),
                    ComponentName(context, QSTileSlot2Service::class.java),
                    ComponentName(context, QSTileSlot3Service::class.java),
                    ComponentName(context, QSTileSlot4Service::class.java),
                )
            )
        }
        qsTileComponentsSync.start()

        DynamicColors.applyToActivitiesIfAvailable(this)
    }
}