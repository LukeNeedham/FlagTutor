package com.flagtutor.app.ui.theme

import androidx.compose.runtime.Composable
import com.lukeneedham.common.ui.DebugTheme
import com.lukeneedham.common.ui.ProvideDebugSettings

/**
 * [ProvideDebugSettings] with the shared library's debug pages themed to match the app. Place it inside the app's theme, since it
 * reads the colours and the font from there. The library's `DebugTheme` has Material-style slot names: this is where the app's own are translated.
 */
@Composable
fun ProvideAppDebugSettings(content: @Composable () -> Unit) {
    val theme = AppTheme.current
    val colors = theme.colors
    ProvideDebugSettings(
        theme = DebugTheme(
            background = colors.background,
            onBackground = colors.text.primary,
            surface = colors.card,
            onSurface = colors.text.secondary,
            primary = colors.accent.background,
            onPrimary = colors.accent.text,
            outline = colors.divider,
            error = colors.failed,
            warning = colors.correct.background,
            fontFamily = theme.typefaces.body,
        ),
        content = content,
    )
}
