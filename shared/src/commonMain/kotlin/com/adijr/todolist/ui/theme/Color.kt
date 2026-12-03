package com.adijr.todolist.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Semantic colour tokens from the Tidy design (CSS custom properties on `.app`).
 */
@Immutable
class TidyColors(
    val background: Color,
    val surface: Color,
    val ink: Color,
    val muted: Color,
    val line: Color,
    val segment: Color,
    val control: Color,
    val accent: Color,
    val onAccent: Color,
    val success: Color,
)

internal val LightTidyColors = TidyColors(
    background = Color(0xFFF5F2EC),
    surface = Color(0xFFFFFFFF),
    ink = Color(0xFF1E1A16),
    muted = Color(0xFF5F584E),
    line = Color(0xFFE6E0D6),
    segment = Color(0xFFEAE5DC),
    control = Color(0xFF857D71),
    accent = Color(0xFF4F46E5),
    onAccent = Color(0xFFFFFFFF),
    success = Color(0xFF12A594),
)

internal val DarkTidyColors = TidyColors(
    background = Color(0xFF15130F),
    surface = Color(0xFF211E19),
    ink = Color(0xFFF4F0E8),
    muted = Color(0xFFA8A094),
    line = Color(0xFF342F28),
    segment = Color(0xFF2B2720),
    control = Color(0xFF7F776B),
    accent = Color(0xFF9590EF), // accent mixed 40% towards white, as in the design's dark mode
    onAccent = Color(0xFF15130F),
    success = Color(0xFF12A594),
)

/**
 * Colours users can pick for a tag.
 * Same in light and dark.
 */
object TagColors {
    val Amber = Color(0xFFE0872F)
    val Blue = Color(0xFF5B7CFA)
    val Teal = Color(0xFF12A594)
    val Pink = Color(0xFFE05A8A)
    val Violet = Color(0xFF8A5CF6)
    val Red = Color(0xFFD9473F)

    val All = listOf(Amber, Blue, Teal, Pink, Violet, Red)
}
