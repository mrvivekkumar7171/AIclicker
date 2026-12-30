package com.thesoftmax.aiclicker.core.common.backup.internal.base

import android.system.ErrnoException
import android.system.OsConstants

import com.thesoftmax.aiclicker.core.common.backup.model.BackupError

import java.io.IOException

/** Thrown when a file of the application data directory can't be written during an import. */
internal class AppDataWriteException(val error: BackupError, cause: Throwable) : IOException(cause)

/** @return the [BackupError] for an exception thrown while writing a file. */
internal fun Throwable.toWriteError(): BackupError = when {
    this is SecurityException -> BackupError.PERMISSION_LOST
    isNoSpaceError() -> BackupError.NO_SPACE
    else -> BackupError.WRITE_FAILED
}

// Free space can't be queried for a SAF document: the only way to know is the errno of the failed write.
private fun Throwable.isNoSpaceError(): Boolean =
    generateSequence(this) { it.cause }.any { throwable ->
        (throwable is ErrnoException && throwable.errno == OsConstants.ENOSPC)
                || throwable.message?.contains("ENOSPC") == true
    }
