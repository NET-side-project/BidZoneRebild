package kr.easw.estrader.activity.user.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors

@Composable
fun TitleBarComponentInternal(
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start,
    color: Color = AppColors.colorMain,
    fontSize: TextUnit = 20.sp,
    fontWeight: FontWeight = FontWeight.ExtraBold
) {
    Text(
        text = "BIDGAZA",
        fontSize = fontSize,
        color = color,
        fontWeight = fontWeight,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 20.dp, start = 20.dp)
            .background(AppColors.white),
        textAlign = textAlign

    )
}

@Composable
fun EstraderScreen.Component.Companion.TitleBarComponent() {
    println("TitleBarComponent")
}