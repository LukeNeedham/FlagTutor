package com.flagtutor.app.ui.feature.pickcountrynamegame

import com.lukeneedham.common.uitag.TagGroup

object PickCountryNameGamePageTags : TagGroup() {
    val flag by tag("Flag to guess")
    val closeButton by tag("Close button")
    val nextButton by tag("Next button")
    val correctOption by tag("Correct answer option")
    val wrongOption by tag { name -> "$name wrong answer option" }
    val answerName by tag("Country name")
    val answerMeaning by tag("Flag meaning")
    val answerMap by tag("Country map")
    val answerPageDot by tag { name -> "$name page dot" }
}
