package com.dwe.jelasin.navigation

import androidx.navigation3.runtime.NavKey
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContainExactly

class NavigateToTest : FunSpec({

    test("adds the key on top of the back stack") {
        val backStack = mutableListOf<NavKey>(HomeKey)

        backStack.navigateTo(SessionKey)

        backStack.shouldContainExactly(HomeKey, SessionKey)
    }

    test("ignores a repeated key from a double tap") {
        val backStack = mutableListOf<NavKey>(HomeKey)

        backStack.navigateTo(SessionKey)
        backStack.navigateTo(SessionKey)

        backStack.shouldContainExactly(HomeKey, SessionKey)
    }
})
