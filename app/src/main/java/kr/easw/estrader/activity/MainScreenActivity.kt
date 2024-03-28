package kr.easw.estrader.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kr.easw.estrader.util.HandlerWrapper

class MainScreenActivity : AppCompatActivity() {
    private val handler = HandlerWrapper.create()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "intro") {
                composable("intro") {
                    EstraderScreen.IntroScreen()
                    handler.postDelayedAtUI(this@MainScreenActivity, 3000) {
                        navController.navigate("title")
                    }
                }

                composable("title") {
                    EstraderScreen.TitleScreen { navController.navigate(it) }
                }

                composable("signin") {

                }

                composable("signup") {
                    EstraderScreen.SignUpScreen { navController.navigate(it) }
                }
            }
        }
    }


}