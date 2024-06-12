package kr.easw.estrader.activity.newui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class NewMainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val controller = rememberNavController()
            val redirector: (String) -> Unit = {
                controller.navigate(it)
            }
            NavHost(navController = controller, startDestination = "main") {
                composable("main") {
                    NewMainScreen(redirector)
                }
                composable("map") {
                    NewMapScreen(redirector, -1L)
                }
                composable("map/{id}", arguments = listOf(navArgument("id") { type = NavType.LongType })) {
                    NewMapScreen(redirector, it.arguments?.getLong("id") ?: -1L)
                }
            }
        }
    }
}