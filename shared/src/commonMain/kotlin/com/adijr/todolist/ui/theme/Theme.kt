package com.adijr.todolist.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf

private val LocalTidyColors = staticCompositionLocalOf { LightTidyColors }
private val LocalTidyTypography = staticCompositionLocalOf { TidyTypography() }

/**
 * Single entry point for design tokens. Use `TidyTheme.colors.ink`, `TidyTheme.typography.taskTitle`
 * from any composable instead of hard-coding values.
 */
object TidyTheme {

    val colors: TidyColors
        @Composable
        @ReadOnlyComposable
        get() = LocalTidyColors.current

    val typography: TidyTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalTidyTypography.current
}

@Composable
fun TidyTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (isDarkTheme) DarkTidyColors else LightTidyColors
    val materialColorScheme = if (isDarkTheme) {
        darkColorScheme(
            primary = colors.accent,
            onPrimary = colors.onAccent,
            background = colors.background,
            onBackground = colors.ink,
            surface = colors.surface,
            onSurface = colors.ink,
        )
    } else {
        lightColorScheme(
            primary = colors.accent,
            onPrimary = colors.onAccent,
            background = colors.background,
            onBackground = colors.ink,
            surface = colors.surface,
            onSurface = colors.ink,
        )
    }

    val displayFontFamily = rememberDisplayFontFamily()
    val bodyFontFamily = rememberBodyFontFamily()
    val typography = remember(
        displayFontFamily,
        bodyFontFamily,
    ) {
        TidyTypography(
            displayFontFamily,
            bodyFontFamily,
        )
    }

    CompositionLocalProvider(
        LocalTidyColors provides colors,
        LocalTidyTypography provides typography,
    ) {
        MaterialTheme(
            colorScheme = materialColorScheme,
            typography = remember(
                displayFontFamily,
                bodyFontFamily,
            ) {
                tidyMaterialTypography(
                    displayFontFamily,
                    bodyFontFamily,
                )
            },
            content = content,
        )
    }
}
