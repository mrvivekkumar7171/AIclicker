package com.thesoftmax.aiclicker.core.smart.debugging.utils

import android.annotation.SuppressLint

/** Format this value as a displayable confidence rate. */
@SuppressLint("DefaultLocale")
fun Double.formatDebugConfidenceRate(): String =
    "${String.format("%.2f", (this * 100).coerceIn(0.0, 100.0))} % "