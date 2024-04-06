package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel

private val PADDING_ELEMENTS = 20.dp

@Composable
@Preview
fun UserListScreenInternal(
    navigator: (String) -> Unit = {},
    viewModel: EstraderViewModel = viewModel()
) {

    val columnModifier = Modifier
        .wrapContentHeight()
        .fillMaxWidth()
        .padding(20.dp)
    Column() {
        Text(
            text = "BIDGAZA",
            fontSize = 20.sp,
            color = AppColors.colorMain,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = PADDING_ELEMENTS)
                .padding(start = 20.dp),
            textAlign = TextAlign.Start
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = PADDING_ELEMENTS)
                .background(Color(84, 147, 255))
                .padding(horizontal = 15.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "물건 사진",
                fontSize = 15.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                textAlign = TextAlign.Start
            )
            Text(
                text = "물건 정보",
                fontSize = 15.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                textAlign = TextAlign.Start
            )

            Text(
                text = "입찰 기간",
                fontSize = 15.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(horizontal = 20.dp),
                textAlign = TextAlign.Start
            )
        }

        Column(
            modifier =
            columnModifier
                .fillMaxWidth()
                .wrapContentHeight()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.Top
        ) {
            val cacheSnapshot = viewModel.cache
            for (target in cacheSnapshot.getItemKeys()) {
                val item = cacheSnapshot.getItem(target)!!
                Row(
                    modifier = Modifier
                        .padding(horizontal = 25.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .clickable {
                            navigator("itemDetail/${target}")
                        },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = item.imageUrl, placeholder = rememberVectorPainter(
                                image = Icons.Outlined.Image
                            )
                        ),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(128.dp),
                    )
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        Text(
                            text = item.itemTitle,
                            fontSize = 15.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = item.description,
                            fontSize = 15.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Light,
                            textAlign = TextAlign.Start
                        )
                    }

                }
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.UserListScreen(navigator: (String) -> Unit) =
    UserListScreenInternal(navigator)