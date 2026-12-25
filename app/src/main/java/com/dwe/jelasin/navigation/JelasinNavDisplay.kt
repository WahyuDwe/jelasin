package com.dwe.jelasin.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.dwe.jelasin.R
import com.dwe.jelasin.feature.home.HomeRoute

@Composable
fun JelasinNavDisplay() {
    val backStack = rememberNavBackStack(HomeKey)

    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<HomeKey> {
                HomeRoute(
                    onStartPractice = { backStack.navigateTo(SessionKey) },
                    onAddCard = { backStack.navigateTo(AddCardKey) },
                )
            }
            entry<SessionKey> { NotBuiltScreen() }
            entry<AddCardKey> { NotBuiltScreen() }
        },
    )
}

// A double tap sends two effects before the first screen is gone; the second one is ignored here.
internal fun MutableList<NavKey>.navigateTo(key: NavKey) {
    if (lastOrNull() != key) add(key)
}

@Composable
private fun NotBuiltScreen() {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(contentAlignment = Alignment.Center) {
            Text(stringResource(R.string.navigation_not_built))
        }
    }
}
