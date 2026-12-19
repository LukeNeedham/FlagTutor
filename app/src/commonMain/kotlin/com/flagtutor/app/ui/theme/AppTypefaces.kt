package com.flagtutor.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.font.FontFamily

/**
 * Every typeface the app uses, read as `AppTheme.current.typefaces`. A typeface is named for what it is used for, without `font` or `family`
 * in the name; one typeface is one field, `body`.
 */
@Immutable
data class AppTypefaces(
    /** All text. */
    val body: FontFamily,
)

internal val DefaultAppTypefaces = AppTypefaces(body = FontFamily.Default)
