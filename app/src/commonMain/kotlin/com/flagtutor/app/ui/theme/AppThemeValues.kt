package com.flagtutor.app.ui.theme

import androidx.compose.runtime.Immutable

/**
 * What the theme holds, in groups: the [colors] and the [typefaces]. The theme has no text styles or shapes (`docs/app-conventions.md` in
 * ci-workflows, *Theme*). Read with `AppTheme.current`.
 */
@Immutable
data class AppThemeValues(
    val colors: AppColors,
    val typefaces: AppTypefaces,
)

internal val LightAppThemeValues = AppThemeValues(colors = LightAppColors, typefaces = DefaultAppTypefaces)

internal val DarkAppThemeValues = AppThemeValues(colors = DarkAppColors, typefaces = DefaultAppTypefaces)
