package com.dwe.jelasin.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.dwe.jelasin.feature.home.R
import com.dwe.jelasin.core.designsystem.component.ContentCard
import com.dwe.jelasin.core.designsystem.component.PrimaryButton
import com.dwe.jelasin.core.designsystem.component.SecondaryButton
import com.dwe.jelasin.core.designsystem.component.StatusChip
import com.dwe.jelasin.core.designsystem.theme.JelasinTheme
import com.dwe.jelasin.core.designsystem.theme.StatusTone

@Composable
fun HomeRoute(
    onStartPractice: () -> Unit,
    onAddCard: () -> Unit,
) {
    val viewModel: HomeViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentOnStartPractice by rememberUpdatedState(onStartPractice)
    val currentOnAddCard by rememberUpdatedState(onAddCard)
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    LaunchedEffect(viewModel, lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.effects.collect { effect ->
                when (effect) {
                    HomeEffect.NavigateToSession -> currentOnStartPractice()
                    HomeEffect.NavigateToAddCard -> currentOnAddCard()
                }
            }
        }
    }

    HomeScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
internal fun HomeScreen(
    state: HomeState,
    onIntent: (HomeIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                PracticeCard(
                    state = state,
                    onStartPractice = { onIntent(HomeIntent.StartPracticeClicked) },
                )
            }
            item {
                Text(
                    text = stringResource(R.string.home_topics),
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .semantics { heading() },
                    style = MaterialTheme.typography.titleLarge,
                )
            }
            if (state.topics.isEmpty()) {
                item {
                    Text(
                        text = stringResource(R.string.home_no_topics),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            items(state.topics, key = { it.name }) { topic -> TopicCard(topic) }
            item {
                SecondaryButton(
                    text = stringResource(R.string.home_add_card),
                    onClick = { onIntent(HomeIntent.AddCardClicked) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun PracticeCard(state: HomeState, onStartPractice: () -> Unit) {
    ContentCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = if (state.canStartPractice) {
                stringResource(R.string.home_due_count, state.dueCount)
            } else {
                stringResource(R.string.home_nothing_due)
            },
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineSmall,
        )
        PrimaryButton(
            text = stringResource(R.string.home_start_practice),
            onClick = onStartPractice,
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(),
            enabled = state.canStartPractice,
        )
    }
}

@Composable
private fun TopicCard(topic: TopicSummary) {
    // Merged so TalkBack reads the name and its counts as one item.
    ContentCard(
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {},
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = topic.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = stringResource(R.string.home_topic_card_count, topic.cardCount),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            if (topic.dueCount > 0) {
                StatusChip(
                    text = stringResource(R.string.home_topic_due_count, topic.dueCount),
                    tone = StatusTone.Unsure,
                )
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    JelasinTheme {
        HomeScreen(
            state = HomeState(
                topics = listOf(
                    TopicSummary(name = "Kotlin", cardCount = 12, dueCount = 4),
                    TopicSummary(name = "Jetpack Compose", cardCount = 15, dueCount = 0),
                ),
            ),
            onIntent = {},
        )
    }
}

@Preview
@Composable
private fun HomeScreenEmptyPreview() {
    JelasinTheme {
        HomeScreen(state = HomeState(), onIntent = {})
    }
}
