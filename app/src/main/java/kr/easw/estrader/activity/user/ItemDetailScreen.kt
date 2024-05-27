package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import arrow.core.Either
import arrow.core.getOrElse
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText
import java.net.URLEncoder

@Preview
@Composable
fun ItemDetailScreenInternal(
    itemId: Long = 0L,
    navigator: UserScreenNavigator = { _, _ -> },
    viewModel: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    var state by remember {
        mutableStateOf<Either<NetworkCommunicationState, EstateFetchResponse.DetailedEstateData>?>(
            null
        )
    }
    if (state != null) {
        val data = state!!.getOrElse {
            navigator("error", true)
            return
        }
        val columnModifier = Modifier
            .verticalScroll(rememberScrollState())
            .wrapContentHeight()
            .fillMaxWidth()
        Column(
            modifier = columnModifier, horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING * 2))
            Image(
                painter = rememberAsyncImagePainter(
                    model = data.images[0], placeholder = rememberVectorPainter(
                        image = Icons.Outlined.Image
                    )
                ),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            )
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Row(
                    modifier = Modifier.border(1.dp, AppColors.DEFAULT_COLOR, shape = RoundedCornerShape(3.dp)),
                ) {
                    Text(
                        text = data.caseId,
                        fontSize = 20.sp,
                        color = AppColors.DEFAULT_COLOR,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 15.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            ItemDetailTable(data, navigator)
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Text(
                text = "관련 이미지",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .align(Alignment.Start)
            )
            // images
            for (image in data.images) {
                Image(
                    painter = rememberAsyncImagePainter(
                        model = image, placeholder = rememberVectorPainter(
                            image = Icons.Outlined.Image
                        )
                    ),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .clip(RoundedCornerShape(5.dp)),
                )
            }
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Divider(color = AppColors.LINE_COLOR, thickness = 10.dp)
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Text(
                text = "해당 경매에 관심이 있으신가요?",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .align(Alignment.Start)
            )
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "취소하기",
                    color = Color.Gray,
                    fontSize = 20.sp,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline
                    ),
                    modifier = Modifier
                        .clickable { navigator("list", true) }
                        .wrapContentWidth()
                        .wrapContentHeight()
                        .padding(10.dp)
                )

                Button(
                    onClick = { navigator("suggestPrice/${itemId}", true) },
                    modifier = Modifier
                        .wrapContentWidth()
                        .wrapContentHeight()
                        .padding(10.dp),
                    colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "대리 위임 요청하기",
                        fontSize = 10.sp
                    )
                }
            }
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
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
                    .padding(top = REGULAR_ELEMENT_PADDING),
                textAlign = TextAlign.Center
            )
        }
    }
    LaunchedEffect(Unit) {
        viewModel.data.requestDataById(context, itemId) {
            println("ItemDetailScreenInternal: $it")
            state = it
        }
    }
}
@Composable
fun ItemDetailTable(item: EstateFetchResponse.DetailedEstateData, navigator: UserScreenNavigator) {
    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
    ) {
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        WrappedText("매물 정보", 20.sp, weight = FontWeight.Bold)
        val metadata = constructMetadataFrom(item)
        for ((key, value) in metadata) {
            Row(Modifier.padding(top = REGULAR_ELEMENT_PADDING)) {
                WrappedText(
                    Modifier
                        .wrapContentHeight()
                        .widthIn(150.dp),
                    key,
                    15.sp,
                    weight = FontWeight.Bold
                )
                WrappedText(value, 15.sp, weight = FontWeight.Light)
            }
            if (key == "매각 기일") {
                Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
                Divider(color = AppColors.LINE_COLOR, thickness = 1.dp)
            }
        }
        Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
        Text(
            text = "매물 보러가기",
            color = Color.Blue,
            modifier = Modifier.clickable { siteurl(item, navigator) }
        )
    }
}

private fun constructMetadataFrom(item: EstateFetchResponse.DetailedEstateData): Map<String, String> {
    return mapOf(
        "위치" to item.address,
        "종류" to "Type",
        "최저입찰가" to item.pricing.toString(),
        "사건 번호" to item.caseId,
        "관할 법원" to item.court,
        "매각 기일" to "date sold",
        "비고" to item.description,
        "상세 정보" to "눌러서 자세히 보기"
    )
}
//url 맞게끔 수정해야댐
fun modifyUrl(jiwonNm: String, caseNumber: String): String {
    val encodedJiwonNm = URLEncoder.encode(jiwonNm, "EUC-KR")

    val caseYear = caseNumber.substring(0, 4)
    val caseSer = caseNumber.substring(4)  // 사건번호 형식에 맞춰 인덱스 수정

    return "https://www.courtauction.go.kr/RetrieveRealEstMulDetailInfo.laf?" +
            "jiwonNm=$encodedJiwonNm&saYear=$caseYear&saSer=$caseSer" +
            "&_CUR_SRNID=PNO102014&_CUR_CMD=InitMulSrch.laf&_SRCH_SRNID=PNO102014&_NEXT_CMD=RetrieveRealEstMulDetailInfo.laf"
}

private fun siteurl(item: EstateFetchResponse.DetailedEstateData, navigator: UserScreenNavigator) {
    val jiwonNmValue = item.court
    val textViewText = item.caseId

    val newUrl = modifyUrl(jiwonNmValue, textViewText)
    navigator("webview?url=$newUrl", true)
}

@Composable
fun EstraderScreen.Companion.ItemDetailScreen(itemId: Long, navigator: UserScreenNavigator) =
    ItemDetailScreenInternal(itemId, navigator)
