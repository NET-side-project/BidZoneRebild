package kr.easw.estrader.activity

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.estrader.R
import kr.easw.estrader.data.model.EstraderViewModel

@Composable
@Preview
fun TitleScreenInternal(viewModel: EstraderViewModel = viewModel(), navigator: (String) -> Unit = {}) {
    Column(
        modifier = Modifier
            .background(Color(255, 255, 255))
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = R.drawable.main_screen),
            contentDescription = "Main Screen",
            modifier = Modifier
                .size(400.dp)
                .padding(30.dp)
        )
        Text(
            text = "새로운 부동산 O2O 경매 서비스",
            color = Color.Black,
            modifier = Modifier.wrapContentSize()
        )
        Spacer(modifier = Modifier.height(32.dp))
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
//                navigator("signin")
                navigator("main")
            }) {
            Text(text = "로그인")
        }
        Spacer(modifier = Modifier.height(20.dp))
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
            Text(text = "회원가입")
        }
    }
}

@Composable
fun EstraderScreen.Companion.TitleScreen(navigator: (String) -> Unit) = TitleScreenInternal(navigator = navigator)