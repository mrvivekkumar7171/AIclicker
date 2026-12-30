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
import io.sentry.android.core.SentryAndroid
import javax.inject.Inject

@HiltAndroidApp
class AiClickerApplication : Application() {

    @Inject lateinit var appComponentsManager: AppComponentsManager
    @Inject lateinit var activityLifecycleTracker: ActivityLifecycleTracker
    @Inject lateinit var qsTileComponentsSync: QSTileComponentsSync
    @Inject lateinit var processExitReporter: ProcessExitReporter

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.SENTRY_DSN.isNotBlank()) {
            SentryAndroid.init(this) { options ->
                options.dsn = BuildConfig.SENTRY_DSN
                options.environment = if (BuildConfig.DEBUG) "debug" else "production"
                options.release = "${BuildConfig.APPLICATION_ID}@${BuildConfig.VERSION_NAME}+${BuildConfig.VERSION_CODE}"
            }
        }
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