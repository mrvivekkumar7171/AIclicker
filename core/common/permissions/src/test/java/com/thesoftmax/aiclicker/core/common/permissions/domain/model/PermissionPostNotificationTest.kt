package com.thesoftmax.aiclicker.core.common.permissions.domain.model

import android.Manifest
import android.content.Context
import android.os.Build

import androidx.activity.result.ActivityResultLauncher
import androidx.test.core.app.ApplicationProvider

import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.TIRAMISU])
class PermissionPostNotificationTest {

    private val context: Context = ApplicationProvider.getApplicationContext()
    private val mockLauncher: ActivityResultLauncher<String> = mockk {
        every { launch(any()) } just runs
    }

    @Test
    fun `first request uses the android permission dialog`() {
        val isStarted = PermissionPostNotification().startRequestFlowIfNeeded(context, mockLauncher)

        assertTrue(isStarted)
        verify { mockLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) }
    }

    @Test
    fun `android permission dialog failure is reported`() {
        every { mockLauncher.launch(any()) } throws IllegalStateException()

        assertFalse(PermissionPostNotification().startRequestFlowIfNeeded(context, mockLauncher))
    }

    @Test
    fun `next requests use the settings of the device`() {
        val permission = PermissionPostNotification()
        permission.startRequestFlowIfNeeded(context, mockLauncher)

        permission.startRequestFlowIfNeeded(context, mockLauncher)

        verify(exactly = 1) { mockLauncher.launch(any()) }
    }

    @Test
    fun `request is saved for optional permissions`() {
        val permission = PermissionPostNotification(optional = true)
        assertFalse(permission.isOptionalAndRequestedBefore(context))

        permission.startRequestFlowIfNeeded(context, mockLauncher)

        assertTrue(permission.isOptionalAndRequestedBefore(context))
    }
}
