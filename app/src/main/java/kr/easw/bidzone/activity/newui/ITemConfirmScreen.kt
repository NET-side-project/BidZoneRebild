package kr.easw.bidzone.activity.newui

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.ItemSearchData
import kr.easw.bidzone.data.model.EstraderViewModel

@Composable
@Preview
fun ItemConfirmScreen(redirector: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    val itemSearchData = model.itemSearchData

    if (itemSearchData == null) {
        Text("데이터 없음", modifier = Modifier.fillMaxSize())
        return
    }

    Box(
        Modifier
            .background(AppColors.WHITE)
            .fillMaxSize()
    ) {
        ItemBox(itemSearchData = itemSearchData, model = model)
    }
}

@Composable
fun ItemBox(itemSearchData: ItemSearchData, model: EstraderViewModel) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("사건 번호: ${itemSearchData.caseNumber.ifEmpty { "없음" }}")
        Text("담당 법원: ${itemSearchData.caseHandler.ifEmpty { "없음" }}")
        Text("경매 날짜: ${itemSearchData.auctionDate.ifEmpty { "없음" }}")
        Text("최저가: ${itemSearchData.minimumPrice.ifEmpty { "없음" }}")
        Text("감정가: ${itemSearchData.appraisalValue.ifEmpty { "없음" }}")
        Text("물건 종류: ${itemSearchData.propertyType.ifEmpty { "없음" }}")
        Text("비고: ${itemSearchData.propertyNote.ifEmpty { "없음" }}")

        if (itemSearchData.images.isNotEmpty()) {
            itemSearchData.images.forEach { imageUrl ->
                Image(
                    painter = rememberAsyncImagePainter(model = imageUrl),
                    contentDescription = "Item Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }
        }
    }
}
