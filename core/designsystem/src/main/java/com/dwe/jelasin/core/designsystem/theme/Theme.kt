package com.dwe.jelasin.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

@Composable
fun JelasinTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalStatusColors provides LightStatusColors) {
        MaterialTheme(
            colorScheme = LightColorScheme,
            shapes = JelasinShapes,
            typography = JelasinTypography,
            content = content,
        )
    }
}

object JelasinTheme {
    val statusColors: StatusColors
        @Composable
        @ReadOnlyComposable
        get() = LocalStatusColors.current
}
