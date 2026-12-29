package com.flagtutor.app.ui.theme

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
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
    // What Material components and foundation read from composition locals, all set from the app's values
    CompositionLocalProvider(
        LocalAppTheme provides values,
        LocalContentColor provides values.colors.text.primary,
        LocalTextStyle provides TextStyle(
            fontFamily = values.typefaces.body,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.5.sp,
            lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None),
        ),
        LocalIndication provides ripple(),
        LocalTextSelectionColors provides TextSelectionColors(
            handleColor = values.colors.accent.background,
            backgroundColor = values.colors.accent.background.copy(alpha = 0.4f),
        ),
        content = content,
    )
}
