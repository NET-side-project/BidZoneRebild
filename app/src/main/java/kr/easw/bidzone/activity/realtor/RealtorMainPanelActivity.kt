package kr.easw.bidzone.activity.realtor

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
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
import kr.easw.bidzone.activity.EstraderScreen


class RealtorMainPanelActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RealtorMainPanelScreen()
        }
    }

    @Composable
    fun RealtorMainPanelScreen() {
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
                    composable("realtorAwait") {
                        EstraderScreen.RealtorAwaitScreen {
                            host.navigate(it)
                        }
                    }
                    composable("realtorPdf", deepLinks = listOf(
                        navDeepLink {
                            uriPattern = "estrader://dealer_pdf"
                        }
                    )) {
                        EstraderScreen.RealtorPdfScreen {
                            host.navigate(it)
                        }
                    }
                    composable("realtorWaitAccept") {
                        EstraderScreen.RealtorSelectAwaitScreen {
                            host.navigate(it)
                        }
                    }

                    composable("realtorContractFailed") {
                        EstraderScreen.RealtorFailScreen {
                            host.navigate(it)
                        }
                    }
                    composable("realtorContractComplete") {
                        EstraderScreen.RealtorSuccessScreen {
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

}
