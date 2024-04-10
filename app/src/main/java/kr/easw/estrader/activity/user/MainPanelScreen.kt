package kr.easw.estrader.activity.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Cottage
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.TitleText
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.util.topBorder

@Composable
@Preview
fun MainPanelInternal(navigator: (String) -> Unit = {}) {
    val host = rememberNavController()
    val currentRoute by host.currentBackStackEntryAsState()
    val currentDestination = currentRoute?.destination?.route
    Box {
        Column(
            verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier
                .fillMaxSize()
                .background(AppColors.white)
        ) {
            TitleText()

            NavHost(
                navController = host,
                startDestination = "home",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                composable("home") {
                    EstraderScreen.UserHomeScreen {
                        host.navigate(it)
                    }
                }
                composable("list") {
                    EstraderScreen.UserListScreen {
                        host.navigate(it)
                    }

                }
                composable("map") {
                    EstraderScreen.UserMapScreen {
                        host.navigate(it)
                    }
                }
                composable("profile") {

                }
                composable(
                    "itemDetail/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.LongType })
                ) {
                    EstraderScreen.ItemDetailScreen(itemId = it.arguments!!.getLong("itemId")) {
                        host.navigate(it)
                    }
                }
                composable(
                    "suggestPrice/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.LongType })
                ) {
                    EstraderScreen.UserPriceInputScreen(itemId = it.arguments!!.getLong("itemId")) {
                        host.navigate(it)
                    }
                }
                composable("await") {
                    EstraderScreen.UserAwaitScreen {
                        host.navigate(it)
                    }
                }
                composable("match") {
                    EstraderScreen.UserMatchScreen {
                        host.navigate(it)
                    }
                }
                composable("recruitmentResult/{recruitmentId}") {
                    EstraderScreen.UserSelectScreen(recruitmentId = it.arguments!!.getLong("recruitmentId")) {
                        host.navigate(it)
                    }
                }
                composable("network_error") {
                    // TODO
                }
                composable("title") {
                    navigator("title")
                }
                composable("usersel") {
                    EstraderScreen.UserSelectScreen {
                        host.navigate(it)
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(40.dp)
                    .topBorder(1.dp, Color.Gray),
                horizontalArrangement = Arrangement.Center
            ) {
                NavigationIconButton(
                    icon = Icons.Outlined.Cottage,
                    label = "홈",
                    isSelected = currentDestination == "home",
                    onClick = { host.navigate("home") }
                )

                NavigationIconButton(
                    icon = Icons.Outlined.List,
                    label = "리스트",
                    isSelected = currentDestination == "list",
                    onClick = { host.navigate("list") }
                )

                NavigationIconButton(
                    icon = Icons.Outlined.Map,
                    label = "지도",
                    isSelected = currentDestination == "map",
                    onClick = { host.navigate("map") }
                )

                NavigationIconButton(
                    icon = Icons.Outlined.AccountBox,
                    label = "내정보",
                    isSelected = currentDestination == "profile",
                    onClick = { host.navigate("profile") }
                )
            }


        }

    }
}

@Composable
fun NavigationIconButton(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier
            .padding(horizontal = 15.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(20.dp),
                tint = if (isSelected) Color(49, 108, 228) else Color(170, 170, 170)
            )
            Text(
                label,
                fontSize = 15.sp,
                color = if (isSelected) Color(49, 108, 228) else Color(170, 170, 170)
            )
        }
    }
}

@Composable
fun EstraderScreen.Companion.MainPanel(navigator: (String) -> Unit) = MainPanelInternal(navigator)