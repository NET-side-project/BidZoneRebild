package kr.easw.bidzone.activity.newui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kr.easw.bidzone.R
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

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.WHITE),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())

        ) {
            if (!itemSearchData.image.isNullOrEmpty()) {
                val imageUrl = itemSearchData.image
                imageUrl?.let {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current).data(it).crossfade(true)
                            .build(),
                        placeholder = painterResource(R.drawable.ic_add), //로딩, 오류 이미지 추후 추가
                        error = painterResource(R.drawable.ic_add),
                        contentDescription = "Item Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
        Text(
            text = "사건 번호: ${itemSearchData.caseNumber.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)

        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "담당 법원: ${itemSearchData.caseHandler.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "경매 날짜: ${itemSearchData.auctionDate.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "최저가: ${itemSearchData.minimumPrice.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "감정가: ${itemSearchData.appraisalValue.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "물건 종류: ${itemSearchData.propertyType.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "비고: ${itemSearchData.propertyNote.ifEmpty { "없음" }}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))

    }
}