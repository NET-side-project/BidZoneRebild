package kr.easw.bidzone.activity.realtor

import android.content.Context
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.delay
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.animations.PingingLoadingIcon
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.DealerData
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.AlignedColumn
import kr.easw.bidzone.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidzone.util.VerticalSpacer
import kr.easw.bidzone.util.WrappedText

import java.text.DecimalFormat


private val format = DecimalFormat("#,###원")

@Composable
fun RealtorWaitScreenInternal(
    navigator: (String) -> Unit = {}, viewModel: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    val dataReceived by viewModel.dealerDataForContract.acquireLastData(context).observeAsState()
    val snapshot = dataReceived

    Log.d("X3 | dataReceived 값 확인", "X3 | dataReceived 값 확인 $dataReceived")

//    val contractReceived by viewModel.contractData.acquireLastData(context).observeAsState()
//    val contract = contractReceived
//    if (contract != null) {
//        navigator("realtorPdf")
//    } else
    if (snapshot != null) {
        RealtorWaitScreenWithContents(context, viewModel, snapshot, navigator)
    } else {
        RealtorWaitScreenPlaceholder()
    }
    LaunchedEffect(Unit) {
        while (true) {
            viewModel.backend.realtor.heartBeat(context)
            delay(3000L)
        }
    }
}

@Composable
private fun RealtorWaitScreenPlaceholder() {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR)
    ) {
        EstraderScreen.Animation.PingingLoadingIcon(Modifier.size(256.dp), Color.White, 10f)
        Column(Modifier.padding(start = REGULAR_ELEMENT_PADDING)) {
            VerticalSpacer(REGULAR_ELEMENT_PADDING * 10)
            WrappedText("대리위임\n대기 중 입니다.", 30.sp, AppColors.WHITE, FontWeight.ExtraBold)
            VerticalSpacer(16.dp)
            WrappedText("잠시만 기다려 주십시오", 15.sp, AppColors.WHITE, FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun RealtorWaitScreenWithContents(
    context: Context,
    model: EstraderViewModel,
    snapshot: DealerData.RecruitmentData,
    navigator: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 25.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .border(2.dp, Color.White)
                    .clickable {
                        model.taskManager.runAtIo {
                            model.dealerData.erase(context)
                            model.taskManager.runAtUI {
                                navigator("realtorItemDetail/${snapshot.itemId}/${snapshot.recruitmentId}")
                            }
                        }
                    },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    painter = rememberAsyncImagePainter(
                        model = snapshot.imageUrl, placeholder = rememberVectorPainter(
                            image = Icons.Outlined.Image
                        )
                    ),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(128.dp),
                )
                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Text(
                        text = snapshot.caseId,
                        fontSize = 15.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Start
                    )
                    Text(
                        text = format.format(snapshot.offeringPrice),
                        fontSize = 15.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Light,
                        textAlign = TextAlign.Start
                    )
                }

            }

            Text(
                text = "대리위임\n신청이 왔습니다.",
                fontSize = 30.sp,
                color = AppColors.WHITE,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = REGULAR_ELEMENT_PADDING)
                    .padding(top = REGULAR_ELEMENT_PADDING * 10),
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "상세내역을 확인 후\n수수료를 제안해주세요",
                fontSize = 15.sp,
                color = AppColors.WHITE,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = REGULAR_ELEMENT_PADDING),
                textAlign = TextAlign.Start
            )
        }
    }
}

//미리보기
@Composable
@Preview
fun RealtorWaitScreenInternalPreview() {
    RealtorWaitScreenInternal(navigator = {})
}

@Composable
fun EstraderScreen.Companion.RealtorAwaitScreen(navigator: (String) -> Unit) {
    RealtorWaitScreenInternal(navigator)
}