package com.thesoftmax.aiclicker.core.database.backup

import com.thesoftmax.aiclicker.core.domain.model.backup.SmartScenarioBackup
import com.thesoftmax.aiclicker.core.domain.model.backup.SmartScenarioBackupDecodeResult

internal fun SmartScenarioBackupDecodeResult.backupOrNull(): SmartScenarioBackup? =
    (this as? SmartScenarioBackupDecodeResult.Decoded)?.backup
