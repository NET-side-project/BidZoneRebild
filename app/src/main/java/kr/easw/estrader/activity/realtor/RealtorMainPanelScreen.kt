package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kr.easw.estrader.activity.EstraderScreen

@Composable
fun RealtorMainPanelScreen(navigator: (String) -> Unit = {}) {
    val host = rememberNavController()
    val currentRoute by host.currentBackStackEntryAsState()
    val currentDestination = currentRoute?.destination?.route
    Box {
        Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = host,
                startDestination = "realtorawait",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                composable("realtorawait") {
                    EstraderScreen.RealtorAwaitScreen {
                        host.navigate(it)
                    }
                }
                composable("realtorpdf") {
                    EstraderScreen.RealtorPdfScreen {
                        host.navigate(it)
                    }
                }
                composable(
                    "realtoritemDetail/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.StringType })
                ) {
                    EstraderScreen.RealtorItemDetailScreen(itemId = it.arguments!!.getString("itemId")!!) {
                        host.navigate(it)
                    }
                }
                composable(
                    "realtorsuggestPrice/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.StringType })
                ) {
                    EstraderScreen.RealtorPriceInputScreen {
                        host.navigate(it)
                    }
                }
            }
        }


    }
}

