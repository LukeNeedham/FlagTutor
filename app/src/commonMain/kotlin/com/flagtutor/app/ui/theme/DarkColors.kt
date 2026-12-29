package com.flagtutor.app.ui.theme

import androidx.compose.ui.graphics.Color

internal val DarkColors = AppThemeValues.Colors(
    background = DarkBackground,
    action = DarkAction,
    text = AppThemeValues.Colors.Text(
        primary = DarkText,
        secondary = DarkTextSecondary,
    ),
    accent = AppThemeValues.Colors.Accent(
        background = DarkAccent,
        text = DarkOnAccent,
    ),
    option = AppThemeValues.Colors.Option(
        background = DarkOption,
        text = DarkOnOption,
    ),
    correct = AppThemeValues.Colors.Correct(
        background = DarkCorrect,
        text = DarkOnCorrect,
    ),
    failed = DarkFailed,
    card = DarkCard,
    divider = DarkDivider,
    controlBorder = DarkControlBorder,
    logoBackground = DarkLogoBackground,
)
