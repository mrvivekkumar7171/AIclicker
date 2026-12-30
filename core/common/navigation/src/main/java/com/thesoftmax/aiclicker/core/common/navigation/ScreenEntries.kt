package com.thesoftmax.aiclicker.core.common.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder

/**
 * The Compose screens declared by a module, hosted in the NavHost of another module.
 *
 * Contributed to the host with a Hilt multibinding, once per module:
 * ```
 * @Binds @IntoSet
 * abstract fun bindsMyScreenEntries(entries: MyScreenEntries): ScreenEntries
 * ```
 * Other modules navigate to the module's entry screens through the public routes declared in
 * core:common:navigation, such as [BackupRoute]. Every other destination and route stays internal to its module.
 */
interface ScreenEntries {

    /** Add the destinations of the module to the graph, navigating between them with [navController]. */
    fun NavGraphBuilder.register(navController: NavController)
}
