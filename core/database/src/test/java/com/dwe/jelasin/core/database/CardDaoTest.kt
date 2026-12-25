package com.dwe.jelasin.core.database

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import app.cash.turbine.test
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContainExactly
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.flow.first

class CardDaoTest :
    FunSpec({
      lateinit var database: JelasinDatabase
      lateinit var dao: CardDao

      beforeTest {
        database =
            Room.inMemoryDatabaseBuilder<JelasinDatabase>().setDriver(BundledSQLiteDriver()).build()
        dao = database.cardDao()
      }

      afterTest {
        database.close()
      }

      test("getDueCards returns past and exactly due cards, oldest first") {
        val topicId = dao.insertTopic(TopicEntity(name = "Kotlin"))
        dao.insertCard(card(topicId, question = "future", dueAtMillis = 1_001))
        dao.insertCard(card(topicId, question = "now", dueAtMillis = 1_000))
        dao.insertCard(card(topicId, question = "past", dueAtMillis = 500))

        val dueCards = dao.getDueCards(nowMillis = 1_000)

        dueCards.map { it.question }.shouldContainExactly("past", "now")
      }

      test("counts all cards and due cards per topic") {
        val topicId = dao.insertTopic(TopicEntity(name = "Kotlin"))
        dao.insertCard(card(topicId, dueAtMillis = 500))
        dao.insertCard(card(topicId, dueAtMillis = 2_000))

        val topic = dao.observeTopicsWithCounts(nowMillis = 1_000).first().single()

        topic shouldBe
            TopicWithCounts(
                id = topicId,
                name = "Kotlin",
                cardCount = 2,
                dueCount = 1,
            )
      }

      test("topic without cards is kept with zero counts") {
        val topicId = dao.insertTopic(TopicEntity(name = "Compose"))

        val topic = dao.observeTopicsWithCounts(nowMillis = 1_000).first().single()

        topic shouldBe
            TopicWithCounts(
                id = topicId,
                name = "Compose",
                cardCount = 0,
                dueCount = 0,
            )
      }

      test("topics are emitted again after a card is inserted") {
        val topicId = dao.insertTopic(TopicEntity(name = "Kotlin"))

        dao.observeTopicsWithCounts(nowMillis = 1_000).test {
          awaitItem().single().cardCount shouldBe 0

          dao.insertCard(card(topicId, dueAtMillis = 1_000))

          awaitItem().single().cardCount shouldBe 1
        }
      }
    })

private fun card(
    topicId: Long,
    question: String = "What is a coroutine?",
    dueAtMillis: Long,
) =
    CardEntity(
        topicId = topicId,
        question = question,
        referenceAnswer = "A suspendable computation",
        dueAtMillis = dueAtMillis,
    )
