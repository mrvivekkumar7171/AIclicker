package com.thesoftmax.aiclicker.core.common.backup.model

import android.net.Uri

/**
 * Information on a backup file.
 *
 * @param uri the uri of the file.
 * @param name the display name of the file.
 * @param sizeBytes the size of the file, if known.
 * @param createdAtMs the creation time of the backup, if known.
 * @param location the path of the folder containing the file, relative to its storage volume and separated by '/'.
 *   Empty for the volume root, null when it can't be derived from the uri.
 */
data class BackupFileInfo(
    val uri: Uri,
    val name: String,
    val sizeBytes: Long?,
    val createdAtMs: Long?,
    val location: String?,
)
