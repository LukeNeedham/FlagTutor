package com.flagtutor.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Every colour this app uses, read as `AppTheme.current.colors`. A colour is named for what it is used for, never for a Material slot
 * (`docs/app-conventions.md` in ci-workflows, *Theme*).
 */
@Immutable
data class AppColors(
    /** Page background. */
    val background: Color,
    /** The fill of the main action buttons, the text of the text buttons, and the outline of an answer option. */
    val action: Color,
    /** Default body text. */
    val text: Color,
    /** De-emphasised text and icons. */
    val textSecondary: Color,
    /** Brand accent, e.g. progress indicators and highlighted icons. */
    val accent: Color,
    /** Content on a filled button or option. */
    val onAccent: Color,
    /** Default fill of an answer option, and the content on it. */
    val option: Color,
    val onOption: Color,
    /** Fill of the correct answer, and the content on it. */
    val correct: Color,
    val onCorrect: Color,
    /** A wrong answer, and error icons. */
    val failed: Color,
    /** Fill of raised cards. */
    val card: Color,
    val divider: Color,
    val logoBackground: Color,
)

internal val LightAppColors = AppColors(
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
)

internal val DarkAppColors = AppColors(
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
)
