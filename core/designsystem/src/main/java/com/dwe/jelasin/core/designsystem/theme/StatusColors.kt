package com.dwe.jelasin.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class StatusTone { Wrong, Unsure, Correct }

@Immutable
data class ToneColors(val content: Color, val container: Color)

@Immutable
data class StatusColors(
    val wrong: ToneColors,
    val unsure: ToneColors,
    val correct: ToneColors,
) {
    operator fun get(tone: StatusTone): ToneColors = when (tone) {
        StatusTone.Wrong -> wrong
        StatusTone.Unsure -> unsure
        StatusTone.Correct -> correct
    }
}

internal val LocalStatusColors = staticCompositionLocalOf<StatusColors> {
    error("No StatusColors provided. Wrap the content in JelasinTheme.")
}
