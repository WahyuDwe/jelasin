package com.dwe.jelasin.core.data

import com.dwe.jelasin.core.database.CardDao
import com.dwe.jelasin.core.database.CardEntity
import com.dwe.jelasin.core.database.TopicEntity
import com.dwe.jelasin.core.database.TopicWithCounts
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

internal class FakeCardDao : CardDao {
    val topics = MutableStateFlow<List<TopicWithCounts>>(emptyList())
    val insertedCards = mutableListOf<CardEntity>()
    var lastNowMillis: Long? = null

    override fun observeTopicsWithCounts(nowMillis: Long): Flow<List<TopicWithCounts>> {
        lastNowMillis = nowMillis
        return topics
    }

    override suspend fun getDueCards(nowMillis: Long): List<CardEntity> = error("Not Used")

    override suspend fun insertCard(cardEntity: CardEntity): Long {
        insertedCards += cardEntity
        return insertedCards.size.toLong()
    }

    override suspend fun insertTopic(topicEntity: TopicEntity): Long = error("Not Used")
}