package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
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
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.VerticalSpacer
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
    LaunchedEffect(Unit) {
        viewModel.data.requestDataById(context, itemId) { response ->
            response.onLeft {
                navigator("error")
            }.onRight {
                state = it
            }
        }
    }
    val snapshot = state
    if (snapshot != null) {
        RealtorItemDetail(itemId, recruitmentId, snapshot, navigator)
    } else {
        RealtorItemDetailLoading()
    }
}

@Composable
private fun RealtorItemDetail(
    itemId: Long,
    recruitmentId: Long,
    item: EstateFetchResponse.DetailedEstateData,
    navigator: (String) -> Unit
) {
    Column(
        modifier = Modifier.containerScrollable(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "BIDGAZA",
            fontSize = 20.sp,
            color = Color.Blue,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = REGULAR_ELEMENT_PADDING)
                .padding(start = 20.dp),
            textAlign = TextAlign.Start
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 2)
        Image(
            painter = rememberAsyncImagePainter(
                model = "about:blank", placeholder = rememberVectorPainter(
                    image = Icons.Outlined.Image
                )
            ),
            contentDescription = null,
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth()
                .wrapContentHeight()
                .border(1.dp, Color.Black),
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = item.caseId,
                fontSize = 20.sp,
                color = AppColors.defaultColor,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .width(150.dp)
                    .fillMaxWidth()
                    .border(1.dp, AppColors.defaultColor, shape = RoundedCornerShape(3.dp)),
                textAlign = TextAlign.Center
            )
        }
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        EstraderScreen.Component.RealtorItemDetailTable(item)
        Button(
            onClick = { navigator("realtorSuggestPrice/${recruitmentId}") },
            modifier = Modifier
                .padding(vertical = REGULAR_ELEMENT_PADDING)
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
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
    itemId: Long,
    recruitmentId: Long,
    navigator: (String) -> Unit
) =
    RealtorItemDetailScreenInternal(itemId, recruitmentId, navigator)

