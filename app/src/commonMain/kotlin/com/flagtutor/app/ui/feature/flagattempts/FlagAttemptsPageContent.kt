package com.flagtutor.app.ui.feature.flagattempts

import androidx.compose.ui.graphics.Color
import com.flagtutor.app.ui.theme.AppComponentColors
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.flagtutor.app.ui.theme.AppTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.flagtutor.app.domain.model.FlagAttempt
import com.flagtutor.app.ui.util.formatTimestamp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun FlagAttemptsPageContent(
    attempts: List<FlagAttempt>,
    isLoading: Boolean,
    onBackClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Flag Attempts (${attempts.size})", color = AppTheme.current.colors.text.primary) },
                navigationIcon = {
                    IconButton(onClick = onBackClick, colors = AppComponentColors.iconButton(AppTheme.current.colors.text.primary)) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = AppTheme.current.colors.text.primary,
                        )
                    }
                },
                colors = AppComponentColors.topAppBar(),
            )
        },
        containerColor = AppTheme.current.colors.background,
        contentColor = AppTheme.current.colors.text.primary,
    ) { innerPadding ->
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(color = AppTheme.current.colors.accent.background, trackColor = Color.Transparent)
                }
            }

            attempts.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(innerPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "No flag attempts recorded",
                        style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp),
                        color = AppTheme.current.colors.text.secondary,
                    )
                }
            }

            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                    item { FlagAttemptHeaderRow() }
                    item { HorizontalDivider(color = AppTheme.current.colors.divider) }
                    items(attempts) { attempt ->
                        FlagAttemptRow(attempt)
                        HorizontalDivider(color = AppTheme.current.colors.divider)
                    }
                }
            }
        }
    }
}

@Composable
private fun FlagAttemptHeaderRow() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Country",
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.5.sp),
            color = AppTheme.current.colors.text.secondary,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = "Guesses",
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.5.sp),
            color = AppTheme.current.colors.text.secondary,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = "Timestamp",
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.5.sp),
            color = AppTheme.current.colors.text.secondary,
            modifier = Modifier.weight(2f),
        )
    }
}

@Composable
private fun FlagAttemptRow(attempt: FlagAttempt) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = attempt.alpha2Code.uppercase(),
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
            color = AppTheme.current.colors.text.primary,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = attempt.guessCount.toString(),
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
            color = AppTheme.current.colors.text.primary,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = formatTimestamp(attempt.timestamp),
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
            color = AppTheme.current.colors.text.secondary,
            modifier = Modifier.weight(2f),
        )
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        FlagAttemptsPageContent(attempts = emptyList(), isLoading = false, onBackClick = {})
    }
}
