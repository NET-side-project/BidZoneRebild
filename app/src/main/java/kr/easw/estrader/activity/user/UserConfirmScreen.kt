package kr.easw.estrader.activity.user

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.common.requests.RecruitmentDataResponse
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.CenteredText
import kr.easw.estrader.util.PRICE_FORMAT
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText
import kr.easw.estrader.util.containerContents


@Composable
@Preview
fun UserConfirmScreenScreenInternal(
    recruitmentId: Long = 0L,
    navigator: UserScreenNavigator = { _, _ -> },
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    var recruitmentData by remember {
        mutableStateOf<RecruitmentDataResponse.RecruitmentDetail?>(
            null
        )
    }
    var item by remember { mutableStateOf<EstateFetchResponse.DetailedEstateData?>(null) }
    val snapshotRecruitment = recruitmentData
    val snapshotItem = item
    if (snapshotRecruitment == null || snapshotItem == null) {
        AlignedColumn {
            WrappedText("데이터 불러오는 중...", 20.sp, weight = FontWeight.Bold)
        }
    } else {
        UserConfirmScreenLayout(navigator, snapshotRecruitment, snapshotItem)
    }
    LaunchedEffect(Unit) {
        model.backend.shared.requestRecruitmentData(context, recruitmentId) {
            it.onLeft {
                navigator("error", false)
            }.onRight { response ->
                recruitmentData = response.detail
                model.backend.opened.requestDataById(context, response.detail.itemId) { estateResponse ->
                    estateResponse.onLeft {
                        navigator("error", false)
                    }.onRight { data ->
                        item = data
                    }
                }
            }
        }
    }
}

@Composable
private fun UserConfirmScreenLayout(
    navigator: UserScreenNavigator,
    items: RecruitmentDataResponse.RecruitmentDetail,
    itemData: EstateFetchResponse.DetailedEstateData
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.weight(0.9f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))

            CenteredText(
                "대리위임 신청이\n완료 되었습니다!",
                32.sp, AppColors.WHITE, FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(50.dp))

            CenteredText(
                "등록하신 법원 경매 매수신청이\n대리인들에게 전달되었습니다.",
                24.sp, AppColors.WHITE, FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(20.dp))

            CenteredText(
                "대리인의 수락을 받는 즉시\n알림을 드리겠습니다.",
                24.sp, AppColors.WHITE, FontWeight.ExtraBold
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                border = BorderStroke(1.dp, AppColors.LINE_COLOR),
                color = AppColors.WHITE,
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CenteredText(
                        "신청내용",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                }
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .padding(top = 40.dp)
                        .padding(bottom = 20.dp)
                ) {
                    WrappedText(
                        "사건 번호 : ${itemData.caseId}",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                    // 해당 경매에 묶인 물건 개수 (이거 안적으면 입찰 무효, 부동산은 거의 1 고정)
                    WrappedText(
                        "물건 번호 : 1",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )

                    WrappedText(
                        "최저매각가격 : ${PRICE_FORMAT.format(itemData.pricing)}",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                    WrappedText(
                        "관할 법원 : ${itemData.court}",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                    WrappedText(
                        "매각 기일 : 2024년 7월 21일",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                    WrappedText(
                        "장소 : ${itemData.address}",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                    WrappedText(
                        "희망 입찰가 : ${PRICE_FORMAT.format(items.offeringPrice)}",
                        20.sp, AppColors.BLACK, FontWeight.Bold
                    )
                }
            }
            VerticalSpacer(REGULAR_ELEMENT_PADDING * 2)
            Button(modifier = Modifier
                .containerContents()
                .padding(horizontal = 30.dp), colors = ButtonDefaults.buttonColors(
                AppColors.MAIN_COLOR_BUTTON
            ), shape = RoundedCornerShape(10.dp), onClick = { navigator("home", true) }) {
                WrappedText("돌아가기", 20.sp, Color.White, weight = FontWeight.ExtraBold)
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.UserConfirmScreen(
    recruitmentId: Long,
    navigator: UserScreenNavigator
) =
    UserConfirmScreenScreenInternal(recruitmentId, navigator)
