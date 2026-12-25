package com.dwe.jelasin.core.database

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [TopicEntity::class, CardEntity::class],
    version = 1,
)
internal abstract class JelasinDatabase : RoomDatabase() {
  abstract fun cardDao(): CardDao
}
