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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
    var showExitDialog by remember { mutableStateOf(false) }

    val itemSearchData = model.itemSearchData
    if (itemSearchData == null) {
        Text("데이터 없음", modifier = Modifier.fillMaxSize())
        return
    }

    if (showExitDialog) {
        CustomAlertDialog(
            text = "현재 검색한 물건에 대한 대리 위임은 미구현입니다.",
            onClickConfirm = { showExitDialog = false },
            onClickCancel = { showExitDialog = false }
        )
    }

    Box(
        Modifier
            .background(AppColors.SoftBackground)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Column {
            TopAnchor(
                redirector,
                onMenuToggle = {}
            )
            Spacer(modifier = Modifier.height(16.dp))
            ItemBox(itemSearchData = itemSearchData, model = model)
            Spacer(modifier = Modifier.height(16.dp))
            ItemConfirmButton(redirector) { showExitDialog = true }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ItemBox(itemSearchData: ItemSearchData, model: EstraderViewModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = AppColors.ShadowColor
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            if (!itemSearchData.image.isNullOrEmpty()) {
                val imageUrl = itemSearchData.image
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current).data(imageUrl).crossfade(true)
                        .build(),
                    placeholder = painterResource(R.drawable.ic_add),
                    error = painterResource(R.drawable.ic_add),
                    contentDescription = "Item Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
            
            ItemInfoRow("사건 번호", itemSearchData.caseNumber.ifEmpty { "없음" })
            ItemInfoRow("담당 법원", itemSearchData.caseHandler.ifEmpty { "없음" })
            ItemInfoRow("경매 날짜", itemSearchData.auctionDate.ifEmpty { "없음" })
            ItemInfoRow("최저가", itemSearchData.minimumPrice.ifEmpty { "없음" }, isHighlighted = true)
            ItemInfoRow("감정가", itemSearchData.appraisalValue.ifEmpty { "없음" })
            ItemInfoRow("물건 종류", itemSearchData.propertyType.ifEmpty { "없음" })
            if (itemSearchData.propertyNote.isNotEmpty()) {
                ItemInfoRow("비고", itemSearchData.propertyNote)
            }
        }
    }
    
    Spacer(modifier = Modifier.height(12.dp))
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.ArrowRed.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "⚠️ 상세 정보는 의뢰인이 직접 확인하셔야 합니다.",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppColors.ArrowRed
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "매물 정보는 대한민국법원 경매 정보를 기반으로 제공됩니다. 정보 오류로 인한 손해에 대해 회사는 어떠한 책임을 지지 않습니다.",
                fontSize = 11.sp,
                color = AppColors.ArrowRed.copy(alpha = 0.8f),
                lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun ItemInfoRow(label: String, value: String, isHighlighted: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = AppColors.TextSecondary,
            modifier = Modifier.weight(0.35f)
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
            color = if (isHighlighted) AppColors.AccentBlue else AppColors.TextPrimary,
            modifier = Modifier.weight(0.65f)
        )
    }
}

@Composable
fun ItemConfirmButton(
    redirector: (String) -> Unit = {},
    showExitDialog: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
    ) {
        Button(
            onClick = showExitDialog,
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.TextSecondary
            ),
            modifier = Modifier
                .height(52.dp)
                .weight(1f)
                .padding(end = 6.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "취소",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppColors.WHITE
            )
        }
        Button(
            onClick = {
                redirector("suggestPrice")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.AccentBlue
            ),
            modifier = Modifier
                .height(52.dp)
                .weight(1f)
                .padding(start = 6.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "대리신청하기",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppColors.WHITE
            )
        }
    }
}


