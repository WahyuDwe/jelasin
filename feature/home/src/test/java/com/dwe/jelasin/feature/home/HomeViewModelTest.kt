package com.dwe.jelasin.feature.home

import app.cash.turbine.test
import com.dwe.jelasin.core.testing.MainDispatcherExtension
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldNotBeEmpty
import io.kotest.matchers.shouldBe

class HomeViewModelTest : FunSpec({

    extension(MainDispatcherExtension())

    test("initial state exposes topics") {
        HomeViewModel().state.test {
            awaitItem().topics.shouldNotBeEmpty()
        }
    }

    test("StartPracticeClicked navigates to session") {
        val viewModel = HomeViewModel()

        viewModel.effects.test {
            viewModel.onIntent(HomeIntent.StartPracticeClicked)

            awaitItem() shouldBe HomeEffect.NavigateToSession
        }
    }

    test("AddCardClicked navigates to add card") {
        val viewModel = HomeViewModel()

        viewModel.effects.test {
            viewModel.onIntent(HomeIntent.AddCardClicked)

            awaitItem() shouldBe HomeEffect.NavigateToAddCard
        }
    }

    test("effect sent before anyone collects is kept") {
        val viewModel = HomeViewModel()
        viewModel.onIntent(HomeIntent.AddCardClicked)

        viewModel.effects.test {
            awaitItem() shouldBe HomeEffect.NavigateToAddCard
        }
    }
})
