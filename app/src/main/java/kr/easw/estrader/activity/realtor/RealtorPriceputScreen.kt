package kr.easw.estrader.activity.realtor

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.user.convertNumberToKorean
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import java.text.DecimalFormat


private val DIGIT_MAPPER = DecimalFormat("#,###원")
private val DIGITS = listOf(
    "1", "2", "3",
    "4", "5", "6",
    "7", "8", "9",
    "00", "0", null
)

@Composable
@Preview
fun RealtorPriceInputScreenInternal(
    recruitmentId: Long = 0L,
    navigator: (String) -> Unit = {},
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        var pricing by remember {
            mutableStateOf("0")
        }
        Column {
            Text(
                text = "입찰 신청 가격",
                fontSize = 20.sp,
                color = Color.Black,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = REGULAR_ELEMENT_PADDING * 3)
                    .padding(start = 20.dp),
                textAlign = TextAlign.Center
            )

            Text(
                text = DIGIT_MAPPER.format(pricing.toLong()),
                fontSize = 35.sp,
                color = Color.Black,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = REGULAR_ELEMENT_PADDING)
                    .padding(bottom = 30.dp),
                textAlign = TextAlign.Center
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentSize(Alignment.Center)
                    .border(
                        width = 1.dp,
                        color = AppColors.colorSub,
                        shape = RoundedCornerShape(20.dp)
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = convertNumberToKorean(pricing.toLong()),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .padding(end = 10.dp),
                    textAlign = TextAlign.Center
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = REGULAR_ELEMENT_PADDING + 30.dp)
                    .wrapContentHeight()
            ) {
                items(DIGITS.size) { index ->
                    val digit = DIGITS[index]
                    Text(text = digit ?: "삭제", fontSize = 30.sp, color = Color.Black,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .heightIn(REGULAR_ELEMENT_PADDING * 3)
                            .clickable {
                                if (digit != null) {
                                    if (pricing.length + digit.length < 15) {
                                        if (digit.toLong() == 0L && pricing.toLong() == 0L) return@clickable
                                        pricing += digit
                                    } else {
                                        Toast
                                            .makeText(
                                                context,
                                                "최대 금액을 초과했습니다.",
                                                Toast.LENGTH_SHORT
                                            )
                                            .show()
                                    }
                                } else {
                                    if (pricing.isNotEmpty()) {
                                        pricing = if (pricing.length <= 1) "0"
                                        else if (pricing.toLong() == 0L) "0"
                                        else pricing.substring(0, pricing.length - 1)
                                    }
                                }
                            }
                    )
                }
            }
            Button(
                onClick = {
                    applyToRecruitment(
                        recruitmentId,
                        context,
                        pricing.toLong(),
                        model,
                        navigator
                    )
                },
                modifier = Modifier
                    .padding(horizontal = 10.dp, vertical = 5.dp)
                    .padding(top = REGULAR_ELEMENT_PADDING * 2)
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Text(text = "위임 신청", fontSize = 20.sp, color = Color.White)
            }
        }
    }
}

private fun applyToRecruitment(
    recruitmentId: Long,
    context: Context,
    offeringPrice: Long,
    model: EstraderViewModel,
    navigator: (String) -> Unit
) {
    model.data.applyRecruitment(context, recruitmentId, offeringPrice) {
        it.onLeft {
            Toast.makeText(context, "입찰에 실패했습니다.", Toast.LENGTH_SHORT).show()
            navigator("realtorAwait")
        }.onRight {
            navigator("realtorPdf")
        }
    }
}

@Composable
fun EstraderScreen.Companion.RealtorPriceInputScreen(
    recruitmentId: Long,
    navigator: (String) -> Unit = {}
) =
    RealtorPriceInputScreenInternal(recruitmentId, navigator = navigator)