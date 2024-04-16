package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import kr.easw.estrader.activity.EstraderScreen

@Composable
fun RealtorMainPanelScreen(navigator: (String) -> Unit = {}) {
    val host = rememberNavController()
    Box {
        Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = host,
                startDestination = "realtorAwait",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                composable("realtorAwait", deepLinks = listOf(
                    navDeepLink {
                        uriPattern = "estrader://realtorAwait"
                    }
                )) {
                    EstraderScreen.RealtorAwaitScreen {
                        host.navigate(it)
                    }
                }
                composable("realtorPdf") {
                    EstraderScreen.RealtorPdfScreen {
                        host.navigate(it)
                    }
                }
                composable(
                    "realtorItemDetail/{itemId}/{recruitmentId}",
                    arguments = listOf(
                        navArgument("itemId") { type = NavType.LongType },
                        navArgument("recruitmentId") { type = NavType.LongType })
                ) {
                    EstraderScreen.RealtorItemDetailScreen(
                        itemId = it.arguments!!.getLong("itemId"),
                        recruitmentId = it.arguments!!.getLong("recruitmentId")
                    ) {
                        host.navigate(it)
                    }
                }
                composable(
                    "realtorSuggestPrice/{recruitmentId}",
                    arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
                ) {
                    EstraderScreen.RealtorPriceInputScreen(it.arguments!!.getLong("recruitmentId")) {
                        host.navigate(it)
                    }
                }
            }
        }


    }
}

@Composable
fun EstraderScreen.Companion.RealtorMainPanel(navigator: (String) -> Unit) {
    RealtorMainPanelScreen(navigator)
}

