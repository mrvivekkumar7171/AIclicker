package com.thesoftmax.aiclicker.core.common.navigation.navigator

import android.content.Context
import com.thesoftmax.aiclicker.core.common.navigation.NavigationEntryPoint
import dagger.hilt.EntryPoints

interface ReviewNavigator {
    fun startReviewActivity(context: Context)
}

fun Context.getReviewNavigator(): ReviewNavigator =
    EntryPoints
        .get(applicationContext, NavigationEntryPoint::class.java)
        .reviewNavigator()
