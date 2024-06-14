package kr.easw.estrader.activity.common.greetings

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kr.easw.estrader.R

@Composable
fun GreetingScreen() {
    Box {
        Column(
            Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.bidgaza_logo), contentDescription = "Logo"
            )
        }
        Column(
            Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "환영합니다!", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
            Text(
                text = "수많은 매물과 중개사의 길잡이, 비드가자가 함께합니다.",
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal
            )
        }
        Column(
            Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextButton(onClick = {}) {
                Text(text = "다음")
            }
        }
    }
}