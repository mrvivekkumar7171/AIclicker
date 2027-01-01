package com.thesoftmax.aiclicker.feature.launcher.navigation

import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.dialog
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.SheetDialogContainer
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.SheetDialogProperties
import com.thesoftmax.aiclicker.core.common.navigation.BackupRoute
import com.thesoftmax.aiclicker.core.common.navigation.ScenarioTileRoute
import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.core.common.navigation.SubscriptionRoute

import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy.ScenarioCopyRoute
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy.ScenarioCopyScreen
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.creation.ScenarioCreationScreen
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.ScenarioListScreen
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ScenarioListUiState
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.migration.ConditionsMigrationScreen
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename.ScenarioRenameRoute
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.rename.ScenarioRenameScreen
import com.thesoftmax.aiclicker.feature.launcher.ui.settings.SettingsScreen
import com.thesoftmax.aiclicker.feature.launcher.ui.settings.permissions.PermissionsScreen

import kotlinx.serialization.Serializable

@Serializable
internal data object ScenarioListRoute

@Serializable
internal data object ScenarioCreationRoute

@Serializable
internal data object ConditionsMigrationRoute

/** @param scrollToPro true to show the Pro purchase field, at the bottom of the settings. */
@Serializable
internal data class SettingsRoute(val scrollToPro: Boolean = false)

@Serializable
internal data object PermissionsRoute

/**
 * Screens of the [com.thesoftmax.aiclicker.scenarios.ScenarioActivity].
 *
 * @param screenEntries the screens contributed to this graph by other feature modules.
 */
@Composable
fun ScenarioNavHost(
    onStartScenario: (scenario: Identifiable) -> Unit,
    screenEntries: Set<ScreenEntries>,
    openSubscription: Boolean = false,
    onSubscriptionOpened: () -> Unit = {},
    resetToHomeRequest: Int = 0,
) {
    val navController = rememberNavController()

    LaunchedEffect(resetToHomeRequest) {
        if (resetToHomeRequest > 0) {
            navController.popBackStack(navController.graph.startDestinationId, inclusive = false)
        }
    }

    LaunchedEffect(openSubscription) {
        if (openSubscription) {
            navController.navigate(SubscriptionRoute) { launchSingleTop = true }
            onSubscriptionOpened()
        }
    }

    // Same horizontal slide as the system Activity transitions, used by the screens outside of this graph
    NavHost(
        navController = navController,
        startDestination = ScenarioListRoute,
        enterTransition = { slideIntoContainer(SlideDirection.Start) },
        exitTransition = { slideOutOfContainer(SlideDirection.Start) },
        popEnterTransition = { slideIntoContainer(SlideDirection.End) },
        popExitTransition = { slideOutOfContainer(SlideDirection.End) },
    ) {
        composable<ScenarioListRoute> {
            ScenarioListScreen(
                onStartScenario = { onStartScenario(it.scenario) },
                onCreateScenario = { navController.navigate(ScenarioCreationRoute) },
                onCopyScenario = { item ->
                    navController.navigate(
                        ScenarioCopyRoute(
                            scenarioId = item.scenario.id.databaseId,
                            isSmart = item is ScenarioListUiState.Item.ScenarioItem.Smart,
                            defaultName = item.displayName,
                        )
                    )
                },
                onRenameScenario = { item ->
                    navController.navigate(
                        ScenarioRenameRoute(
                            scenarioId = item.scenario.id.databaseId,
                            isSmart = item is ScenarioListUiState.Item.ScenarioItem.Smart,
                            currentName = item.displayName,
                        )
                    )
                },
                onTileClicked = { item ->
                    navController.navigate(
                        ScenarioTileRoute(
                            scenarioId = item.scenario.id.databaseId,
                            isSmart = item is ScenarioListUiState.Item.ScenarioItem.Smart,
                            scenarioName = item.displayName,
                        )
                    )
                },
                onBackupClicked = { navController.navigate(BackupRoute) },
                onConditionMigrationRequired = {
                    // The list requests it again when the Activity is recreated, the dialog is already shown
                    navController.navigate(ConditionsMigrationRoute) { launchSingleTop = true }
                },
                onSettingsClicked = { navController.navigate(SettingsRoute()) },
                onProSettingsClicked = { navController.navigate(SubscriptionRoute) },
            )
        }
        composable<SettingsRoute> {
            SettingsScreen(
                onNavigateUp = { navController.popBackStack<SettingsRoute>(inclusive = true) },
                onSubscriptionClick = { navController.navigate(SubscriptionRoute) },
                onPermissionsClick = { navController.navigate(PermissionsRoute) },
            )
        }
        composable<PermissionsRoute> {
            PermissionsScreen(onNavigateUp = { navController.popBackStack<PermissionsRoute>(inclusive = true) })
        }
        dialog<ScenarioCreationRoute>(dialogProperties = SheetDialogProperties) {
            SheetDialogContainer {
                ScenarioCreationScreen(
                    onDismiss = { navController.popBackStack<ScenarioCreationRoute>(inclusive = true) },
                )
            }
        }
        dialog<ScenarioCopyRoute>(dialogProperties = AlertDialogProperties) {
            ScenarioCopyScreen(
                onDismiss = { navController.popBackStack<ScenarioCopyRoute>(inclusive = true) },
            )
        }
        dialog<ScenarioRenameRoute>(dialogProperties = AlertDialogProperties) {
            ScenarioRenameScreen(
                onDismiss = { navController.popBackStack<ScenarioRenameRoute>(inclusive = true) },
            )
        }
        dialog<ConditionsMigrationRoute>(dialogProperties = BlockingAlertDialogProperties) {
            ConditionsMigrationScreen(
                onDismiss = { navController.popBackStack<ConditionsMigrationRoute>(inclusive = true) },
            )
        }
        screenEntries.forEach { entries -> with(entries) { register(navController) } }
    }
}

/** As the View based dialogs, touching outside of the alert doesn't dismiss it. */
private val AlertDialogProperties = DialogProperties(dismissOnClickOutside = false)

/** Alert that can only be closed with its own buttons. */
private val BlockingAlertDialogProperties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
