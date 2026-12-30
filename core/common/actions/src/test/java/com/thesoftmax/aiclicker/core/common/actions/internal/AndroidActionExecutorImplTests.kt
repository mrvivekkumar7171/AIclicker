package com.thesoftmax.aiclicker.core.common.actions.internal

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.Build

import com.thesoftmax.aiclicker.core.common.actions.internal.gesture.GestureExecutor
import com.thesoftmax.aiclicker.core.common.actions.internal.notification.NotificationRequestExecutor
import com.thesoftmax.aiclicker.core.common.actions.internal.text.TextExecutor

import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mockito.doThrow
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class AndroidActionExecutorImplTests {

    private val intent = Intent(Intent.ACTION_BOOT_COMPLETED)

    private lateinit var service: AccessibilityService
    private lateinit var executor: AndroidActionExecutorImpl

    @Before
    fun setUp() {
        service = mock(AccessibilityService::class.java)
        executor = AndroidActionExecutorImpl(
            gestureExecutor = mock(GestureExecutor::class.java),
            notificationRequestExecutor = mock(NotificationRequestExecutor::class.java),
            textExecutor = mock(TextExecutor::class.java),
        )
        executor.init(service)
    }

    @Test
    fun sendBroadcast_sent() {
        executor.sendBroadcast(intent)

        verify(service).sendBroadcast(intent)
    }

    @Test
    fun sendBroadcast_protectedAction_doesNotThrow() {
        doThrow(SecurityException("Permission Denial")).`when`(service).sendBroadcast(intent)

        executor.sendBroadcast(intent)

        verify(service).sendBroadcast(intent)
    }
}
