package com.thesoftmax.aiclicker.core.ui.navigation

import com.thesoftmax.aiclicker.core.common.overlays.navigation.AlertDestination

/**
 * An alert asking the user for the new position of an item in a list. The positions are displayed starting at 1, but
 * the destination arguments and the result are indexes, starting at 0.
 *
 * The alert is popped before calling [onIndexSelected]: it can navigate.
 * The overlay windows are not restored after a process death, holding [onIndexSelected] in the destination is safe.
 *
 * @param currentIndex the index of the item to move, displayed as the default position.
 * @param itemCount the number of items in the list.
 * @param onIndexSelected called with the selected index when the user confirms.
 */
class MoveToDialogDestination(
    val currentIndex: Int,
    val itemCount: Int,
    val onIndexSelected: (index: Int) -> Unit,
) : AlertDestination
