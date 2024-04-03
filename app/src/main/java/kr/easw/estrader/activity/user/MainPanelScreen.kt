package kr.easw.estrader.activity.user

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.util.topBorder

@Composable
@Preview
fun MainPanelInternal(navigator: (String) -> Unit = {}) {
    val host = rememberNavController()
    Box {
        Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxSize()) {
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
                    EstraderScreen.UserProfileScreen {
                        host.navigate(it)
                    }
                }
                composable(
                    "itemDetail/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.StringType })
                ) {
                    EstraderScreen.ItemDetailScreen(itemId = it.arguments!!.getString("itemId")!!) {
                        host.navigate(it)
                    }
                }
                composable(
                    "suggestPrice/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.StringType })
                ) {
                    EstraderScreen.UserPriceInputScreen {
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
                TextButton(
                    onClick = { host.navigate("home") },
                    modifier = Modifier.padding(horizontal = 15.dp)
                ) {
                    Text("홈화면", fontSize = 20.sp, color = Color.Black)
                }
//                VerticalDivider(modifier = Modifier.padding(10.dp))

                TextButton(
                    onClick = { host.navigate("list") },
                    modifier = Modifier.padding(horizontal = 15.dp)
                ) {
                    Text("리스트", fontSize = 20.sp, color = Color.Black)
                }
//                VerticalDivider(modifier = Modifier.padding(10.dp))

                TextButton(
                    onClick = { host.navigate("map") },
                    modifier = Modifier.padding(horizontal = 15.dp)
                ) {
                    Text("지도", fontSize = 20.sp, color = Color.Black)
                }
//                VerticalDivider(modifier = Modifier.padding(10.dp))

                TextButton(
                    onClick = { host.navigate("profile") },
                    modifier = Modifier.padding(horizontal = 15.dp)
                ) {
                    Text("내정보", fontSize = 20.sp, color = Color.Black)
                }
            }
        }

    }
}

@Composable
fun EstraderScreen.Companion.MainPanel(navigator: (String) -> Unit) = MainPanelInternal(navigator)