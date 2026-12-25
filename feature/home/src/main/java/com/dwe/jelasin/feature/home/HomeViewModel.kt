package com.dwe.jelasin.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
internal class HomeViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(HomeState(topics = dummyTopics))
    val state: StateFlow<HomeState> = _state.asStateFlow()

    // Channel, not SharedFlow: an effect sent while nobody collects (rotation) is kept, not dropped.
    private val _effects = Channel<HomeEffect>(Channel.BUFFERED)
    val effects: Flow<HomeEffect> = _effects.receiveAsFlow()

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.StartPracticeClicked -> sendEffect(HomeEffect.NavigateToSession)
            HomeIntent.AddCardClicked -> sendEffect(HomeEffect.NavigateToAddCard)
        }
    }

    private fun sendEffect(effect: HomeEffect) {
        viewModelScope.launch { _effects.send(effect) }
    }
}

private val dummyTopics = listOf(
    TopicSummary(name = "Kotlin", cardCount = 12, dueCount = 4),
    TopicSummary(name = "Coroutines & Flow", cardCount = 9, dueCount = 3),
    TopicSummary(name = "Jetpack Compose", cardCount = 15, dueCount = 0),
)
