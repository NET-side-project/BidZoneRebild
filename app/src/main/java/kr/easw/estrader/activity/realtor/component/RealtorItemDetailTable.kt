package kr.easw.estrader.activity.realtor.component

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
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.common.requests.RecruitmentDataResponse
import kr.easw.estrader.util.PRICE_FORMAT
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText

@Composable
fun RealtorItemDetailTableInternal(
    item: EstateFetchResponse.DetailedEstateData,
    recruitmentDetail: RecruitmentDataResponse.RecruitmentDetail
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

private fun constructMetadataFrom(item: EstateFetchResponse.DetailedEstateData, recruitmentDetail: RecruitmentDataResponse.RecruitmentDetail): Map<String, String> {
    return mapOf(
        "사건 번호" to item.caseId,
        "관할 법원" to item.court,
        "주소" to item.address,
        "최저매수가격" to item.pricing.toString(),
        "입찰희망가" to PRICE_FORMAT.format(recruitmentDetail.offeringPrice),
        "비고" to item.description
    )
}

@Composable
fun EstraderScreen.Component.Companion.RealtorItemDetailTable(
    item: EstateFetchResponse.DetailedEstateData,
    recruitmentDetail: RecruitmentDataResponse.RecruitmentDetail
) =
    RealtorItemDetailTableInternal(item, recruitmentDetail)