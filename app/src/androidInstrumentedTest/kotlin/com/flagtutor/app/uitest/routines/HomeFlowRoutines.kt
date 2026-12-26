package com.flagtutor.app.uitest.routines

import com.flagtutor.app.ui.feature.home.HomePageTags
import com.flagtutor.app.ui.feature.pickcountrynamegame.PickCountryNameGamePageTags
import com.lukeneedham.common.uitest.Routine

object HomeFlowRoutines {
    val openGame = Routine {
        tap(HomePageTags.guessCountryButton)
        see(PickCountryNameGamePageTags.flag)
    }
}
