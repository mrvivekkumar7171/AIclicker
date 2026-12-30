package com.thesoftmax.aiclicker.core.common.navigation

import com.thesoftmax.aiclicker.core.common.navigation.navigator.DebuggingNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.DumbConfigNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.ReviewNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.ScenarioPickerNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.SmartConfigNavigator
import com.thesoftmax.aiclicker.core.common.navigation.navigator.TutorialNavigator
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface NavigationEntryPoint {

    fun debuggingNavigator(): DebuggingNavigator
    fun dumbConfigNavigator(): DumbConfigNavigator
    fun revenueNavigator(): RevenueNavigator
    fun reviewNavigator(): ReviewNavigator
    fun scenarioPickerNavigator(): ScenarioPickerNavigator
    fun smartConfigNavigator(): SmartConfigNavigator
    fun tutorialNavigator(): TutorialNavigator
}
