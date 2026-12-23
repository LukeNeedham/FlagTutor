package com.flagtutor.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.flagtutor.app.domain.model.ThemeMode

internal val LocalAppTheme = staticCompositionLocalOf<AppThemeValues> { error("No AppTheme provided") }

/** Entry point for reading the app's theme: `AppTheme.current`. */
object AppTheme {
    val current: AppThemeValues
        @Composable @ReadOnlyComposable get() = LocalAppTheme.current
}

@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.System,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
    }
    // Only the colours differ between light and dark: the typefaces are built once, here
    val values = AppThemeValues(
        colors = if (darkTheme) DarkColors else LightColors,
        typefaces = AppThemeValues.Typefaces(body = FontFamily.Default),
    )
    CompositionLocalProvider(LocalAppTheme provides values) {
        // Material components read MaterialTheme internally for their defaults (ripple, text selection,
        // etc.). Feed it from AppTheme so they stay consistent; app code must not read it directly.
        // lint:ignore no-material-theme: the one place Material is set up from AppTheme
        androidx.compose.material3.MaterialTheme(
            colorScheme = values.colors.toMaterialColorScheme(darkTheme),
            shapes = MaterialShapes,
            content = content,
        )
    }
}

private fun AppThemeValues.Colors.toMaterialColorScheme(dark: Boolean): ColorScheme {
    val base = if (dark) darkColorScheme() else lightColorScheme()
    return base.copy(
        primary = accent.background,
        onPrimary = accent.text,
        secondaryContainer = option.background,
        onSecondaryContainer = option.text,
        tertiary = correct.background,
        onTertiary = correct.text,
        error = failed,
        background = background,
        onBackground = text.primary,
        surface = background,
        onSurface = text.primary,
        surfaceVariant = card,
        onSurfaceVariant = text.secondary,
        outlineVariant = divider,
    )
}

/** The corner shapes Material components fall back to. The app's own code sets its shapes where it uses them. */
private val MaterialShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)
