package kr.easw.bidzone.activity.unused

import ItemDetailScreen
import WebViewScreen
import android.app.Activity
import android.os.Bundle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import kr.easw.bidzone.activity.ErrorScreen
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.component.SimpleLoadingPanel
import kr.easw.bidzone.activity.user.UserAwaitScreen
import kr.easw.bidzone.activity.user.UserConfirmScreen
import kr.easw.bidzone.activity.user.UserDelegateDoneScreen
import kr.easw.bidzone.activity.user.UserDelegateFailedScreen
import kr.easw.bidzone.activity.user.UserListScreen
import kr.easw.bidzone.activity.user.UserPriceInputScreen
import kr.easw.bidzone.activity.user.UserProfileChangeScreen
import kr.easw.bidzone.activity.user.UserProfileScreen
import kr.easw.bidzone.activity.user.UserSelectScreen
import kr.easw.bidzone.activity.user.component.TitleFooterComponent
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.util.LoadingPanelToggle
import kr.easw.bidzone.util.UserScreenNavigator
import kr.easw.bidzone.util.toastShort

class UserMainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainPanelInternal()
        }
    }

    @Composable
    @Preview
    fun MainPanelInternal(navigator: (String) -> Unit = {}) {
        val context = LocalContext.current

        val isLoading = remember { mutableStateOf(false) }
        var lastBackPressedTime by remember { mutableLongStateOf(-1L) }
        BackHandler {
            if (System.currentTimeMillis() - lastBackPressedTime > 2000) {
                lastBackPressedTime = System.currentTimeMillis()
                context.toastShort("뒤로 가기 버튼을 한번 더 누르면 종료됩니다.")
                return@BackHandler
            }
            (context as? Activity)?.finishAndRemoveTask()
        }

        Box(Modifier.fillMaxSize()) {
            Box(
                Modifier
                    .fillMaxSize()
                    .zIndex(1f)
            ) {
                AnimatedVisibility(
                    visible = isLoading.value,
                    enter = fadeIn(animationSpec = tween(500, easing = LinearEasing)),
                    exit = fadeOut(animationSpec = tween(500, easing = LinearEasing))
                ) {
                    EstraderScreen.Component.SimpleLoadingPanel(true)
                }
            }
            Box {
                MainPanelContent(isLoading)
            }
        }
    }

    @Composable
    private fun MainPanelContent(loadingState: MutableState<Boolean>) {
        var loading by loadingState
        val host = rememberNavController()
        val currentRoute by host.currentBackStackEntryAsState()
        val navController = rememberNavController()

        var requireHeaderFooter by remember { mutableStateOf(true) }
        val router: UserScreenNavigator = { route, header ->
            requireHeaderFooter = header
            host.navigate(route)
        }
        val loadingScreenToggle: LoadingPanelToggle = { loading = !loading }
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.WHITE)
        ) {
            NavHost(
                navController = host,
                startDestination = "home",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                composable("home") {
                    EstraderScreen.UserHomeScreen(router)
                }
                composable("list") {
                    EstraderScreen.UserListScreen(router, loadingScreenToggle)

                }
                composable("map") {
                    EstraderScreen.UserMapScreen(router)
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
                    EstraderScreen.UserAwaitScreen(it.arguments!!.getLong("recruitmentId")) { route, header ->
                        requireHeaderFooter = header
                        host.navigate(route)
                    }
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
                    ErrorScreen(host)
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
                    EstraderScreen.UserConfirmScreen(it.arguments!!.getLong("recruitmentId")) { route, header ->
                        requireHeaderFooter = header
                        host.navigate(route)
                    }
                }
                composable("signup") {
                    EstraderScreen.SignUpScreen { navController.navigate(it) }
                }
                composable("findid") {
                    EstraderScreen.FindIDScreen { navController.navigate(it) }
                }
                composable("findpw") {
                    EstraderScreen.FindPWScreen { navController.navigate(it) }
                }
                composable(
                    route = "signin",
                    deepLinks = listOf(navDeepLink {
                        uriPattern = "android-app://androidx.navigation/sign"
                    })
                ) {
                    EstraderScreen.SignInScreen(router)
                }
            }

            //requireHeaderFooter 변동 고정
            if (requireHeaderFooter) {
                EstraderScreen.Component.TitleFooterComponent(destinationProvider = {
                    val route = currentRoute?.destination?.route ?: ""
                    if (route == "home" || route == "list" || route.startsWith("itemDetail/") || route == "map" || route == "profile") {
                        route
                    } else {
                        ""
                    }
                }) {
                    host.navigate(it)
                }
            }
        }
    }

    @Composable
    fun EstraderScreen.Companion.MainPanel(navigator: (String) -> Unit) =
        MainPanelInternal(navigator)
}
