package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.ItemData
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.bottomBorder

private val PADDING_ELEMENTS = 20.dp

@Composable
fun ItemDetailScreenInternal(
    itemId: String,
    navigator: (String) -> Unit = {},
    viewModel: EstraderViewModel = viewModel()
) {
    val item = viewModel.cache.getItem(itemId)
    if (item != null) {
        val columnModifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .padding(20.dp)
        Column {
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
                    model = item.imageUrl, placeholder = rememberVectorPainter(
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
            Text(
                text = item.itemTitle,
                fontSize = 20.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
                    .border(1.dp, Color.Black, shape = RoundedCornerShape(3.dp)),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.padding(top = PADDING_ELEMENTS))
            ItemDetailTable(item = item)
            Button(onClick = { navigator("suggestPrice/${itemId}") }, modifier = Modifier.padding(vertical = PADDING_ELEMENTS).fillMaxWidth().wrapContentHeight()) {
                Text(text = "입찰 신청")
            }
        }
    } else {
        navigator("error")
    }
}

@Composable
fun ItemDetailTable(item: ItemData) {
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
        for ((key, value) in item.metadata) {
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
                    modifier = Modifier
                        .wrapContentSize(),
                    textAlign = TextAlign.Start
                )
            }
        }

    }
}

@Composable
fun EstraderScreen.Companion.ItemDetailScreen(itemId: String, navigator: (String) -> Unit) =
    ItemDetailScreenInternal(itemId, navigator)