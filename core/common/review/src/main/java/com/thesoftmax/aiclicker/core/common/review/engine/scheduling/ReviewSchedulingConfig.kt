package com.thesoftmax.aiclicker.core.common.review.engine.scheduling

import kotlin.time.Duration.Companion.days

/** Delay minimum before the first review requests (two weeks) */
internal val DELAY_BEFORE_FIRST_REVIEW_REQUEST_MS: Long =
    14.days.inWholeMilliseconds

/** Delay minimum between two review requests (one month) */
internal val DELAY_BETWEEN_REVIEW_REQUEST_MS: Long =
    30.days.inWholeMilliseconds
