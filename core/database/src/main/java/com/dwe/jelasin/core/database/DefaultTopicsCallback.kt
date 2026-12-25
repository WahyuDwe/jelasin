package com.dwe.jelasin.core.database

import androidx.room3.RoomDatabase
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

internal object DefaultTopicsCallback : RoomDatabase.Callback() {
    override suspend fun onCreate(connection: SQLiteConnection) {
        connection.execSQL(
            """
        INSERT INTO topics (name) VALUES    
            ('Kotlin'),
            ('Coroutine & Flow'),
            ('Jetpack Compose')
        """,
        )
    }
}
