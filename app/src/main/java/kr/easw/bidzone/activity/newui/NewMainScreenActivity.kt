package kr.easw.bidzone.activity.newui

import ItemDetailScreen
import WebViewScreen
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kr.easw.bidzone.activity.ErrorScreen
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.user.UserProfileChangeScreen
import kr.easw.bidzone.activity.user.UserProfileScreen
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.UserScreenNavigator


class NewMainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val model = viewModel<EstraderViewModel>()
            LaunchedEffect(Unit) {
                model.contractDataForContract.eraseLastData(context)
                model.dealerDataForContract.eraseLastData(context)
                model.recruitmentDataForContract.eraseLastData(context)
                model.sessionData.erase(context)
            }
            val controller = rememberNavController()
            val redirector: (String) -> Unit = {
                if (it == "back") {
                    controller.popBackStack()
                } else {
                    controller.navigate(it)
                }
            }
            val router: UserScreenNavigator = { route, header ->
                if (route == "back") {
                    controller.popBackStack()
                } else {
                    controller.navigate(route)
                }
            }
            val redirectorAndPopUp: (String) -> Unit = {
                controller.navigate(it) {
                    popUpTo(controller.graph.startDestinationId) { inclusive = true }
                }
            }
            val routerAndPopUp: UserScreenNavigator = { route, header ->
                controller.navigate(route) {
                    popUpTo(controller.graph.startDestinationId) { inclusive = true }
                }
            }

            NavHost(navController = controller, startDestination = "home") {
                composable("home") {
                    NewMainScreen(redirector)
                }
                composable("trader") {
                    NewTraderMainScreen(redirector)
                }
                composable("map") {
                    NewMapScreen(redirector, -1L)
                }
                composable("map/{id}", arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                    NewMapScreen(redirector, it.arguments?.getLong("id") ?: -1L)
                }
                composable(
                    route = "webview?url={url}",
                    arguments = listOf(navArgument("url") { type = NavType.StringType })
                ) {
                    WebViewScreen(mUrl = it.arguments?.getString("url") ?: "")
                }
                composable("profile") {
                    EstraderScreen.UserProfileScreen(router)
                }
                composable("userinfochange") {
                    EstraderScreen.UserProfileChangeScreen(router)
                }
                composable(
                    "itemDetail/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.LongType })
                ) {
                    EstraderScreen.ItemDetailScreen(
                        itemId = it.arguments!!.getLong("itemId"),
                        router
                    )
                }
                composable("network_error") {
                    ErrorScreen(controller)
                }
                composable("item_confirm") {
                    ItemConfirmScreen(redirector, model)
                }
                composable("ItemSearchScreen") {
                    ItemSearchScreen(redirector, model)
                }
                composable("title") {
                    // TODO
                }
                composable("signin") {
                    NewSignInScreen(navigator = redirector, navigatorAndPopUp = redirectorAndPopUp)
                }
                composable("member_type") {
                    NewMemberTypeScreen(navigator = redirector)
                }
                composable("user_signup") {
                    NewUserSignUpScreen(navigator = redirector, navigatorAndPopUp = redirectorAndPopUp)
                }
                composable("trader_signup") {
                    NewTraderSignUpScreen(navigator = redirector, navigatorAndPopUp = redirectorAndPopUp)
                }
                composable("findid") {
                    NewFindIDScreen(navigator = redirector)
                }
                composable("findpw") {
                    NewFindPWScreen(navigator = redirector)
                }
            }
        }
    }
}