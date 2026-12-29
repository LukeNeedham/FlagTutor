package com.flagtutor.app.ui.theme

import androidx.compose.ui.graphics.Color

internal val LightColors = AppThemeValues.Colors(
    background = LightBackground,
    action = LightAction,
    text = AppThemeValues.Colors.Text(
        primary = LightText,
        secondary = LightTextSecondary,
    ),
    accent = AppThemeValues.Colors.Accent(
        background = LightAccent,
        text = LightOnAccent,
    ),
    option = AppThemeValues.Colors.Option(
        background = LightOption,
        text = LightOnOption,
    ),
    correct = AppThemeValues.Colors.Correct(
        background = LightCorrect,
        text = LightOnCorrect,
    ),
    failed = LightFailed,
    card = LightCard,
    divider = LightDivider,
    controlBorder = LightControlBorder,
    logoBackground = LightLogoBackground,
)
