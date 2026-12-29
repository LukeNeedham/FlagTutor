package com.flagtutor.app.ui.theme

import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButtonColors
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private const val DisabledContainerAlpha = 0.12f
private const val DisabledContentAlpha = 0.38f

/** The colours of the Material components the app uses, all taken from [AppTheme], so none falls back to a Material default. */
object AppComponentColors {
    /** A filled button. */
    @Composable
    fun button(
        container: Color = AppTheme.current.colors.accent.background,
        content: Color = AppTheme.current.colors.accent.text,
    ): ButtonColors = ButtonDefaults.buttonColors(
        containerColor = container,
        contentColor = content,
        disabledContainerColor = AppTheme.current.colors.text.primary.copy(alpha = DisabledContainerAlpha),
        disabledContentColor = AppTheme.current.colors.text.primary.copy(alpha = DisabledContentAlpha),
    )

    @Composable
    fun textButton(content: Color): ButtonColors = ButtonDefaults.textButtonColors(
        containerColor = Color.Transparent,
        contentColor = content,
        disabledContainerColor = Color.Transparent,
        disabledContentColor = AppTheme.current.colors.text.primary.copy(alpha = DisabledContentAlpha),
    )

    @Composable
    fun outlinedButton(content: Color): ButtonColors = ButtonDefaults.outlinedButtonColors(
        containerColor = Color.Transparent,
        contentColor = content,
        disabledContainerColor = Color.Transparent,
        disabledContentColor = AppTheme.current.colors.text.primary.copy(alpha = DisabledContentAlpha),
    )

    @Composable
    fun iconButton(content: Color): IconButtonColors = IconButtonDefaults.iconButtonColors(
        containerColor = Color.Transparent,
        contentColor = content,
        disabledContainerColor = Color.Transparent,
        disabledContentColor = content.copy(alpha = DisabledContentAlpha),
    )

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun topAppBar(): TopAppBarColors = TopAppBarDefaults.topAppBarColors(
        containerColor = AppTheme.current.colors.background,
        scrolledContainerColor = AppTheme.current.colors.background,
        navigationIconContentColor = AppTheme.current.colors.text.primary,
        titleContentColor = AppTheme.current.colors.text.primary,
        actionIconContentColor = AppTheme.current.colors.text.secondary,
    )

    @Composable
    fun textField(): TextFieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = AppTheme.current.colors.text.primary,
        unfocusedTextColor = AppTheme.current.colors.text.primary,
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        focusedBorderColor = AppTheme.current.colors.accent.background,
        unfocusedBorderColor = AppTheme.current.colors.divider,
        focusedLeadingIconColor = AppTheme.current.colors.text.secondary,
        unfocusedLeadingIconColor = AppTheme.current.colors.text.secondary,
        focusedTrailingIconColor = AppTheme.current.colors.text.secondary,
        unfocusedTrailingIconColor = AppTheme.current.colors.text.secondary,
        focusedPlaceholderColor = AppTheme.current.colors.text.secondary,
        unfocusedPlaceholderColor = AppTheme.current.colors.text.secondary,
        cursorColor = AppTheme.current.colors.accent.background,
    )

    @Composable
    fun segmentedButton(): SegmentedButtonColors {
        val colors = AppTheme.current.colors
        val disabledContent = colors.text.primary.copy(alpha = DisabledContentAlpha)
        val disabledBorder = colors.controlBorder.copy(alpha = DisabledContainerAlpha)
        return SegmentedButtonDefaults.colors(
            activeContainerColor = colors.option.background,
            activeContentColor = colors.option.text,
            activeBorderColor = colors.controlBorder,
            inactiveContainerColor = Color.Transparent,
            inactiveContentColor = colors.text.primary,
            inactiveBorderColor = colors.controlBorder,
            disabledActiveContainerColor = colors.option.background,
            disabledActiveContentColor = disabledContent,
            disabledActiveBorderColor = disabledBorder,
            disabledInactiveContainerColor = Color.Transparent,
            disabledInactiveContentColor = disabledContent,
            disabledInactiveBorderColor = disabledBorder,
        )
    }
}
