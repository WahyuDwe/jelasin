package com.dwe.jelasin.core.data.di

import com.dwe.jelasin.core.data.CardRepository
import com.dwe.jelasin.core.data.DefaultCardRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlin.time.Clock


@Module
@InstallIn(SingletonComponent::class)
internal interface DataModule {

    @Binds
    fun bindCardRepository(repository: DefaultCardRepository): CardRepository

    companion object {
        @Provides
        fun provideClock(): Clock = Clock.System
    }
}