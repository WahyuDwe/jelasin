package com.dwe.jelasin.core.database

data class TopicWithCounts (
    val id: Long,
    val name: String,
    val cardCount: Int,
    val dueCount: Int
)
