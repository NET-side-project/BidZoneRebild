package kr.easw.bidgaza.activity.component

import android.content.Context
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.bidgaza.activity.EstraderScreen
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.util.HorizontalAlignedColumn
import kr.easw.bidgaza.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidgaza.util.containerContents
import kr.easw.bidgaza.util.toastShort

private const val MAX_PRICE_LENGTH = 15

private val DIGITS = listOf(
    "1", "2", "3", "4", "5", "6", "7", "8", "9", "00", "0", null
)

@Composable
@Preview
fun PriceInputPanelInternal(priceState: MutableState<Long> = mutableLongStateOf(0L)) {
    val context = LocalContext.current
    val price by priceState
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 가격 표시 영역
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedInputPrice(
                price = price,
                modifier = Modifier
            )
            
            // 한글 표기
            LocalizedNumberDisplay(priceState)
        }
        
        // 숫자 키패드
        DigitPanel(
            context = context,
            state = priceState,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun LocalizedNumberDisplay(state: State<Long>) {
    val value by state
    Text(
        text = convertNumberToKorean(value),
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = Color(0xFF666666),
        modifier = Modifier.padding(vertical = 8.dp),
        textAlign = TextAlign.Center
    )
}

@Composable
private fun DigitPanel(
    context: Context,
    state: MutableState<Long>,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier
    ) {
        items(DIGITS.size) { index ->
            val digit = DIGITS[index]
            Text(
                text = digit ?: "삭제",
                fontSize = 32.sp,
                color = if (digit != null) Color(0xFF1A1A1A) else Color(0xFFFF4444),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .heightIn(72.dp)
                    .clickable { onClickDigit(context, state, digit) }
                    .padding(vertical = 16.dp)
            )
        }
    }
}

private fun onClickDigit(context: Context, state: MutableState<Long>, digit: String?) {
    var value by state
    if (digit != null) {
        if (value.toString().length + digit.length < MAX_PRICE_LENGTH) {
            if (digit.toLong() == 0L && value == 0L) return
            value = (value.toString() + digit).toLong()
        } else {
            context.toastShort("최대 금액을 초과하였습니다.")
        }
    } else {
        val valueText = value.toString()
        value = if (valueText.length > 1) {
            valueText.substring(0, valueText.length - 1).toLong()
        } else 0L
    }
}

private fun convertNumberToKorean(number: Long): String {
    if (number <= 0) {
        return "0원"
    }
    val units = arrayOf("", "만", "억", "조", "경")
    val numbers = arrayOf("", "일", "이", "삼", "사", "오", "육", "칠", "팔", "구")
    val positions = arrayOf("", "십", "백", "천")

    var remaining = number
    var won = ""
    var index = 0

    while (remaining > 0) {
        val part = remaining % 10000
        var partString = ""
        var temp = part

        for (i in 0..3) {
            val digit = temp % 10
            if (digit > 0) {
                partString = numbers[digit.toInt()] + positions[i] + partString
            }
            temp /= 10
        }
        if (part > 0) {
            won = partString + units[index] + won
        }
        remaining /= 10000
        index++
    }
    return won + "원"
}

@Composable
fun EstraderScreen.Component.Companion.PriceInputPanel(priceState: MutableState<Long>) {
    PriceInputPanelInternal(priceState)
}
