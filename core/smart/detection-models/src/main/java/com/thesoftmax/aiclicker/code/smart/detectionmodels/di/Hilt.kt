package com.thesoftmax.aiclicker.code.smart.detectionmodels.di

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.OCRModelsRepository
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.OCRModelsRepositoryImpl
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.data.PlayAssetsModelRemoteDataSource
import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.data.RecognitionModelsRemoteDataSource

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class TextRecognitionModelsModule {

    @Binds
    @Singleton
    abstract fun bindsTextRecognitionModelsRepository(
        impl: OCRModelsRepositoryImpl,
    ): OCRModelsRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DetectionModelsModule {

    @Provides
    @Singleton
    internal fun providesRecognitionModelRemoteDataSource(
        dataSource: PlayAssetsModelRemoteDataSource,
    ): RecognitionModelsRemoteDataSource = dataSource
}
