package kr.easw.estrader.activity.user

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kr.easw.estrader.activity.ErrorScreen
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.user.component.TitleBarComponent
import kr.easw.estrader.activity.user.component.TitleFooterComponent
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.util.toastShort


@Composable
@Preview
fun MainPanelInternal(navigator: (String) -> Unit = {}) {
    val host = rememberNavController()
    val currentRoute by host.currentBackStackEntryAsState()
    val context = LocalContext.current
    var requireHeaderFooter by remember { mutableStateOf(true) }
    var lastBackPressedTime by remember { mutableLongStateOf(-1L) }
    BackHandler {
        if (System.currentTimeMillis() - lastBackPressedTime > 2000) {
            lastBackPressedTime = System.currentTimeMillis()
            context.toastShort("뒤로 가기 버튼을 한번 더 누르면 종료됩니다.")
            return@BackHandler
        }
        (context as? Activity)?.finishAndRemoveTask()
    }
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.WHITE)
    ) {
        if (requireHeaderFooter) EstraderScreen.Component.TitleBarComponent()

        NavHost(
            navController = host,
            startDestination = "home",
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            composable("home") {
                EstraderScreen.UserHomeScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("list") {
                EstraderScreen.UserListScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }

            }
            composable("map") {
                EstraderScreen.UserMapScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("profile") {

            }
            composable(
                "itemDetail/{itemId}",
                arguments = listOf(navArgument("itemId") { type = NavType.LongType })
            ) {
                EstraderScreen.ItemDetailScreen(itemId = it.arguments!!.getLong("itemId")) { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable(
                "suggestPrice/{itemId}",
                arguments = listOf(navArgument("itemId") { type = NavType.LongType })
            ) {
                EstraderScreen.UserPriceInputScreen(itemId = it.arguments!!.getLong("itemId")) { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("await") {
                EstraderScreen.UserAwaitScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable(
                "recruitmentResult/{recruitmentId}",
                arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
            ) {
                EstraderScreen.UserSelectScreen(recruitmentId = it.arguments!!.getLong("recruitmentId")) { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("network_error") {
                ErrorScreen(host)
            }
            composable("title") {
                // TODO
            }
            composable(
                "userSelect/{recruitmentId}",
                arguments = listOf(navArgument("recruitmentId") { type = NavType.LongType })
            ) {
                EstraderScreen.UserSelectScreen(it.arguments!!.getLong("recruitmentId")) { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("contractComplete") {
                EstraderScreen.UserDelegateDoneScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("contractComplete") {
                EstraderScreen.UserDelegateDoneScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
            composable("confirmScreen") {
                EstraderScreen.UserConfirmScreen { route, header ->
                    requireHeaderFooter = header
                    host.navigate(route)
                }
            }
        }
        if (requireHeaderFooter) {
            EstraderScreen.Component.TitleFooterComponent(destinationProvider = {
                currentRoute?.destination?.route ?: ""
            }) {
                host.navigate(it)
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.MainPanel(navigator: (String) -> Unit) = MainPanelInternal(navigator)