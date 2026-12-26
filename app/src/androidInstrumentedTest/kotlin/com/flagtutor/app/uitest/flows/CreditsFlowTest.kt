package com.flagtutor.app.uitest.flows

import com.flagtutor.app.MainActivity
import com.flagtutor.app.ui.feature.credits.CreditsPageTags
import com.flagtutor.app.ui.feature.home.HomePageTags
import com.lukeneedham.common.uitest.UiTestRule
import org.junit.Rule
import org.junit.Test

class CreditsFlowTest {
    @get:Rule
    val ui = UiTestRule(MainActivity::class)

    @Test
    fun openAndCloseCredits() = ui.scenario {
        demo("Read the credits") {
            tap(HomePageTags.creditsButton)
            see(CreditsPageTags.mapsHeading)
            tap(CreditsPageTags.backButton)
            see(HomePageTags.creditsButton)
        }
    }
}
