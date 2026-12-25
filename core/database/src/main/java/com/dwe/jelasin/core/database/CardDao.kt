package com.dwe.jelasin.core.database

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CardDao {

    @Query(
        """
        SELECT topics.id, topics.name,
            COUNT(cards.id) AS cardCount,
            COUNT(CASE WHEN cards.dueAtMillis <= :nowMillis THEN 1 END) AS dueCount
        FROM topics
        LEFT JOIN cards ON cards.topicId = topics.id
        GROUP BY topics.id
        ORDER BY topics.name
        """
    )
    fun observeTopicsWithCounts(nowMillis: Long): Flow<List<TopicWithCounts>>

    @Query("SELECT * FROM cards WHERE dueAtMillis <= :nowMillis ORDER BY dueAtMillis")
    suspend fun getDueCards(nowMillis: Long): List<CardEntity>

    @Insert
    suspend fun insertCard(cardEntity: CardEntity): Long

    @Insert
    suspend fun insertTopic(topicEntity: TopicEntity): Long
}
