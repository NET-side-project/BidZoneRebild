package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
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
import kr.easw.estrader.util.HorizontalAlignedColumn
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText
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
    HorizontalAlignedColumn(
        modifier = Modifier.containerScrollable(),
    ) {
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        WrappedText(
            Modifier
                .fillMaxWidth()
                .padding(start = 20.dp), "BIDGAZA", 20.sp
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
                .containerContents()
                .border(1.dp, Color.Black),
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        WrappedText(
            Modifier
                .widthIn(150.dp)
                .fillMaxWidth()
                .border(1.dp, AppColors.DEFAULT_COLOR, RoundedCornerShape(3.dp)),
            item.caseId,
            20.sp,
            AppColors.DEFAULT_COLOR,
            FontWeight.Bold
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        EstraderScreen.Component.RealtorItemDetailTable(item)
        Button(
            onClick = { navigator("realtorSuggestPrice/${recruitmentId}") },
            modifier = Modifier
                .padding(vertical = REGULAR_ELEMENT_PADDING)
                .containerContents()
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
    itemId: Long, recruitmentId: Long, navigator: (String) -> Unit
) = RealtorItemDetailScreenInternal(itemId, recruitmentId, navigator)

