package kr.easw.estrader.activity

import android.os.Build.VERSION.SDK_INT
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.ImageLoader
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import com.google.firebase.FirebaseApp
import kr.easw.estrader.activity.user.MainPanel
import kr.easw.estrader.util.HandlerWrapper

class MainScreenActivity : AppCompatActivity() {
    private val handler = HandlerWrapper.create()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "intro") {
                composable("intro") {
                    ImageLoader.Builder(LocalContext.current)
                        .components {
                            if (SDK_INT >= 28) {
                                add(ImageDecoderDecoder.Factory())
                            } else {
                                add(GifDecoder.Factory())
                            }
                        }
                        .build()
                    EstraderScreen.IntroScreen()
                    handler.postDelayedAtUI(this@MainScreenActivity, 3000) {
                        navController.navigate("title")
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

                composable("signup") {
                    EstraderScreen.SignUpScreen { navController.navigate(it) }
                }
            }
        }
    }


}