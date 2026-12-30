package com.thesoftmax.aiclicker.feature.backup.di

import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.feature.backup.navigation.BackupScreenEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(SingletonComponent::class)
internal abstract class BackupScreensModule {

    @Binds
    @IntoSet
    abstract fun bindsBackupScreenEntries(entries: BackupScreenEntries): ScreenEntries
}
