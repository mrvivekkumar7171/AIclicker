package com.thesoftmax.aiclicker.core.common.overlays.navigation

/**
 * A screen of the overlay UI.
 *
 * Not sealed: feature modules declare their own destinations. The window a destination is displayed in is defined by
 * the sub interface it implements.
 */
interface OverlayDestination

/**
 * Displayed in the floating, non focusable menu window. Touches outside of it reach the application below.
 *
 * Each menu has its own position per orientation: it is saved when the menu is dismissed, and restored when a menu with
 * the same [menuPositionKey] is displayed again.
 */
interface MenuDestination : OverlayDestination {

    /**
     * Identifies the saved positions of this menu. Must be unique, and must never change: the destination classes are
     * renamed by the minification, and a new key loses the positions saved by the users.
     */
    val menuPositionKey: String

    /** The position of the menu until the user moves it. */
    val defaultMenuPosition: MenuDefaultPosition
        get() = MenuDefaultPosition.Left

    /**
     * True to use the position shared by all menus before they had their own, while this menu has none saved for the
     * orientation.
     */
    val usesLegacyMenuPosition: Boolean
        get() = false
}

/**
 * Displayed in the focusable, fullscreen dialog window.
 *
 * Whether it hides the previous dialog or is displayed over it is chosen by the caller, see [OverlayBackStack.push].
 */
interface DialogDestination : OverlayDestination

/**
 * Displayed in the dialog window as a centered alert instead of a sheet. The window draws its container, the content
 * is usually an AlertDialogContent of core:common:designsystem.
 *
 * Always displayed over the current dialog, whatever the displayOverCurrent value given to [OverlayBackStack.push].
 * For a simple message with buttons, push an AlertDialogDestination of core:common:ui.
 */
interface AlertDestination : DialogDestination

/**
 * Displayed in the fullscreen window, over all the other windows, for the splash screens over the overlay UI
 * (tutorials...).
 *
 * Not part of the back stack, it can't be pushed: set it with [OverlayBackStack.setFullscreen]. The back stack below
 * it keeps working, and its top entry stays RESUMED.
 */
interface FullscreenDestination : OverlayDestination
