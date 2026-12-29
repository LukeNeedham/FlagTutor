package com.flagtutor.app.ui.feature.debug

import androidx.compose.ui.graphics.Color
import com.flagtutor.app.ui.theme.AppComponentColors
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.flagtutor.app.ui.theme.AppTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.flagtutor.app.domain.model.Country
import com.flagtutor.app.domain.util.GoogleMapsLinkBuilder
import com.flagtutor.app.ui.component.CountryMapHighlight
import com.flagtutor.app.ui.component.FlagImage
import com.flagtutor.app.ui.component.SearchField
import com.flagtutor.app.ui.util.AnimationDurations
import com.lukeneedham.common.debug.scale
import com.lukeneedham.common.ui.LocalAnimationSpeed
import kotlin.math.round

private enum class DebugImageType { FLAG, MAP }

private data class EnlargedImage(val alpha2Code: String, val type: DebugImageType)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CountriesOverviewPageContent(
    countries: List<Country>,
    attemptStatsByCountry: Map<String, FlagAttemptStats>,
    isLoading: Boolean,
    isError: Boolean,
    onMoreInfo: (String) -> Unit,
    onPlay: (String) -> Unit,
    onRetry: () -> Unit,
    onBackClick: () -> Unit,
) {
    var enlargedImage by remember { mutableStateOf<EnlargedImage?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    val filteredCountries = remember(countries, searchQuery) {
        val query = searchQuery.trim()
        if (query.isEmpty()) countries else countries.filter { it.name.contains(query, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Countries Overview", color = AppTheme.current.colors.text.primary) },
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
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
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
                    Column(modifier = Modifier.fillMaxSize()) {
                        SearchField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = "Search countries",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        )
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            items(filteredCountries, key = { it.alpha2Code }) { country ->
                                CountryOverviewRow(
                                    country = country,
                                    attemptStats = attemptStatsByCountry[country.alpha2Code],
                                    onMoreInfo = onMoreInfo,
                                    onPlay = onPlay,
                                    onFlagClick = {
                                        enlargedImage = EnlargedImage(country.alpha2Code, DebugImageType.FLAG)
                                    },
                                    onMapClick = {
                                        enlargedImage = EnlargedImage(country.alpha2Code, DebugImageType.MAP)
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    enlargedImage?.let { image ->
        Dialog(
            onDismissRequest = { enlargedImage = null },
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(0.95f)
                    .clickable { enlargedImage = null },
                contentAlignment = Alignment.Center,
            ) {
                when (image.type) {
                    DebugImageType.FLAG -> FlagImage(
                        alpha2Code = image.alpha2Code,
                        modifier = Modifier.fillMaxSize(),
                    )

                    DebugImageType.MAP -> CountryMapHighlight(
                        alpha2Code = image.alpha2Code,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }
    }
}

@Composable
private fun CountryOverviewRow(
    country: Country,
    attemptStats: FlagAttemptStats?,
    onMoreInfo: (String) -> Unit,
    onPlay: (String) -> Unit,
    onFlagClick: () -> Unit,
    onMapClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppTheme.current.colors.card, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            FlagImage(
                alpha2Code = country.alpha2Code,
                modifier = Modifier
                    .height(40.dp)
                    .aspectRatio(3f / 2f)
                    .clickable(onClick = onFlagClick),
            )
            Text(
                text = country.name,
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
                color = AppTheme.current.colors.text.primary,
                modifier = Modifier.weight(1f),
            )
            if (country.wikipediaUrl.isNotEmpty()) {
                IconButton(
                    onClick = { onMoreInfo(country.wikipediaUrl) },
                    modifier = Modifier.size(32.dp),
                    colors = AppComponentColors.iconButton(AppTheme.current.colors.accent.background),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "More info",
                        tint = AppTheme.current.colors.accent.background,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            IconButton(
                onClick = { onMoreInfo(GoogleMapsLinkBuilder.searchUrl(country.name)) },
                modifier = Modifier.size(32.dp),
                colors = AppComponentColors.iconButton(AppTheme.current.colors.accent.background),
            ) {
                Icon(
                    imageVector = Icons.Filled.Place,
                    contentDescription = "Open in maps",
                    tint = AppTheme.current.colors.accent.background,
                    modifier = Modifier.size(20.dp),
                )
            }
            IconButton(
                onClick = { onPlay(country.alpha2Code) },
                modifier = Modifier.size(32.dp),
                colors = AppComponentColors.iconButton(AppTheme.current.colors.accent.background),
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Open in game",
                    tint = AppTheme.current.colors.accent.background,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            var isExpanded by remember { mutableStateOf(false) }
            Text(
                text = country.flagSymbolism.orEmpty(),
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.4.sp),
                color = AppTheme.current.colors.text.primary,
                maxLines = if (isExpanded) Int.MAX_VALUE else 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .clickable { isExpanded = !isExpanded }
                    .animateContentSize(tween(LocalAnimationSpeed.current.scale(AnimationDurations.SHORT))),
            )
            CountryMapHighlight(
                alpha2Code = country.alpha2Code,
                modifier = Modifier
                    .height(40.dp)
                    .aspectRatio(16f / 10f)
                    .clipToBounds()
                    .clickable(onClick = onMapClick),
            )
        }
        HorizontalDivider(color = AppTheme.current.colors.divider)
        if (attemptStats == null) {
            Text(
                text = "No attempts yet",
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 11.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.5.sp),
                color = AppTheme.current.colors.text.secondary,
            )
        } else {
            Row(modifier = Modifier.fillMaxWidth()) {
                val totalGuesses = attemptStats.totalAttempts + attemptStats.totalIncorrectAnswers
                val accuracyPercent = round(attemptStats.totalAttempts * 100.0 / totalGuesses).toInt()
                StatItem("Attempts", attemptStats.totalAttempts.toString(), Modifier.weight(1f))
                StatItem("Incorrect", attemptStats.totalIncorrectAnswers.toString(), Modifier.weight(1f))
                StatItem("Accuracy", "$accuracyPercent%", Modifier.weight(1f))
                StatItem("Streak", attemptStats.currentStreak.toString(), Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun StatItem(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
            color = AppTheme.current.colors.text.primary,
        )
        Text(
            text = label,
            style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 11.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.5.sp),
            color = AppTheme.current.colors.text.secondary,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        CountriesOverviewPageContent(
            countries = emptyList(),
            attemptStatsByCountry = emptyMap(),
            isLoading = true,
            isError = false,
            onMoreInfo = {},
            onPlay = {},
            onRetry = {},
            onBackClick = {},
        )
    }
}
