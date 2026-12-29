package com.flagtutor.app.ui.feature.home

import com.flagtutor.app.ui.theme.AppComponentColors
import com.lukeneedham.common.uitag.testTag
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.flagtutor.app.ui.theme.AppTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.flagtutor.app.ui.component.AppLogo

@Composable
internal fun HomePageContent(
    title: String,
    subtitle: String,
    onGuessCountryClick: () -> Unit,
    onCreditsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onDebugClick: (() -> Unit)? = null,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AppTheme.current.colors.background,
        contentColor = AppTheme.current.colors.text.primary,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                AppLogo(size = 112.dp)
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = title,
                    style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 36.sp, lineHeight = 44.sp, fontWeight = FontWeight.Bold),
                    color = AppTheme.current.colors.text.primary,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = subtitle,
                    style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp),
                    color = AppTheme.current.colors.text.secondary,
                    textAlign = TextAlign.Center,
                )
            }

            Button(
                onClick = onGuessCountryClick,
                modifier = Modifier.fillMaxWidth().height(56.dp).testTag(HomePageTags.guessCountryButton),
                shape = RoundedCornerShape(24.dp),
                colors = AppComponentColors.button(container = AppTheme.current.colors.action, content = AppTheme.current.colors.background),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            ) {
                Icon(imageVector = Icons.Filled.Public, contentDescription = null, tint = AppTheme.current.colors.background)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Guess Country", style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.15.sp), color = AppTheme.current.colors.background)
            }
            Spacer(modifier = Modifier.height(12.dp))
            TextButton(
                onClick = onSettingsClick,
                modifier = Modifier
                    .testTag(HomePageTags.settingsButton)
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = AppComponentColors.textButton(AppTheme.current.colors.action),
            ) {
                Icon(imageVector = Icons.Filled.Settings, contentDescription = null, tint = AppTheme.current.colors.action)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Settings", style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.15.sp), color = AppTheme.current.colors.action)
            }
            Spacer(modifier = Modifier.height(12.dp))
            TextButton(
                onClick = onCreditsClick,
                modifier = Modifier
                    .testTag(HomePageTags.creditsButton)
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = AppComponentColors.textButton(AppTheme.current.colors.action),
            ) {
                Icon(imageVector = Icons.Filled.Info, contentDescription = null, tint = AppTheme.current.colors.action)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Credits", style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.15.sp), color = AppTheme.current.colors.action)
            }
            if (onDebugClick != null) {
                Spacer(modifier = Modifier.height(12.dp))
                TextButton(
                    onClick = onDebugClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = AppComponentColors.textButton(AppTheme.current.colors.action),
                ) {
                    Icon(imageVector = Icons.Filled.Build, contentDescription = null, tint = AppTheme.current.colors.action)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Debug", style = TextStyle(fontFamily = AppTheme.current.typefaces.body, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.15.sp), color = AppTheme.current.colors.action)
                }
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        HomePageContent(
            title = "FlagTutor",
            subtitle = "Learn the flags of the world",
            onGuessCountryClick = {},
            onCreditsClick = {},
            onSettingsClick = {},
        )
    }
}
