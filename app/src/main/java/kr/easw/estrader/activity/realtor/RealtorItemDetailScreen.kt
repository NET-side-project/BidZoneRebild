package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.realtor.component.RealtorItemDetailTable
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.common.requests.RecruitmentDataResponse
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.HorizontalAlignedColumn
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.containerContents
import kr.easw.estrader.util.containerScrollable


@Composable
fun RealtorItemDetailScreenInternal(
    itemId: Long = 0L,
    recruitmentId: Long = 0L,
    navigator: (String) -> Unit = {},
    viewModel: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    var state by remember { mutableStateOf<EstateFetchResponse.DetailedEstateData?>(null) }
    var recruitment by remember { mutableStateOf<RecruitmentDataResponse.RecruitmentDetail?>(null) }
    LaunchedEffect(Unit) {
        viewModel.backend.opened.requestDataById(context, itemId) { response ->
            response.onLeft {
                navigator("error")
            }.onRight {
                state = it
            }
        }
        viewModel.backend.shared.requestRecruitmentData(context, recruitmentId) { response ->
            response.onLeft {
                navigator("error")
            }.onRight {
                recruitment = it.detail
            }
        }
    }
    val snapshot = state
    val snapshotRecruitment = recruitment
    if (snapshot != null && snapshotRecruitment != null) {
        RealtorItemDetail(itemId, recruitmentId, snapshot, snapshotRecruitment,  navigator)
    } else {
        RealtorItemDetailLoading()
    }
}

@Composable
private fun RealtorItemDetail(
    itemId: Long,
    recruitmentId: Long,
    item: EstateFetchResponse.DetailedEstateData,
    recruitmentDetail: RecruitmentDataResponse.RecruitmentDetail,
    navigator: (String) -> Unit
) {
    HorizontalAlignedColumn(
        modifier = Modifier.containerScrollable(),
    ) {
        VerticalSpacer(REGULAR_ELEMENT_PADDING)

        VerticalSpacer(REGULAR_ELEMENT_PADDING * 2)
        Image(
            painter = rememberAsyncImagePainter(
                model = item.images, placeholder = rememberVectorPainter(
                    image = Icons.Outlined.Image
                )
            ),
            contentDescription = null,
            modifier = Modifier
                .padding(10.dp)
                .containerContents()
                .border(1.dp, Color.Black),
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = item.caseId,
                fontSize = 20.sp,
                color = AppColors.DEFAULT_COLOR,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .width(150.dp)
                    .fillMaxWidth()
                    .border(1.dp, AppColors.DEFAULT_COLOR, shape = RoundedCornerShape(3.dp)),
                textAlign = TextAlign.Center
            )
        }
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        EstraderScreen.Component.RealtorItemDetailTable(item, recruitmentDetail)
        Button(modifier = Modifier
            .containerContents()
            .padding(top = 40.dp)
            .padding(horizontal = 30.dp),
            colors = ButtonDefaults.buttonColors(
                AppColors.MAIN_COLOR_BUTTON
            ),
            shape = RoundedCornerShape(10.dp),
            onClick = { navigator("realtorSuggestPrice/${recruitmentId}") })
        {
            Text(text = "입찰 신청")
        }
    }
}

@Composable
private fun RealtorItemDetailLoading() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "불러오는 중...",
            fontSize = 20.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = REGULAR_ELEMENT_PADDING),
            textAlign = TextAlign.Center
        )
    }
}


@Composable
fun EstraderScreen.Companion.RealtorItemDetailScreen(
    itemId: Long, recruitmentId: Long, navigator: (String) -> Unit
) = RealtorItemDetailScreenInternal(itemId, recruitmentId, navigator)

