package com.flagtutor.app.ui.feature.debug

import androidx.compose.ui.graphics.Color
import com.flagtutor.app.ui.theme.AppComponentColors
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.flagtutor.app.ui.theme.AppTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Lists the countries that have an ISO 3166-1 code but that the app leaves out: no official flag, or the parent country's flag. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ExcludedCountriesPageContent(
    countries: List<ExcludedCountry>,
    isLoading: Boolean,
    isError: Boolean,
    onMoreInfo: (String) -> Unit,
    onRetry: () -> Unit,
    onBackClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Excluded Countries", color = AppTheme.current.colors.text.primary) },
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
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            when {
                isLoading -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        CircularProgressIndicator(color = AppTheme.current.colors.accent.background, trackColor = Color.Transparent)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Loading countries…",
                            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp),
                            color = AppTheme.current.colors.text.secondary,
                        )
                    }
                }

                isError -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.WifiOff,
                            contentDescription = null,
                            tint = AppTheme.current.colors.failed,
                            modifier = Modifier.height(48.dp),
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Couldn't load countries.",
                            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp),
                            color = AppTheme.current.colors.text.secondary,
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = onRetry,
                            shape = RoundedCornerShape(24.dp),
                            colors = AppComponentColors.button(),
                        ) {
                            Icon(imageVector = Icons.Filled.Refresh, contentDescription = null, tint = AppTheme.current.colors.accent.text)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Retry", color = AppTheme.current.colors.accent.text)
                        }
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(countries, key = { it.country.alpha2Code }) { excluded ->
                            ExcludedCountryRow(excluded = excluded, onMoreInfo = onMoreInfo)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExcludedCountryRow(excluded: ExcludedCountry, onMoreInfo: (String) -> Unit) {
    val country = excluded.country
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppTheme.current.colors.card, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = country.name,
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
                color = AppTheme.current.colors.text.primary,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = country.alpha2Code.uppercase(),
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 11.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.5.sp),
                color = AppTheme.current.colors.text.secondary,
            )
            if (country.flagWikipediaUrl.isNotEmpty()) {
                IconButton(
                    onClick = { onMoreInfo(country.flagWikipediaUrl) },
                    modifier = Modifier.size(32.dp),
                    colors = AppComponentColors.iconButton(AppTheme.current.colors.accent.background),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "Flag article",
                        tint = AppTheme.current.colors.accent.background,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
        Text(
            text = excluded.reason,
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.4.sp),
            color = AppTheme.current.colors.text.primary,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        ExcludedCountriesPageContent(
            countries = emptyList(),
            isLoading = true,
            isError = false,
            onMoreInfo = {},
            onRetry = {},
            onBackClick = {},
        )
    }
}
