package kr.easw.bidgaza.activity.realtor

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
import kr.easw.bidgaza.activity.EstraderScreen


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
        val redirectorAndPopUp: (String) -> Unit = {
            host.navigate(it) {
                popUpTo(host.graph.id) { inclusive = true }
                launchSingleTop = true
            }
        }
        Box {
            Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxSize()) {
                NavHost(
                    navController = host,
                    startDestination = "realtorAwait",
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    composable(
                        route = "realtorAwait",
                        deepLinks = listOf(
                            navDeepLink {
                                uriPattern = "estrader://realtor_main"
                            }
                        )
                    ) {
                        EstraderScreen.RealtorAwaitScreen(redirectorAndPopUp)
                    }

                    // Recently, the PDF viewing feature has been temporarily removed as it was not implemented.
//                    composable("realtorPdf", deepLinks = listOf(
//                        navDeepLink {
//                            uriPattern = "estrader://dealer_pdf"
//                        }
//                    )) {
//                        EstraderScreen.RealtorPdfScreen {
//                            host.navigate(it)
//                        }
//                    }
                    composable("realtorWaitAccept") {
                        EstraderScreen.RealtorSelectAwaitScreen (redirectorAndPopUp)
                    }

                    composable("realtorContractFailed") {
                        EstraderScreen.RealtorFailScreen (redirectorAndPopUp)
                    }
                    composable("realtorContractComplete") {
                        EstraderScreen.RealtorSuccessScreen (redirectorAndPopUp)
                    }
                    composable(
                        "realtorItemDetail/{itemId}/{recruitmentId}",
                        arguments = listOf(
                            navArgument("itemId") { type = NavType.LongType },
                            navArgument("recruitmentId") { type = NavType.LongType })
                    ) {
                        EstraderScreen.RealtorItemDetailScreen(
                            itemId = it.arguments!!.getLong("itemId"),
                            recruitmentId = it.arguments!!.getLong("recruitmentId"),
                            navigator = redirectorAndPopUp
                        )
                    }
                    composable(
                        "realtorSuggestPrice/{recruitmentId}",
                        arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
                    ) {
                        EstraderScreen.RealtorPriceInputScreen(
                            recruitmentId = it.arguments!!.getLong("recruitmentId"),
                            navigator = redirectorAndPopUp
                        )
                    }
                }
            }
        }
    }

}
