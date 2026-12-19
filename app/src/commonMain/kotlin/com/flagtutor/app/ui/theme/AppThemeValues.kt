package com.flagtutor.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.font.FontFamily

/**
 * What the theme holds, in groups: the [colors] and the typeface. The theme has no text styles or shapes (`docs/app-conventions.md` in
 * ci-workflows, *Theme*). Read with `AppTheme.current`.
 */
@Immutable
data class AppThemeValues(
    val colors: AppColors,
    /** The typeface of every text. */
    val fontFamily: FontFamily,
)

internal val LightAppThemeValues = AppThemeValues(colors = LightAppColors, fontFamily = FontFamily.Default)

internal val DarkAppThemeValues = AppThemeValues(colors = DarkAppColors, fontFamily = FontFamily.Default)
