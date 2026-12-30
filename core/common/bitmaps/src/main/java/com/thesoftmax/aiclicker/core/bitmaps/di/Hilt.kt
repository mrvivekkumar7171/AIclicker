package com.thesoftmax.aiclicker.core.bitmaps.di

import android.content.Context

import com.thesoftmax.aiclicker.core.bitmaps.BitmapRepository
import com.thesoftmax.aiclicker.core.bitmaps.internal.AppDataDir
import com.thesoftmax.aiclicker.core.bitmaps.internal.BitmapRepositoryImpl

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

import java.io.File
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class BitmapsModule {

    @Binds
    @Singleton
    abstract fun bindBitmapRepository(impl: BitmapRepositoryImpl): BitmapRepository

    companion object {

        @Provides
        @AppDataDir
        fun providesAppDataDir(@ApplicationContext context: Context): File =
            context.filesDir
    }
}
