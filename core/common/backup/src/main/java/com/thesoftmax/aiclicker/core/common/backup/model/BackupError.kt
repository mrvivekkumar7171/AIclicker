package com.thesoftmax.aiclicker.core.common.backup.model

/** The causes of a failed backup read, import or export. */
enum class BackupError {
    /** The file can't be read. */
    UNREADABLE,
    /** The file is not a AI Clicker backup. */
    NOT_A_BACKUP,
    /** A file can't be written. */
    WRITE_FAILED,
    /** There is not enough space to write a file. */
    NO_SPACE,
    /** The permission to access the file has been lost. */
    PERMISSION_LOST,
}
