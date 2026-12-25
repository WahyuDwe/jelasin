package com.dwe.jelasin.core.database.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.dwe.jelasin.core.database.CardDao
import com.dwe.jelasin.core.database.DefaultTopicsCallback
import com.dwe.jelasin.core.database.JelasinDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): JelasinDatabase =
        Room.databaseBuilder<JelasinDatabase>(context = context, name = "jelasin.db")
            .setDriver(AndroidSQLiteDriver())
            .addCallback(DefaultTopicsCallback)
            .build()

    @Provides fun provideDao(database: JelasinDatabase): CardDao = database.cardDao()
}
