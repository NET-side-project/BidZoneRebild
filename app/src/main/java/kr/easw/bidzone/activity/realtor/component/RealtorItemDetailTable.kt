package kr.easw.bidzone.activity.realtor.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.data.requests.EstateDetail
import kr.easw.bidzone.data.requests.RecruitmentDetail
import kr.easw.bidzone.util.PRICE_FORMAT
import kr.easw.bidzone.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidzone.util.VerticalSpacer
import kr.easw.bidzone.util.WrappedText


@Composable
fun RealtorItemDetailTableInternal(
    item: EstateDetail,
    recruitmentDetail: RecruitmentDetail
) {
    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
    ) {
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        WrappedText(Modifier.fillMaxWidth(), "매물 정보", 20.sp)
        val metadata = constructMetadataFrom(item, recruitmentDetail)
        for ((key, value) in metadata) {
            Row(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING)) {
                WrappedText(
                    Modifier
                        .wrapContentSize()
                        .widthIn(150.dp), key, 15.sp, weight = FontWeight.Bold
                )
                WrappedText(value, 15.sp, weight = FontWeight.Light)
            }
        }
    }
}

private fun constructMetadataFrom(item: EstateDetail, recruitmentDetail: RecruitmentDetail): Map<String, String> {
    return mapOf(
        "사건 번호" to item.summary.caseNumber,
        "관할 법원" to item.summary.court,
        "주소" to item.summary.address,
        "최저매수가격" to item.bid.minimumSellValue.toString(),
        "입찰희망가" to PRICE_FORMAT.format(recruitmentDetail.offeringPrice),
        "비고" to item.note
    )
}

@Composable
fun EstraderScreen.Component.Companion.RealtorItemDetailTable(
    item: EstateDetail,
    recruitmentDetail: RecruitmentDetail
) =
    RealtorItemDetailTableInternal(item, recruitmentDetail)