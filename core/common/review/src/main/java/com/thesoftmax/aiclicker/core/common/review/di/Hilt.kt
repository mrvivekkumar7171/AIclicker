package com.thesoftmax.aiclicker.core.common.review.di

import com.thesoftmax.aiclicker.core.common.review.ReviewRepository
import com.thesoftmax.aiclicker.core.common.review.ReviewRepositoryImpl

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ReviewHiltModule {

    @Provides
    @Singleton
    internal fun providesReviewRepository(reviewRepository: ReviewRepositoryImpl): ReviewRepository =
        reviewRepository
}
