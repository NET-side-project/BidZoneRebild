package kr.easw.bidgaza.activity.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.bidgaza.util.REGULAR_ELEMENT_PADDING
import java.text.DecimalFormat

@Composable
fun AnimatedInputPrice(
    price: Long,
    modifier: Modifier = Modifier
) {
    val priceFormat = DecimalFormat("#,###원")
    val priceString = priceFormat.format(price)
    
    Text(
        text = priceString,
        fontSize = 35.sp,
        color = Color.Black,
        fontWeight = FontWeight.ExtraBold,
        textAlign = TextAlign.Center,
        softWrap = false,
        modifier = modifier
    )
}
