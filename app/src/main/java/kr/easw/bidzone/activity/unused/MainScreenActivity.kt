package kr.easw.bidzone.activity.unused

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.delay
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.IntroScreen
import kr.easw.bidzone.activity.TitleScreen
import kr.easw.bidzone.data.model.EstraderViewModel


class MainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContent {
            val viewModel: EstraderViewModel = viewModel()
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "intro") {
                composable("intro") {
                    EstraderScreen.IntroScreen()
                    LaunchedEffect(Unit) {
                        viewModel.taskManager.runAtUI {
                            delay(3000)
                            println("Navigating Main")
                            this@MainScreenActivity.startActivity(Intent(this@MainScreenActivity, UserMainActivity::class.java))
                            finish()
                        }
                    }
                }

                composable("title") {
                    EstraderScreen.TitleScreen { navController.navigate(it) }
                }

                composable("signup") {
                    EstraderScreen.SignUpScreen { navController.navigate(it) }
                }
            }
        }
    }
}
