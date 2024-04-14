package kr.easw.estrader.activity

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.estrader.R
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText

@Composable
@Preview
fun TitleScreenInternal(
    viewModel: EstraderViewModel = viewModel(),
    navigator: (String) -> Unit = {}
) {
    AlignedColumn(
        modifier = Modifier
            .background(Color(255, 255, 255))
            .fillMaxSize(),
    ) {
        Image(
            painter = painterResource(id = R.drawable.main_screen),
            contentDescription = "Main Screen",
            modifier = Modifier
                .size(400.dp)
                .padding(30.dp)
        )
        WrappedText("새로운 부동산 O2O 경매 서비스", 14.sp)
        VerticalSpacer(32.dp)
        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(49, 108, 228),
                contentColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp),
            shape = RoundedCornerShape(40.dp),
            onClick = {
                navigator("signin")
            }) {
            WrappedText("로그인", 14.sp, Color.White)
        }
        VerticalSpacer(20.dp)
        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(255, 255, 255),
                contentColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 39.dp)
                .border(1.dp, Color.Black, RoundedCornerShape(39.dp)),
            shape = RoundedCornerShape(40.dp),
            onClick = {
                navigator("signup")
            }) {
            WrappedText("회원가입", 14.sp, Color.Black)
        }
    }
}

@Composable
fun EstraderScreen.Companion.TitleScreen(navigator: (String) -> Unit) =
    TitleScreenInternal(navigator = navigator)