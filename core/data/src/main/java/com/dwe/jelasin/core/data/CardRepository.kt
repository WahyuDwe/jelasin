package com.dwe.jelasin.core.data

import kotlinx.coroutines.flow.Flow

interface CardRepository {
    fun observeTopics(): Flow<List<Topic>>

    suspend fun addCard(topicId: Long, question: String, referenceAnswer: String)
}
