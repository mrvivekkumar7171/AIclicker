package com.thesoftmax.aiclicker.feature.review.di

import com.thesoftmax.aiclicker.core.common.navigation.navigator.ReviewNavigator
import com.thesoftmax.aiclicker.feature.review.navigation.ReviewNavigatorImpl

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ReviewNavigationModule {

    @Binds
    @Singleton
    abstract fun bindReviewNavigator(impl: ReviewNavigatorImpl): ReviewNavigator
}
