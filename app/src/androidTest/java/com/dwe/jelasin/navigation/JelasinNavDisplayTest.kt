package com.dwe.jelasin.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.dwe.jelasin.MainActivity
import org.junit.Rule
import org.junit.Test

class JelasinNavDisplayTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun startPractice_opensSession_andBackReturnsHome() {
        composeRule.onNodeWithText("Mulai latihan").performClick()
        composeRule.onNodeWithText("Belum dibuat").assertIsDisplayed()

        composeRule.runOnUiThread {
            composeRule.activity.onBackPressedDispatcher.onBackPressed()
        }

        composeRule.onNodeWithText("Mulai latihan").assertIsDisplayed()
    }
}
