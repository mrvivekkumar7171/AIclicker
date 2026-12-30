package com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk

import com.android.billingclient.api.BillingResult

internal fun BillingResult.toLogString(): String =
    "[$responseCode]: $debugMessage"
