package com.thesoftmax.aiclicker.core.common.backup.di

import com.thesoftmax.aiclicker.core.common.backup.BackupRepository
import com.thesoftmax.aiclicker.core.common.backup.ImportedScenariosHolder
import com.thesoftmax.aiclicker.core.common.backup.internal.BackupRepositoryImpl
import com.thesoftmax.aiclicker.core.common.backup.internal.ImportedScenariosHolderImpl

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class BackupModule {

    @Binds
    abstract fun bindBackupRepository(impl: BackupRepositoryImpl): BackupRepository

    @Binds
    abstract fun bindImportedScenariosHolder(impl: ImportedScenariosHolderImpl): ImportedScenariosHolder
}
