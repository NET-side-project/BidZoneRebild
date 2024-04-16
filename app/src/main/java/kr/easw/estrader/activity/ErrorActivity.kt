package kr.easw.estrader.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kr.easw.estrader.activity.user.MainPanel
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText

class ErrorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "error_screen") {
                composable("error_screen") {
                    ErrorScreen(navController)
                }
                composable("home") {
                    EstraderScreen.MainPanel { navController.navigate(it) }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorScreenPreview() {
    val navController = rememberNavController()
    ErrorScreen(navController = navController)
}

// private fun으로 하면 MainPanelScreen에서 못봐서 public 으로 바꿈
@Composable
fun ErrorScreen(navController: NavController) {
    AlignedColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR)
    ) {
        WrappedText(
            Modifier.fillMaxWidth(),
            "오류가\n발생하였습니다.",
            40.sp,
            AppColors.WHITE,
            FontWeight.Bold,
            TextAlign.Center
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING)

        Button(
            onClick = {
                navController.navigate("home")
            },
            colors = ButtonDefaults.buttonColors(AppColors.BUTTON_BACKGROUND_1),

            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth()
                .padding(horizontal = 48.dp)
        ) {
            Text(
                text = "홈으로 가기",
                color = AppColors.MAIN_COLOR,
                fontWeight = FontWeight.Bold
            )
        }
    }
}