package com.thesoftmax.aiclicker.core.ui.navigation

import org.junit.Assert.assertEquals
import org.junit.Test

class AlertDialogDestinationTests {

    @Test
    fun `back defaults to the action of the dismiss button`() {
        var dismissCount = 0
        val destination = AlertDialogDestination(
            title = android.R.string.dialog_alert_title,
            message = android.R.string.unknownName,
            confirmButton = AlertDialogButton(android.R.string.ok),
            dismissButton = AlertDialogButton(android.R.string.cancel) { dismissCount++ },
        )

        destination.onBack()

        assertEquals(1, dismissCount)
    }

    @Test
    fun `back action replaces the action of the dismiss button`() {
        var dismissCount = 0
        var backCount = 0
        val destination = AlertDialogDestination(
            title = android.R.string.dialog_alert_title,
            message = android.R.string.unknownName,
            confirmButton = AlertDialogButton(android.R.string.ok),
            dismissButton = AlertDialogButton(android.R.string.cancel) { dismissCount++ },
            onBack = { backCount++ },
        )

        destination.onBack()

        assertEquals(0, dismissCount)
        assertEquals(1, backCount)
    }
}
