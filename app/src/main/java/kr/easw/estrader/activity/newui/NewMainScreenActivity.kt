package kr.easw.estrader.activity.newui

import ItemDetailScreen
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
import androidx.navigation.navDeepLink
import kr.easw.estrader.activity.ErrorScreen
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.user.UserAwaitScreen
import kr.easw.estrader.activity.user.UserConfirmScreen
import kr.easw.estrader.activity.user.UserDelegateDoneScreen
import kr.easw.estrader.activity.user.UserDelegateFailedScreen
import kr.easw.estrader.activity.user.UserPriceInputScreen
import kr.easw.estrader.activity.user.UserProfileChangeScreen
import kr.easw.estrader.activity.user.UserProfileScreen
import kr.easw.estrader.activity.user.UserSelectScreen
import kr.easw.estrader.activity.user.component.WebViewScreen
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.UserScreenNavigator

class NewMainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            val model = viewModel<EstraderViewModel>()
            LaunchedEffect(Unit) {
                model.contractData.erase(context)
                model.dealerData.erase(context)
                model.recruitmentData.erase(context)
                model.sessionData.erase(context)
            }
            val controller = rememberNavController()
            val redirector: (String) -> Unit = {
                controller.navigate(it)
            }
            val router: UserScreenNavigator = { route, header ->
                controller.navigate(route)
            }
            NavHost(navController = controller, startDestination = "home") {
                composable("home") {
                    NewMainScreen(redirector)
                }
                composable("map") {
                    NewMapScreen(redirector, -1L)
                }
                composable("map/{id}", arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                    NewMapScreen(redirector, it.arguments?.getLong("id") ?: -1L)
                }
                // ---- LEGACY COMPONENTS ----
                // TODO : Replace legacy components with new ones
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
                composable(
                    "suggestPrice/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.LongType })
                ) {
                    EstraderScreen.UserPriceInputScreen(
                        itemId = it.arguments!!.getLong("itemId"),
                        router
                    )
                }
                composable(
                    "await/{recruitmentId}",
                    arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
                ) {
                    EstraderScreen.UserAwaitScreen(it.arguments!!.getLong("recruitmentId"), router)
                }
                composable(
                    "recruitmentResult/{recruitmentId}",
                    arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
                ) {
                    EstraderScreen.UserSelectScreen(
                        recruitmentId = it.arguments!!.getLong("recruitmentId"),
                        router
                    )
                }
                composable("network_error") {
                    ErrorScreen(controller)
                }
                composable("title") {
                    // TODO
                }
                composable(
                    "userSelect/{recruitmentId}",
                    arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType }),
                    deepLinks = listOf(
                        navDeepLink {
                            uriPattern = "estrader://user_select/{recruitmentId}"
                        }
                    )
                ) {
                    EstraderScreen.UserSelectScreen(it.arguments!!.getLong("recruitmentId"), router)
                }
                composable("contractComplete") {
                    EstraderScreen.UserDelegateDoneScreen(router)
                }
                composable("contractFailed") {
                    EstraderScreen.UserDelegateFailedScreen(router)
                }
                composable(
                    "confirmScreen/{recruitmentId}",
                    arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
                ) {
                    EstraderScreen.UserConfirmScreen(it.arguments!!.getLong("recruitmentId"), router)
                }
            }
        }
    }
}