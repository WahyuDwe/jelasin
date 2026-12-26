package com.dwe.jelasin.core.data

import com.dwe.jelasin.core.database.CardEntity
import com.dwe.jelasin.core.database.TopicWithCounts
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContainExactly
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.flow.first

class DefaultCardRepositoryTest : FunSpec({
    lateinit var dao: FakeCardDao
    lateinit var clock: FakeClock
    lateinit var repository: CardRepository

    beforeTest {
        dao = FakeCardDao()
        clock = FakeClock(nowMillis = 1_000)
        repository = DefaultCardRepository(cardDao = dao, clock = clock)
    }

    test("observeTopics maps database rows to topics") {
        dao.topics.value = listOf(TopicWithCounts(id = 1, name = "Kotlin", cardCount = 2, dueCount = 1))

        val topics = repository.observeTopics().first()

        topics.shouldContainExactly(Topic(id = 1, name = "Kotlin", cardCount = 2, dueCount = 1))
    }

    test("observeTopics uses the current time on every collection") {
        val topics = repository.observeTopics()
        topics.first()
        dao.lastNowMillis shouldBe 1_000

        clock.nowMillis = 5_000
        topics.first()

        dao.lastNowMillis shouldBe 5_000
    }


    test("new card is due immediately") {
        repository.addCard(
            topicId = 1,
            question = "apa itu async?",
            referenceAnswer = "coroutine yang mengembalikan Deferred, dan hasilnya diambil dengan await()",
        )
        dao.insertedCards.shouldContainExactly(
            CardEntity(
                topicId = 1,
                question = "apa itu async?",
                referenceAnswer = "coroutine yang mengembalikan Deferred, dan hasilnya diambil dengan await()",
                dueAtMillis = clock.nowMillis
            )
        )
    }
})