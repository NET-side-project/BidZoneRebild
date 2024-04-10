package kr.easw.estrader.activity.realtor.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING

@Composable
fun RealtorItemDetailTableInternal(item: EstateFetchResponse.DetailedEstateData) {
    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = "매물 정보",
            fontSize = 20.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = REGULAR_ELEMENT_PADDING),
            textAlign = TextAlign.Start
        )
        val metadata = mapOf(
            "사건 번호" to item.caseId,
            "관할 법원" to item.court,
            "주소" to item.address,
            "가격" to item.pricing.toString(),
            "비고" to item.description
        )
        for ((key, value) in metadata) {
            Row(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING)) {
                Text(
                    text = key,
                    fontSize = 15.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .wrapContentHeight()
                        .widthIn(150.dp),
                    textAlign = TextAlign.Start
                )

                Text(
                    text = value,
                    fontSize = 15.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Light,
                    modifier = Modifier.wrapContentSize(),
                    textAlign = TextAlign.Start
                )
            }
        }

    }
}


@Composable
fun EstraderScreen.Component.Companion.RealtorItemDetailTable(item: EstateFetchResponse.DetailedEstateData) =
    RealtorItemDetailTableInternal(item)