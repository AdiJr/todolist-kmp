package com.adijr.todolist.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import todolistkmp.shared.generated.resources.Res
import todolistkmp.shared.generated.resources.bricolage_grotesque
import todolistkmp.shared.generated.resources.dm_sans

private val DisplayVariationWeights = listOf(FontWeight.Bold)
private val BodyVariationWeights = listOf(FontWeight.Normal, FontWeight.Medium, FontWeight.SemiBold)

/**
 * Bricolage Grotesque, used for display text.
 * One variable font file, one entry per weight we need.
 */
@OptIn(ExperimentalTextApi::class)
@Composable
internal fun rememberDisplayFontFamily(): FontFamily = FontFamily(
    DisplayVariationWeights.map { weight ->
        Font(
            resource = Res.font.bricolage_grotesque,
            weight = weight,
            variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
        )
    },
)

/**
 * DM Sans, used for everything else.
 */
@OptIn(ExperimentalTextApi::class)
@Composable
internal fun rememberBodyFontFamily(): FontFamily = FontFamily(
    BodyVariationWeights.map { weight ->
        Font(
            resource = Res.font.dm_sans,
            weight = weight,
            variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
        )
    },
)

/**
 * Text styles taken from the Tidy design.
 * Access via `TidyTheme.typography`.
 */
@Immutable
class TidyTypography(
    displayFontFamily: FontFamily = FontFamily.Default,
    bodyFontFamily: FontFamily = FontFamily.Default,
    /**
     * Screen title, e.g. "Today" (46px / 700, display font).
     */
    val screenTitle: TextStyle = TextStyle(
        fontFamily = displayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 46.sp,
        lineHeight = 48.sp,
        letterSpacing = (-0.92).sp,
    ),
    /**
     * Bottom sheet title (26px / 700, display font).
     */
    val sheetTitle: TextStyle = TextStyle(
        fontFamily = displayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        letterSpacing = (-0.26).sp,
    ),
    /**
     * Section header, e.g. a day in Upcoming (19px / 700, display font).
     */
    val sectionTitle: TextStyle = TextStyle(
        fontFamily = displayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp,
        letterSpacing = (-0.19).sp,
    ),
    /**
     * Progress ring figure (19px / 700, display font).
     */
    val ringLabel: TextStyle = TextStyle(
        fontFamily = displayFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp,
    ),
    /**
     * Task title (16.5px / 500).
     */
    val taskTitle: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.5.sp,
        lineHeight = 21.5.sp,
    ),
    /**
     * Text field and primary button text (17px).
     */
    val input: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
    ),
    val button: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
    ),
    /**
     * Subtitle under a screen title (15.5px / 400).
     */
    val subtitle: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.5.sp,
    ),
    /**
     * Chips, segmented control, toasts (14.5px / 600).
     */
    val label: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.5.sp,
    ),
    /**
     * Eyebrow above a title and small field labels (14px / 500).
     */
    val eyebrow: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        letterSpacing = 0.28.sp,
    ),
    /**
     * Task meta line: day pill, tags (12.5px / 500).
     */
    val meta: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.5.sp,
        lineHeight = 16.sp,
    ),
    /**
     * Bottom navigation labels (11.5px / 600).
     */
    val tabLabel: TextStyle = TextStyle(
        fontFamily = bodyFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.5.sp,
    ),
)

/**
 * Maps the design's body font onto Material's styles so un-styled `Text` matches the design.
 */
internal fun tidyMaterialTypography(
    displayFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
): Typography {
    val baseTypography = Typography()
    return baseTypography.copy(
        displayLarge = baseTypography.displayLarge.copy(fontFamily = displayFontFamily),
        displayMedium = baseTypography.displayMedium.copy(fontFamily = displayFontFamily),
        displaySmall = baseTypography.displaySmall.copy(fontFamily = displayFontFamily),
        headlineLarge = baseTypography.headlineLarge.copy(fontFamily = displayFontFamily),
        headlineMedium = baseTypography.headlineMedium.copy(fontFamily = displayFontFamily),
        headlineSmall = baseTypography.headlineSmall.copy(fontFamily = displayFontFamily),
        titleLarge = baseTypography.titleLarge.copy(fontFamily = displayFontFamily),
        titleMedium = baseTypography.titleMedium.copy(fontFamily = bodyFontFamily),
        titleSmall = baseTypography.titleSmall.copy(fontFamily = bodyFontFamily),
        bodyLarge = baseTypography.bodyLarge.copy(fontFamily = bodyFontFamily),
        bodyMedium = baseTypography.bodyMedium.copy(fontFamily = bodyFontFamily),
        bodySmall = baseTypography.bodySmall.copy(fontFamily = bodyFontFamily),
        labelLarge = baseTypography.labelLarge.copy(fontFamily = bodyFontFamily),
        labelMedium = baseTypography.labelMedium.copy(fontFamily = bodyFontFamily),
        labelSmall = baseTypography.labelSmall.copy(fontFamily = bodyFontFamily),
    )
}
