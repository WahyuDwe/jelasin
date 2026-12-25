package com.dwe.jelasin.feature.home

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class HomeStateTest : FunSpec({

    test("dueCount is the sum of due cards across topics") {
        val state = HomeState(topics = listOf(topic(due = 4), topic(due = 0), topic(due = 3)))

        state.dueCount shouldBe 7
        state.canStartPractice shouldBe true
    }

    test("practice cannot start when no card is due") {
        HomeState(topics = listOf(topic(due = 0))).canStartPractice shouldBe false
    }

    test("practice cannot start without topics") {
        HomeState().canStartPractice shouldBe false
    }
})

private fun topic(due: Int) = TopicSummary(name = "Kotlin", cardCount = 10, dueCount = due)
