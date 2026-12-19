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
    ProvideDebugSettings(
        theme = DebugTheme(
            background = theme.background,
            onBackground = theme.text,
            surface = theme.card,
            onSurface = theme.textSecondary,
            primary = theme.accent,
            onPrimary = theme.onAccent,
            outline = theme.divider,
            error = theme.failed,
            warning = theme.correct,
            fontFamily = theme.fontFamily,
        ),
        content = content,
    )
}
