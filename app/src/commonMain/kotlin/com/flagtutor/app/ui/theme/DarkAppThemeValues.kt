package com.flagtutor.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

internal val DarkAppThemeValues = AppThemeValues(
    colors = AppThemeValues.Colors(
        background = DarkBackground,
        action = DarkAction,
        text = DarkText,
        textSecondary = DarkTextSecondary,
        accent = DarkAccent,
        onAccent = DarkOnAccent,
        option = DarkOption,
        onOption = DarkOnOption,
        correct = DarkCorrect,
        onCorrect = DarkOnCorrect,
        failed = DarkFailed,
        card = DarkCard,
        divider = DarkDivider,
        logoBackground = DarkLogoBackground,
    ),
    typefaces = AppThemeValues.Typefaces(body = FontFamily.Default),
)
