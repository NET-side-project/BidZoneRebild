package kr.easw.bidzone.activity.component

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
import kr.easw.bidzone.util.REGULAR_ELEMENT_PADDING
import java.text.DecimalFormat

@Composable
fun AnimatedInputPrice(
    price: Long,
    modifier: Modifier = Modifier
) {
    val priceFormat = DecimalFormat("#,###원")
    var oldPrice by remember { mutableLongStateOf(price) }
    SideEffect { oldPrice = price }
    val priceString = priceFormat.format(price)
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        priceString.forEachIndexed { index, char ->
            if ((!char.isDigit() && char.toString() != "원") || (index == priceString.length - 2 && price >= oldPrice)) {
                AnimatedContent(
                    targetState = "$char$index",
                    transitionSpec = {
                        if (char.toString() != ",") {
                            (slideInVertically { -it } + fadeIn(tween(800))).togetherWith(
                                slideOutVertically { -it } + fadeOut(tween(800)))
                        } else {
                            (slideInHorizontally { -it } + fadeIn(tween(800))).togetherWith(
                                slideOutHorizontally { -it } + fadeOut(tween(800)))
                        }
                    }, label = ""
                ) { state ->
                    Text(
                        text = state.first().toString(),
                        fontSize = 35.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier
                            .padding(bottom = 15.dp/2),
                        textAlign = TextAlign.Center,
                        softWrap = false
                    )
                }
            } else {
                Text(
                    text = char.toString(),
                    fontSize = 35.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .padding(top = REGULAR_ELEMENT_PADDING)
                        .padding(bottom = 30.dp),
                    textAlign = TextAlign.Center,
                    softWrap = false
                )
            }
        }
    }
}
