package com.flagtutor.app.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flagtutor.app.ui.theme.AppTheme

/**
 * A single-line text field for filtering a list. On the web this is backed by a real HTML input, because the
 * canvas based text input of Compose can't bring up the soft keyboard on mobile browsers.
 */
@Composable
expect fun SearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
)

/** The [SearchField] built from regular Compose text input, for platforms where that works. */
@Composable
fun ComposeSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(placeholder) },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = {
            if (value.isNotEmpty()) {
                IconButton(onClick = { onValueChange("") }) {
                    Icon(Icons.Filled.Close, contentDescription = "Clear search")
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(24.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = AppTheme.current.colors.text.primary,
            unfocusedTextColor = AppTheme.current.colors.text.primary,
            focusedBorderColor = AppTheme.current.colors.accent.background,
            unfocusedBorderColor = AppTheme.current.colors.divider,
            focusedLeadingIconColor = AppTheme.current.colors.text.secondary,
            unfocusedLeadingIconColor = AppTheme.current.colors.text.secondary,
            focusedTrailingIconColor = AppTheme.current.colors.text.secondary,
            unfocusedTrailingIconColor = AppTheme.current.colors.text.secondary,
            focusedPlaceholderColor = AppTheme.current.colors.text.secondary,
            unfocusedPlaceholderColor = AppTheme.current.colors.text.secondary,
            cursorColor = AppTheme.current.colors.accent.background,
        ),
    )
}
