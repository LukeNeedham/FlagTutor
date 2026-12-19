package com.flagtutor.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

internal val LightAppThemeValues = AppThemeValues(
    colors = AppThemeValues.Colors(
        background = LightBackground,
        action = LightAction,
        text = LightText,
        textSecondary = LightTextSecondary,
        accent = LightAccent,
        onAccent = LightOnAccent,
        option = LightOption,
        onOption = LightOnOption,
        correct = LightCorrect,
        onCorrect = LightOnCorrect,
        failed = LightFailed,
        card = LightCard,
        divider = LightDivider,
        logoBackground = LightLogoBackground,
    ),
    typefaces = AppThemeValues.Typefaces(body = FontFamily.Default),
)
