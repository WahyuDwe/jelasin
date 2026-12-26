package com.dwe.jelasin.core.data

import com.dwe.jelasin.core.database.CardDao
import com.dwe.jelasin.core.database.CardEntity
import com.dwe.jelasin.core.database.TopicWithCounts
import javax.inject.Inject
import kotlin.time.Clock
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

internal class DefaultCardRepository
@Inject
constructor(
    private val cardDao: CardDao,
    private val clock: Clock,
) : CardRepository {
    override fun observeTopics(): Flow<List<Topic>> = flow {
        val topics =
            cardDao.observeTopicsWithCounts(nowMillis()).map { rows -> rows.map { it.toTopic() } }
        emitAll(topics)
    }

    override suspend fun addCard(
        topicId: Long,
        question: String,
        referenceAnswer: String,
    ) {
        cardDao.insertCard(
            cardEntity = CardEntity(
                topicId = topicId,
                question = question,
                referenceAnswer = referenceAnswer,
                dueAtMillis = nowMillis()
            )
        )
    }

    private fun nowMillis(): Long = clock.now().toEpochMilliseconds()
}

private fun TopicWithCounts.toTopic() = Topic(
    id = id,
    name = name,
    cardCount = cardCount,
    dueCount = dueCount
)
