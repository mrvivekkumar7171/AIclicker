package com.thesoftmax.aiclicker.feature.backup.ui.importing

import android.content.ActivityNotFoundException
import android.net.Uri
import android.util.Log
import android.widget.Toast

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext

import com.thesoftmax.aiclicker.feature.backup.R

/**
 * Remember a launcher of the system file picker, opening a backup file.
 * A cancelled picker does nothing: the user stays on the current screen.
 *
 * @param onFilePicked called with the file chosen by the user.
 * @return opens the file picker.
 */
@Composable
internal fun rememberBackupFilePicker(onFilePicked: (Uri) -> Unit): () -> Unit {
    val context = LocalContext.current
    val currentOnFilePicked by rememberUpdatedState(onFilePicked)

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let { currentOnFilePicked(it) }
    }

    return remember(launcher, context) {
        {
            try {
                launcher.launch(BACKUP_MIME_TYPES)
            } catch (_: ActivityNotFoundException) {
                Log.e(TAG, "No application found to open a zip file.")
                Toast.makeText(context, R.string.backup_error_no_zip_picker_app, Toast.LENGTH_LONG).show()
            }
        }
    }
}

/** Some providers report zip files as raw binaries. */
private val BACKUP_MIME_TYPES = arrayOf(
    "application/zip",
    "application/x-zip-compressed",
    "application/x-zip",
    "application/octet-stream",
)

private const val TAG = "BackupFilePicker"
