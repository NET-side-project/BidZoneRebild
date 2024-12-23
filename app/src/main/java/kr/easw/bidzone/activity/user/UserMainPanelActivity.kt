package kr.easw.bidzone.activity.user

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.util.UserScreenNavigator

class UserMainPanelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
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
            val itemId = intent.getLongExtra("itemId", 0)
            NavHost(navController = controller, startDestination = "suggestPrice/{itemId}") {
                composable(
                    "suggestPrice/{itemId}",
                    arguments = listOf(navArgument("itemId") {
                        type = NavType.LongType
                        defaultValue = itemId
                    })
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