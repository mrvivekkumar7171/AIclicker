package com.thesoftmax.aiclicker.core.common.revenue.data.credits

data class CreditBatch(
    val id: String,
    val earnedAtMs: Long,
    val expiresAtMs: Long,
)
