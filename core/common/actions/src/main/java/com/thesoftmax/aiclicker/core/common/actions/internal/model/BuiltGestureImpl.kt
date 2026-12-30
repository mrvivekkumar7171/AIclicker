package com.thesoftmax.aiclicker.core.common.actions.internal.model

import android.accessibilityservice.GestureDescription

import com.thesoftmax.aiclicker.core.common.actions.model.BuiltGesture
import com.thesoftmax.aiclicker.core.common.actions.model.HeldPointer

internal data class BuiltGestureImpl(
    override val chains: List<List<GestureDescription>>,
    override val heldPointer: HeldPointer?,
) : BuiltGesture
