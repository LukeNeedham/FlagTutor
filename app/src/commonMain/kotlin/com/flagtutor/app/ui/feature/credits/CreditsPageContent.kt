package com.flagtutor.app.ui.feature.credits

import com.flagtutor.app.ui.theme.AppComponentColors
import com.lukeneedham.common.uitag.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.flagtutor.app.ui.theme.AppTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private const val COMMONS_LICENSING_URL = "https://commons.wikimedia.org/wiki/Commons:Licensing"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CreditsPageContent(
    onLinkClick: (String) -> Unit,
    onBackClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Credits", color = AppTheme.current.colors.text.primary) },
                navigationIcon = {
                    IconButton(onClick = onBackClick, modifier = Modifier.testTag(CreditsPageTags.backButton), colors = AppComponentColors.iconButton(AppTheme.current.colors.text.primary)) {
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Country maps",
                modifier = Modifier.testTag(CreditsPageTags.mapsHeading),
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.15.sp),
                color = AppTheme.current.colors.text.primary,
            )
            Text(
                text = "Each country's map image is sourced from its Wikipedia article and hosted on " +
                    "Wikimedia Commons. These images are created by Wikipedia contributors and are " +
                    "licensed under Creative Commons Attribution-ShareAlike or the GNU Free " +
                    "Documentation License.",
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
                color = AppTheme.current.colors.text.secondary,
            )
            Text(
                text = "For the author and full license of a specific map, open that country's " +
                    "Wikipedia page (available from its flag screen) and view the image's file " +
                    "description page.",
                style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
                color = AppTheme.current.colors.text.secondary,
            )
            TextButton(
                onClick = { onLinkClick(COMMONS_LICENSING_URL) },
                colors = AppComponentColors.textButton(AppTheme.current.colors.accent.background),
            ) {
                Text(
                    text = "commons.wikimedia.org/wiki/Commons:Licensing",
                    style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.25.sp),
                    color = AppTheme.current.colors.accent.background,
                )
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme { CreditsPageContent(onLinkClick = {}, onBackClick = {}) }
}
