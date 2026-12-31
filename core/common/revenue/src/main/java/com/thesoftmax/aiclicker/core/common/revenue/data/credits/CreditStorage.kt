package com.thesoftmax.aiclicker.core.common.revenue.data.credits

interface CreditStorage {
    fun readRaw(): String?
    fun writeRaw(value: String)
}
