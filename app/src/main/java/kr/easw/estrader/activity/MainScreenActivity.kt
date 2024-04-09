package kr.easw.estrader.activity

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.messaging
import kotlinx.coroutines.delay
import kr.easw.estrader.activity.realtor.RealtorMainPanel
import kr.easw.estrader.activity.user.MainPanel
import kr.easw.estrader.data.model.EstraderViewModel

class MainScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        Firebase.messaging.subscribeToTopic("recruitment")
        setContent {
            val viewModel: EstraderViewModel = viewModel()
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "intro") {
                composable("intro") {
                    EstraderScreen.IntroScreen()
                    LaunchedEffect(Unit) {
                        viewModel.runAtUI {
                            delay(3000)
                            println("Navigating Main")
                            navController.navigate("title")
                        }
                    }
                }

                composable("title") {
                    EstraderScreen.TitleScreen { navController.navigate(it) }
                }

                composable("signin") {
                    EstraderScreen.SignInScreen { navController.navigate(it) }
                }

                composable("main") {
                    EstraderScreen.MainPanel { navController.navigate(it) }
                }

                composable("realtor_main") {
                    EstraderScreen.RealtorMainPanel {
                        navController.navigate(it)
                    }
                }

                composable("signup") {
                    EstraderScreen.SignUpScreen { navController.navigate(it) }
                }
            }
        }
    }


}