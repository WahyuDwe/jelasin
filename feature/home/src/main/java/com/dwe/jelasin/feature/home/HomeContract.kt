package com.dwe.jelasin.feature.home

internal data class HomeState(val topics: List<TopicSummary> = emptyList()) {
    val dueCount: Int get() = topics.sumOf { it.dueCount }
    val canStartPractice: Boolean get() = dueCount > 0
}

internal data class TopicSummary(
    val name: String,
    val cardCount: Int,
    val dueCount: Int,
)

internal sealed interface HomeIntent {
    data object StartPracticeClicked : HomeIntent
    data object AddCardClicked : HomeIntent
}

internal sealed interface HomeEffect {
    data object NavigateToSession : HomeEffect
    data object NavigateToAddCard : HomeEffect
}
