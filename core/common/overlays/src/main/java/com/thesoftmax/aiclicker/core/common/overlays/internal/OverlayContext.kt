package com.thesoftmax.aiclicker.core.common.overlays.internal

import android.content.Context
import android.content.ContextWrapper
import android.hardware.display.DisplayManager
import android.view.Display

/**
 * Context serving the WindowManager of another context.
 *
 * An overlay context is based on a display context, and such context provides its own WindowManager instance, without
 * the accessibility overlay window token AccessibilityService.getSystemService sets on its own one. Adding a
 * TYPE_ACCESSIBILITY_OVERLAY window without that token is rejected with a BadTokenException.
 *
 * AccessibilityService.createDisplayContext only restores that token from Android 11, and only on the context it
 * returns until Android 13, where it started returning a wrapper restoring it for the derived contexts as well. As
 * all overlay windows are added from this context, it must always serve the WindowManager of the accessibility
 * service.
 *
 * @param serviceContext the accessibility service, whose WindowManager is served on the default display.
 */
internal class OverlayWindowManagerContext(
    private val serviceContext: Context,
) : ContextWrapper(serviceContext.createDefaultDisplayContext()) {

    override fun getSystemService(name: String): Any? =
        if (name == WINDOW_SERVICE) serviceContext.getSystemService(name)
        else super.getSystemService(name)
}

/**
 * Get a context associated with the default display.
 *
 * The views of an overlay can request the display of their context (the text selection floating toolbar does, for
 * instance). As the application context is not associated with any display, such request throws and crashes the
 * application, so the base context of all overlays must be associated with the default display.
 */
private fun Context.createDefaultDisplayContext(): Context {
    val display = getSystemService(DisplayManager::class.java)
        ?.getDisplay(Display.DEFAULT_DISPLAY)
        ?: return this
    return createDisplayContext(display) ?: this
}
