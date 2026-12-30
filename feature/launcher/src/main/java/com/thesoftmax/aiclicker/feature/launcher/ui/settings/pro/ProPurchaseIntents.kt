package com.thesoftmax.aiclicker.feature.launcher.ui.settings.pro

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.widget.Toast

import com.thesoftmax.aiclicker.feature.launcher.R

internal fun Context.copyPurchaseInfo(purchaseInfo: String?) {
    if (purchaseInfo == null) return

    getSystemService(ClipboardManager::class.java)
        ?.setPrimaryClip(ClipData.newPlainText(getString(R.string.button_pro_copy_info), purchaseInfo))
        ?: return

    // Since Android 13, the system confirms the copy itself.
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        Toast.makeText(this, R.string.toast_pro_info_copied, Toast.LENGTH_SHORT).show()
    }
}
