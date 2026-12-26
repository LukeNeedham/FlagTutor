package com.flagtutor.app.uitest.flows

import com.flagtutor.app.MainActivity
import com.flagtutor.app.ui.feature.home.HomePageTags
import com.flagtutor.app.ui.feature.pickcountrynamegame.PickCountryNameGamePageTags
import com.flagtutor.app.uitest.PickCountryNameGamePageItems
import com.flagtutor.app.uitest.routines.HomeFlowRoutines
import com.lukeneedham.common.uitest.UiTestRule
import org.junit.Rule
import org.junit.Test

class GameFlowTest {
    @get:Rule
    val ui = UiTestRule(MainActivity::class)

    @Test
    fun startGameShowsFlagAndOptions() = ui.scenario {
        demo("Start a game") {
            tap(HomePageTags.guessCountryButton)
            see(PickCountryNameGamePageTags.flag)
            see(PickCountryNameGamePageItems.firstOption)
        }
    }

    @Test
    fun closeGameReturnsHome() = ui.scenario {
        perform(HomeFlowRoutines.openGame)
        demo("Leave the game") {
            tap(PickCountryNameGamePageTags.closeButton)
            see(HomePageTags.guessCountryButton)
        }
    }
}
