package com.thesoftmax.aiclicker.core.common.actions.utils

import com.thesoftmax.aiclicker.core.base.extensions.nextLongInOffset
import com.thesoftmax.aiclicker.core.common.actions.internal.utils.RANDOMIZATION_DURATION_MAX_OFFSET_MS

import kotlin.random.Random

/**
 * @param random the source for the randomization of the duration, or null for the exact value.
 * @return this pause duration, randomized by a few milliseconds when [random] is provided.
 */
fun Long.getPauseDurationMs(random: Random?): Long =
    random?.nextLongInOffset(this, RANDOMIZATION_DURATION_MAX_OFFSET_MS) ?: this