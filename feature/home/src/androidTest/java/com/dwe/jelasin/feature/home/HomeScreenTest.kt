package com.dwe.jelasin.feature.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.dwe.jelasin.core.designsystem.theme.JelasinTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val intents = mutableListOf<HomeIntent>()

    private fun setScreen(state: HomeState) = composeRule.setContent {
        JelasinTheme { HomeScreen(state = state, onIntent = intents::add) }
    }

    @Test
    fun showsDueCountAndTopics() {
        setScreen(HomeState(listOf(TopicSummary(name = "Kotlin", cardCount = 12, dueCount = 4))))

        composeRule.onNodeWithText("4 kartu perlu diulang").assertIsDisplayed()
        composeRule.onNodeWithText("Kotlin", substring = true).assertIsDisplayed()
    }

    @Test
    fun buttonsSendIntents() {
        setScreen(HomeState(listOf(TopicSummary(name = "Kotlin", cardCount = 12, dueCount = 4))))

        composeRule.onNodeWithText("Mulai latihan").performClick()
        composeRule.onNodeWithText("Tambah kartu").performClick()

        composeRule.runOnIdle {
            assertEquals(
                listOf(HomeIntent.StartPracticeClicked, HomeIntent.AddCardClicked),
                intents,
            )
        }
    }

    @Test
    fun withoutCards_practiceIsDisabled() {
        setScreen(HomeState())

        composeRule.onNodeWithText("Mulai latihan").assertIsNotEnabled()
        composeRule.onNodeWithText("Belum ada kartu. Tambah kartu pertamamu.").assertIsDisplayed()
    }
}
