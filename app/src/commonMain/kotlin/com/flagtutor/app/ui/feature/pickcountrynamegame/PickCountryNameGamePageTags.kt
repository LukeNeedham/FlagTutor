package com.flagtutor.app.ui.feature.pickcountrynamegame

import com.lukeneedham.common.uitag.TagGroup

object PickCountryNameGamePageTags : TagGroup() {
    val flag by tag("Flag to guess")
    val closeButton by tag("Close button")
    val nextButton by tag("Next button")
    val optionButton by tag { name -> "$name answer option" }
}
