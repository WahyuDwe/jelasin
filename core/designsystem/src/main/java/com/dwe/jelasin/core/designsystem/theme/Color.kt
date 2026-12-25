package com.dwe.jelasin.core.designsystem.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

private val Background = Color(0xFFF5F6F1)
private val Surface = Color(0xFFFFFFFF)
private val Text = Color(0xFF17211C)
private val TextMuted = Color(0xFF56635C)
private val Outline = Color(0xFFDDE2DA)
private val OutlineInput = Color(0xFF7C877F)
private val Primary = Color(0xFF1F6F54)
private val PrimaryDark = Color(0xFF17553F)
private val OnPrimary = Color(0xFFFFFFFF)

private val Wrong = Color(0xFF9B2C1F)
private val WrongContainer = Color(0xFFFBE9E6)
private val Unsure = Color(0xFF7A5300)
private val UnsureContainer = Color(0xFFFBF0D5)
private val Correct = Color(0xFF17553F)
private val CorrectContainer = Color(0xFFE3F2EA)

internal val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = CorrectContainer,
    onPrimaryContainer = PrimaryDark,
    secondary = Primary,
    onSecondary = OnPrimary,
    secondaryContainer = CorrectContainer,
    onSecondaryContainer = PrimaryDark,
    background = Background,
    onBackground = Text,
    surface = Surface,
    onSurface = Text,
    surfaceVariant = Background,
    onSurfaceVariant = TextMuted,
    // Material's `outline` marks interactive boundaries and needs 3:1 contrast, so it takes
    // OutlineInput. The lighter Outline is decorative only.
    outline = OutlineInput,
    outlineVariant = Outline,
    error = Wrong,
    onError = OnPrimary,
    errorContainer = WrongContainer,
    onErrorContainer = Wrong,
)

internal val LightStatusColors = StatusColors(
    wrong = ToneColors(content = Wrong, container = WrongContainer),
    unsure = ToneColors(content = Unsure, container = UnsureContainer),
    correct = ToneColors(content = Correct, container = CorrectContainer),
)
