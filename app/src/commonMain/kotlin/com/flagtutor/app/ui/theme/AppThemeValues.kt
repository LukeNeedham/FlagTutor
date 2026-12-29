package com.flagtutor.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/**
 * What the theme holds, in groups: the [colors] and the [typefaces]. The theme has no text styles or shapes (`docs/app-conventions.md` in
 * ci-workflows, *Theme*). Read with `AppTheme.current`.
 */
@Immutable
data class AppThemeValues(
    val colors: Colors,
    val typefaces: Typefaces,
) {
    /**
     * Every colour this app uses, read as `AppTheme.current.colors`. A colour is named for what it is used for, never for a Material slot
     * (`docs/app-conventions.md` in ci-workflows, *Theme*).
     */
    @Immutable
    data class Colors(
        /** Page background. */
        val background: Color,
        /** The fill of the main action buttons, the text of the text buttons, and the outline of an answer option. */
        val action: Color,
        val text: Text,
        val accent: Accent,
        val option: Option,
        val correct: Correct,
        /** A wrong answer, and error icons. */
        val failed: Color,
        /** Fill of raised cards. */
        val card: Color,
        val divider: Color,
        /** Outline of a form control, e.g. the segmented theme picker. */
        val controlBorder: Color,
        val logoBackground: Color,
    ) {
        @Immutable
        data class Text(
            /** Default body text. */
            val primary: Color,
            /** De-emphasised text and icons. */
            val secondary: Color,
        )

        @Immutable
        data class Accent(
            /** Brand accent, e.g. progress indicators and highlighted icons. */
            val background: Color,
            /** Content on a filled button or option. */
            val text: Color,
        )

        @Immutable
        data class Option(
            /** Default fill of an answer option, and the content on it. */
            val background: Color,
            val text: Color,
        )

        @Immutable
        data class Correct(
            /** Fill of the correct answer, and the content on it. */
            val background: Color,
            val text: Color,
        )
    }

    /**
     * Every typeface the app uses, read as `AppTheme.current.typefaces`. A typeface is named for what it is used for, without `font` or `family`
     * in the name; one typeface is one field, `body`.
     */
    @Immutable
    data class Typefaces(
        /** All text. */
        val body: FontFamily,
    )
}
