package com.thesoftmax.aiclicker.feature.backup.navigation

import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

import com.thesoftmax.aiclicker.core.common.navigation.BackupRoute
import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.feature.backup.ui.export.ExportScreen
import com.thesoftmax.aiclicker.feature.backup.ui.home.BackupHomeScreen
import com.thesoftmax.aiclicker.feature.backup.ui.importing.ImportScreen
import com.thesoftmax.aiclicker.feature.backup.ui.importing.rememberBackupFilePicker

import kotlinx.serialization.Serializable

import javax.inject.Inject

@Serializable
internal data object ExportRoute

/** @param fileUri the backup file chosen by the user, provided by the DocumentProvider. */
@Serializable
internal data class ImportRoute(val fileUri: String)

/** The backup screens (home, export, import), entered with [BackupRoute]. */
internal class BackupScreenEntries @Inject constructor() : ScreenEntries {

    override fun NavGraphBuilder.register(navController: NavController) {
        composable<BackupRoute> {
            val pickBackupFile = rememberBackupFilePicker { fileUri ->
                navController.navigate(ImportRoute(fileUri.toString()))
            }

            BackupHomeScreen(
                onNavigateUp = dropUnlessResumed { navController.popBackStack<BackupRoute>(inclusive = true) },
                onExportClick = dropUnlessResumed { navController.navigate(ExportRoute) },
                onImportClick = dropUnlessResumed(block = pickBackupFile),
            )
        }
        composable<ExportRoute> {
            ExportScreen(
                onClose = { navController.popBackStack<ExportRoute>(inclusive = true) },
            )
        }
        composable<ImportRoute> {
            ImportScreen(
                onNavigateUp = { navController.popBackStack<ImportRoute>(inclusive = true) },
                onImportFinished = { navController.popBackStack<BackupRoute>(inclusive = true) },
            )
        }
    }
}
