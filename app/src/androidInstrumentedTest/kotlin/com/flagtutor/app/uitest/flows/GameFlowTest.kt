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
    fun answerCorrectlyShowsFlagInfo() = ui.scenario {
        demo("Answer a flag correctly") {
            perform(HomeFlowRoutines.openGame)
            tap(PickCountryNameGamePageTags.correctOption)
            see(PickCountryNameGamePageTags.answerName)
            see(PickCountryNameGamePageTags.answerMeaning)
            tap(PickCountryNameGamePageItems.mapPageDot)
            see(PickCountryNameGamePageTags.answerMap)
            tap(PickCountryNameGamePageItems.meaningPageDot)
            see(PickCountryNameGamePageTags.answerMeaning)
        }
    }

    @Test
    fun answerWrongThenRight() = ui.scenario {
        demo("Answer wrong, then right") {
            perform(HomeFlowRoutines.openGame)
            tap(PickCountryNameGamePageItems.firstWrongOption)
            note("A wrong answer fades away")
            tap(PickCountryNameGamePageTags.correctOption)
            see(PickCountryNameGamePageTags.answerName)
            tap(PickCountryNameGamePageTags.nextButton)
            see(PickCountryNameGamePageTags.flag)
        }
    }

    @Test
    fun startAndLeaveGame() = ui.scenario {
        demo("Start a game and leave it") {
            perform(HomeFlowRoutines.openGame)
            tap(PickCountryNameGamePageTags.closeButton)
            see(HomePageTags.guessCountryButton)
        }
    }
}
