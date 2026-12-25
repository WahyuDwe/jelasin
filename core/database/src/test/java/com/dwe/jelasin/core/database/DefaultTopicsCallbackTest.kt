package com.dwe.jelasin.core.database

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContainExactly
import kotlinx.coroutines.flow.first

class DefaultTopicsCallbackTest :
    FunSpec({
      test("new database contains the default topics") {
        val database =
            Room.inMemoryDatabaseBuilder<JelasinDatabase>()
                .setDriver(BundledSQLiteDriver())
                .addCallback(DefaultTopicsCallback)
                .build()

        val topics = database.cardDao().observeTopicsWithCounts(nowMillis = 0).first()
        topics.map { it.name }.shouldContainExactly("Coroutine & Flow", "Jetpack Compose", "Kotlin")

        database.close()
      }
    })
