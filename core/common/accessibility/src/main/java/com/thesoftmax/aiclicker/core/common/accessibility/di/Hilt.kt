package com.thesoftmax.aiclicker.core.common.accessibility.di

import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityServiceConnection
import com.thesoftmax.aiclicker.core.common.accessibility.internal.LocalAccessibilityServiceConnectionImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AccessibilityModule {

    @Provides
    @Singleton
    internal fun providesAccessibilityServiceConnection(
        impl: LocalAccessibilityServiceConnectionImpl,
    ): LocalAccessibilityServiceConnection = impl
}