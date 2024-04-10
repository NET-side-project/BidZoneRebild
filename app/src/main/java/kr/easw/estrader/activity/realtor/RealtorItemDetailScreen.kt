package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import arrow.core.Either
import arrow.core.getOrElse
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.common.requests.EstateListFetchResponse
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel


private val PADDING_ELEMENTS = 20.dp


@Composable
fun RealtorItemDetailScreenInternal(
    itemId: Long = 0L, navigator: (String) -> Unit = {}, viewModel: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    var state by remember {
        mutableStateOf<Either<NetworkCommunicationState, EstateFetchResponse.DetailedEstateData>?>(
            null
        )
    }
    LaunchedEffect(Unit) {
        viewModel.data.requestDataById(context, itemId) {
            println("ItemDetailScreenInternal: $it")
            state = it
        }
    }
    if (state != null) {
        val data = state!!.getOrElse {
            navigator("error")
            return
        }
        val columnModifier = Modifier
            .verticalScroll(rememberScrollState())
            .wrapContentHeight()
            .fillMaxWidth()
            .padding(20.dp)
        Column(
            modifier = columnModifier, horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "BIDGAZA",
                fontSize = 20.sp,
                color = Color.Blue,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = PADDING_ELEMENTS)
                    .padding(start = 20.dp),
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.padding(top = PADDING_ELEMENTS * 2))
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
            Spacer(modifier = Modifier.padding(top = PADDING_ELEMENTS))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = data.caseId,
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
            Spacer(modifier = Modifier.padding(top = PADDING_ELEMENTS))
            RealtorItemDetailTable(data)
            Button(
                onClick = { navigator("realtorSuggestPrice/$itemId") },
                modifier = Modifier
                    .padding(vertical = PADDING_ELEMENTS)
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Text(text = "입찰 신청")
            }
        }
    } else {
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
                    .padding(top = PADDING_ELEMENTS),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun RealtorItemDetailTable(item: EstateFetchResponse.DetailedEstateData) {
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
                .padding(top = PADDING_ELEMENTS),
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
            Row(modifier = Modifier.padding(top = PADDING_ELEMENTS)) {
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
fun EstraderScreen.Companion.RealtorItemDetailScreen(itemId: Long, navigator: (String) -> Unit) =
    RealtorItemDetailScreenInternal(itemId, navigator)

