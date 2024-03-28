package kr.easw.estrader.activity

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import kr.easw.estrader.R
import kr.easw.estrader.preview.HandlerWrapperProvider
import kr.easw.estrader.util.HandlerWrapper

@Composable
@Preview
fun IntroScreenInternal() {
    Column(
        modifier = Modifier
            .background(Color(49, 108, 228))
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            painter = painterResource(id = R.drawable.intro_icon),
            tint = Color.White,
            contentDescription = "Intro icon",
            modifier = Modifier
                .size(60.dp)
        )
    }
}

@Composable
fun EstraderScreen.Companion.IntroScreen() = IntroScreenInternal()