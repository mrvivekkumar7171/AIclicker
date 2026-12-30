package com.thesoftmax.aiclicker.core.common.permissions.domain.model

import android.app.Application
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings

import androidx.activity.result.ActivityResultLauncher
import androidx.test.core.app.ApplicationProvider

import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.N, Build.VERSION_CODES.TIRAMISU])
class PermissionTaskerRunTasksTest {

    private val context: Application = ApplicationProvider.getApplicationContext()
    private val mockLauncher: ActivityResultLauncher<String> = mockk {
        every { launch(any()) } just runs
    }

    @Test
    fun `permission is in the manifest`() {
        val packageInfo = context.packageManager.getPackageInfo(context.packageName, PackageManager.GET_PERMISSIONS)

        assertTrue(packageInfo.requestedPermissions.orEmpty().contains(RUN_TASKS_PERMISSION))
    }

    @Test
    fun `granted state is the android one`() {
        assertFalse(PermissionTaskerRunTasks().checkIfGranted(context))

        shadowOf(context).grantPermissions(RUN_TASKS_PERMISSION)
        assertTrue(PermissionTaskerRunTasks().checkIfGranted(context))

        shadowOf(context).denyPermissions(RUN_TASKS_PERMISSION)
        assertFalse(PermissionTaskerRunTasks().checkIfGranted(context))
    }

    @Test
    fun `first request uses the android permission dialog`() {
        val isStarted = PermissionTaskerRunTasks().startRequestFlowIfNeeded(context, mockLauncher)

        assertTrue(isStarted)
        verify { mockLauncher.launch(RUN_TASKS_PERMISSION) }
    }

    @Test
    fun `next requests use the settings of the app`() {
        val permission = PermissionTaskerRunTasks()
        permission.startRequestFlowIfNeeded(context, mockLauncher)

        assertTrue(permission.startRequestFlowIfNeeded(context, mockLauncher))

        verify(exactly = 1) { mockLauncher.launch(any()) }
        val intent = shadowOf(context).nextStartedActivity
        assertEquals(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, intent.action)
        assertEquals("package:${context.packageName}", intent.dataString)
    }
}

private const val RUN_TASKS_PERMISSION = "net.dinglisch.android.tasker.PERMISSION_RUN_TASKS"
