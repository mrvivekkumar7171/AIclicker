package com.thesoftmax.aiclicker.core.ui.utils

import android.os.Build
import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.ui.R

@DrawableRes
fun notificationIconResId(): Int =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) R.drawable.ic_notification_vector
    else R.drawable.ic_action_notification