package com.flagtutor.app.uitest

import com.flagtutor.app.ui.feature.pickcountrynamegame.PickCountryNameGamePageTags

object PickCountryNameGamePageItems {
    val firstWrongOption = PickCountryNameGamePageTags.wrongOption("1", label = "First")
    val meaningPageDot = PickCountryNameGamePageTags.answerPageDot("1", label = "Meaning")
    val mapPageDot = PickCountryNameGamePageTags.answerPageDot("2", label = "Map")
}
