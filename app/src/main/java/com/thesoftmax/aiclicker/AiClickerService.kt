/*
 * Copyright (C) 2024 Kevin Buzeau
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
package com.thesoftmax.aiclicker

import android.accessibilityservice.AccessibilityService
import android.annotation.SuppressLint
import android.app.Notification
import android.content.Intent
import android.os.Build
import android.util.Log
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent

import androidx.core.app.NotificationManagerCompat

import com.thesoftmax.aiclicker.core.base.Dumpable
import com.thesoftmax.aiclicker.core.base.extensions.requestFilterKeyEvents
import com.thesoftmax.aiclicker.core.base.extensions.startForegroundMediaProjectionServiceCompat
import com.thesoftmax.aiclicker.core.base.lifecycle.ActivityLifecycleTracker
import com.thesoftmax.aiclicker.core.base.notifications.NotificationIds
import com.thesoftmax.aiclicker.core.bitmaps.BitmapRepository
import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityServiceConnection
import com.thesoftmax.aiclicker.core.common.accessibility.domain.ScenarioStartOptions
import com.thesoftmax.aiclicker.core.common.actions.AndroidActionExecutor
import com.thesoftmax.aiclicker.core.common.overlays.OverlayWindowsController
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionPostNotification
import com.thesoftmax.aiclicker.core.common.quality.domain.QualityMetricsMonitor
import com.thesoftmax.aiclicker.core.common.quality.domain.QualityRepository
import com.thesoftmax.aiclicker.core.common.qstile.domain.QSTileActionHandler
import com.thesoftmax.aiclicker.core.common.qstile.domain.QSTileRepository
import com.thesoftmax.aiclicker.core.common.navigation.navigator.DumbConfigNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.ScenarioPickerNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.SmartConfigNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.getReviewNavigator
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.review.ReviewRepository
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialRepository
import com.thesoftmax.aiclicker.core.display.config.DisplayConfigManager
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.dumb.engine.DumbEngine
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingRepository
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import com.thesoftmax.aiclicker.localservice.LocalService
import com.thesoftmax.aiclicker.localservice.projection.MediaProjectionConsentRequester

import dagger.hilt.android.AndroidEntryPoint
import java.io.FileDescriptor
import java.io.PrintWriter
import javax.inject.Inject

/**
 * AccessibilityService implementation for the AiClicker.
 *
 * Started automatically by Android once the user has defined this service has an accessibility service, it provides
 * an API to start and stop the DetectorEngine correctly in order to display the overlay UI and record the screen for
 * clicks detection.
 * This API is offered through the [LocalService] class, which is instantiated in the
 * [LocalAccessibilityServiceConnection] object. This system is used instead of the usual binder interface because
 * an [AccessibilityService] already has its own binder, and it can't be changed. To access this local service,
 * use [LocalAccessibilityServiceConnection].
 *
 * We need this service to be an accessibility service in order to inject the detected event on the currently
 * displayed activity. This injection is made by the [dispatchGesture] method, which is called everytime an event has
 * been detected.
 */
@AndroidEntryPoint
class AiClickerService : AccessibilityService() {

    @Inject lateinit var localServiceConnection: LocalAccessibilityServiceConnection
    @Inject lateinit var overlayWindowsController: OverlayWindowsController
    @Inject lateinit var overlayBackStack: OverlayBackStack
    @Inject lateinit var smartConfigNavigator: SmartConfigNavigator
    @Inject lateinit var dumbConfigNavigator: DumbConfigNavigator
    @Inject lateinit var scenarioPickerNavigator: ScenarioPickerNavigator
    @Inject lateinit var displayConfigManager: DisplayConfigManager
    @Inject lateinit var smartProcessingRepository: SmartProcessingRepository
    @Inject lateinit var dumbEngine: DumbEngine
    @Inject lateinit var smartRepository: SmartRepository
    @Inject lateinit var dumbRepository: IDumbRepository
    @Inject lateinit var mediaProjectionConsentRequester: MediaProjectionConsentRequester
    @Inject lateinit var bitmapManager: BitmapRepository
    @Inject lateinit var qualityRepository: QualityRepository
    @Inject lateinit var qualityMetricsMonitor: QualityMetricsMonitor
    @Inject lateinit var settingsRepository: SettingsRepository
    @Inject lateinit var revenueRepository: IRevenueRepository
    @Inject lateinit var tileRepository: QSTileRepository
    @Inject lateinit var reviewRepository: ReviewRepository
    @Inject lateinit var actionExecutor: AndroidActionExecutor
    @Inject lateinit var debuggingRepository: DebuggingRepository
    @Inject lateinit var tutorialRepository: TutorialRepository
    @Inject lateinit var activityLifecycleTracker: ActivityLifecycleTracker

    private var isUnbinding: Boolean = false

    override fun onServiceConnected() {
        super.onServiceConnected()
        isUnbinding = false

        qualityMetricsMonitor.onServiceConnected()
        actionExecutor.init(this)

        tileRepository.setTileActionHandler(
            object : QSTileActionHandler {
                override fun isRunning(): Boolean = localServiceConnection.isServiceStarted()
                override fun startDumbScenario(dumbScenario: DumbScenario, options: ScenarioStartOptions) {
                    localServiceConnection.getLocalService()?.startDumbScenario(dumbScenario, options)
                }
                override fun startSmartScenario(
                    resultCode: Int,
                    data: Intent,
                    scenario: Scenario,
                    options: ScenarioStartOptions,
                ) {
                    localServiceConnection.getLocalService()?.startSmartScenario(resultCode, data, scenario, options)
                }
                override fun stop() {
                    localServiceConnection.getLocalService()?.stopScenario()
                }
            }
        )

        localServiceConnection.onAccessibilityServiceStarted(
            LocalService(
                context = this,
                overlayWindowsController = overlayWindowsController,
                overlayBackStack = overlayBackStack,
                smartConfigNavigator = smartConfigNavigator,
                dumbConfigNavigator = dumbConfigNavigator,
                scenarioPickerNavigator = scenarioPickerNavigator,
                smartProcessingRepository = smartProcessingRepository,
                dumbEngine = dumbEngine,
                smartRepository = smartRepository,
                dumbRepository = dumbRepository,
                mediaProjectionConsentRequester = mediaProjectionConsentRequester,
                revenueRepository = revenueRepository,
                settingsRepository = settingsRepository,
                debuggingRepository = debuggingRepository,
                tutorialRepository = tutorialRepository,
                onStart = ::onLocalServiceStarted,
                onForegroundChanged = ::onLocalServiceForegroundChanged,
                onCollapseNotificationShade = ::collapseNotificationShade,
                onStop = ::onLocalServiceStopped,
            )
        )
    }

    override fun onUnbind(intent: Intent?): Boolean {
        isUnbinding = true
        localServiceConnection.getLocalService()?.apply {
            stopScenario()
            release()
        }
        localServiceConnection.onAccessibilityServiceStopped()

        qualityMetricsMonitor.onServiceUnbind()
        actionExecutor.clear()
        return super.onUnbind(intent)
    }

    private fun onLocalServiceStarted(serviceNotification: Notification, isForeground: Boolean) {
        reviewRepository.onUserSessionStarted()
        qualityMetricsMonitor.onServiceForegroundStart()

        startServiceNotification(serviceNotification, isForeground)
        requestFilterKeyEvents(true)

        displayConfigManager.startMonitoring(this)
    }

    private fun onLocalServiceStopped() {
        qualityMetricsMonitor.onServiceForegroundEnd()
        reviewRepository.onUserSessionStopped()
        actionExecutor.resetState()

        // Starting the review task over one of our activities (e.g. ScenarioActivity stopping the scenario in its
        // onStart) can desync the activity lifecycle with the system, leading to a crash.
        // A review prompt would show up right after the accessibility permission was removed.
        if (!isUnbinding && reviewRepository.isUserCandidateForReview() && !activityLifecycleTracker.hasActiveActivity()) {
            Log.i(TAG, "User is candidate for review")
            getReviewNavigator().startReviewActivity(this)
        }

        requestFilterKeyEvents(false)
        stopForeground(STOP_FOREGROUND_REMOVE)
        NotificationManagerCompat.from(this).cancel(NotificationIds.FOREGROUND_SERVICE_NOTIFICATION_ID)

        displayConfigManager.stopMonitoring()
        bitmapManager.clearCache()
    }

    /** The loaded scenario type has changed: only a smart scenario has a projection to justify the foreground. */
    private fun onLocalServiceForegroundChanged(serviceNotification: Notification, isForeground: Boolean) {
        if (!isForeground) stopForeground(STOP_FOREGROUND_DETACH)
        startServiceNotification(serviceNotification, isForeground)
    }

    private fun startServiceNotification(serviceNotification: Notification, isForeground: Boolean) {
        if (isForeground) {
            startForegroundMediaProjectionServiceCompat(NotificationIds.FOREGROUND_SERVICE_NOTIFICATION_ID, serviceNotification)
        } else {
            postServiceNotification(serviceNotification)
        }
    }

    /** Below Android S, closing the system dialogs doesn't require BROADCAST_CLOSE_SYSTEM_DIALOGS. */
    @SuppressLint("MissingPermission")
    @Suppress("DEPRECATION")
    private fun collapseNotificationShade() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            performGlobalAction(GLOBAL_ACTION_DISMISS_NOTIFICATION_SHADE)
        } else {
            sendBroadcast(Intent(Intent.ACTION_CLOSE_SYSTEM_DIALOGS))
        }
    }

    @SuppressLint("MissingPermission")
    private fun postServiceNotification(notification: Notification) {
        if (!PermissionPostNotification().checkIfGranted(this)) return
        NotificationManagerCompat.from(this).notify(NotificationIds.FOREGROUND_SERVICE_NOTIFICATION_ID, notification)
    }

    @Suppress("DEPRECATION")
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)

        when (level) {
            // UI_HIDDEN is sent each time the scenario activity closes, which isn't memory pressure.
            TRIM_MEMORY_UI_HIDDEN,
            TRIM_MEMORY_RUNNING_MODERATE -> Unit

            TRIM_MEMORY_RUNNING_LOW,
            TRIM_MEMORY_RUNNING_CRITICAL,
            TRIM_MEMORY_BACKGROUND,
            TRIM_MEMORY_MODERATE,
            TRIM_MEMORY_COMPLETE -> {
                Log.i(TAG, "Trimming memory, level=$level")
                bitmapManager.clearCache()
            }
        }
    }

    override fun onKeyEvent(event: KeyEvent?): Boolean =
        (localServiceConnection.getLocalService() as? LocalService)?.onKeyEvent(event) ?: super.onKeyEvent(event)

    /**
     * Dump the state of the service via adb.
     * adb shell "dumpsys activity service com.thesoftmax.aiclicker"
     */
    override fun dump(fd: FileDescriptor?, writer: PrintWriter?, args: Array<out String>?) {
        if (writer == null) return

        writer.append("* AiClickerService:").println()
        writer.append(Dumpable.DUMP_DISPLAY_TAB)
            .append("- isStarted=").append("${localServiceConnection.isServiceStarted()}; ")
            .println()

        displayConfigManager.dump(writer)
        bitmapManager.dump(writer)
        overlayWindowsController.dump(writer)
        smartProcessingRepository.dump(writer)
        dumbEngine.dump(writer)
        actionExecutor.dump(writer)
        qualityRepository.dump(writer)

        revenueRepository.dump(writer)
        reviewRepository.dump(writer)
    }

    override fun onInterrupt() { /* Unused */ }
    override fun onAccessibilityEvent(event: AccessibilityEvent?) { /* Unused */ }
}

/** Tag for the logs. */
private const val TAG = "AiClickerService"