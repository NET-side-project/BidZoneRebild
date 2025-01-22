package kr.easw.bidgaza.activity.newui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kr.easw.bidgaza.R
import kr.easw.bidgaza.activity.component.CustomAlertDialog
import kr.easw.bidgaza.activity.newui.anchors.TopAnchor
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.ItemSearchData
import kr.easw.bidgaza.data.model.EstraderViewModel

@Composable
@Preview
fun ItemConfirmScreen(redirector: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
//    var isMenuVisible by remember { mutableStateOf(false) }

    // State to control whether the confirmation dialog is shown.
    var showExitDialog by remember { mutableStateOf(false) }

    val itemSearchData = model.itemSearchData
    if (itemSearchData == null) {
        Text("데이터 없음", modifier = Modifier.fillMaxSize())
        return
    }

    // Show an AlertDialog if the user pressed the back button.
    if (showExitDialog) {
        CustomAlertDialog(
            text = "현재 검색한 물건에 대한 대리 위임은 미구현입니다.",
            onClickConfirm = { showExitDialog = false },
            onClickCancel = { showExitDialog = false }
        )
    }

    Box(
        Modifier
            .background(AppColors.WHITE)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Column {
            TopAnchor(
                redirector,
//                isMenuVisible,
                onMenuToggle = {
//                    isMenuVisible = !isMenuVisible
                }
            )
            ItemBox(itemSearchData = itemSearchData, model = model)
            ItemConfirmButton(redirector) { showExitDialog = true }
        }
    }
}

@Composable
fun ItemBox(itemSearchData: ItemSearchData, model: EstraderViewModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.WHITE),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(top = 16.dp)
                .padding(horizontal = 16.dp)
        ) {
            if (!itemSearchData.image.isNullOrEmpty()) {
                val imageUrl = itemSearchData.image
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current).data(imageUrl).crossfade(true)
                        .build(),
                    placeholder = painterResource(R.drawable.ic_add), //로딩, 오류 이미지 추후 추가
                    error = painterResource(R.drawable.ic_add),
                    contentDescription = "Item Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
        Text(
            text = "사건 번호: ${itemSearchData.caseNumber.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)

        )
        Text(
            text = "담당 법원: ${itemSearchData.caseHandler.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        Text(
            text = "경매 날짜: ${itemSearchData.auctionDate.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        Text(
            text = "최저가: ${itemSearchData.minimumPrice.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        Text(
            text = "감정가: ${itemSearchData.appraisalValue.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        Text(
            text = "물건 종류: ${itemSearchData.propertyType.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        Text(
            text = "비고: ${itemSearchData.propertyNote.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))

    }
    Text(
        text = "상세 정보는 의뢰인이 직접 확인하셔야 합니다.",
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp), color = AppColors.ArrowRed
    )
    Text(
        text = "매물 정보는 대한민국법원 법원 경매 정보를 기반으로 하여 제공됩니다.\n 정보 오류로 인한 손해에 대해 회사는 어떠한 책임을 지지 않습니다.",
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp), color = AppColors.ArrowRed
    )

}
@Composable
fun ItemConfirmButton(
    redirector: (String) -> Unit = {},
    showExitDialog: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(50.dp),
    ) {
        Button(
            onClick = showExitDialog,
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.ArrowRed
            ),
            modifier = Modifier
                .height(50.dp)
                .weight(1f)
                .padding(end = 8.dp),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("취소하기", fontSize = 16.sp)
        }
        Button(
            onClick = {
                redirector("suggestPrice")

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.SECONDARY_MAIN_COLOR,
                disabledContainerColor = Color.Gray
            ),
            modifier = Modifier
                .height(50.dp)
                .weight(1f)
                .padding(start = 8.dp),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("대리신청하기", fontSize = 16.sp)
        }
    }
}


