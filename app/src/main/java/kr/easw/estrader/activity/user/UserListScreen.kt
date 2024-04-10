package kr.easw.estrader.activity.user

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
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
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateListFetchResponse
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.PRICE_FORMAT
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.containerScrollable

@Composable
@Preview
fun UserListScreenInternal(
    navigator: (String) -> Unit = {},
    viewModel: EstraderViewModel = viewModel()
) {

    val context = LocalContext.current
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        isLoading = true
        viewModel.data.requestItemData(context) { result ->
            result.onLeft {
                when (it) {
                    NetworkCommunicationState.NETWORK_FAILURE -> {
                        Toast.makeText(context, "네트워크 오류가 발생했습니다.", Toast.LENGTH_SHORT).show()
                        navigator("network_error")
                    }

                    NetworkCommunicationState.AUTHORIZATION_FAILED -> {
                        Toast.makeText(context, "인증 오류가 발생했습니다.", Toast.LENGTH_SHORT).show()
                        navigator("title")
                        return@onLeft
                    }

                    else -> {
                        Toast.makeText(context, "알 수 없는 오류가 발생했습니다.", Toast.LENGTH_SHORT).show()
                        return@onLeft
                    }
                }

            }
            isLoading = false
        }
    }

    Column {
        UserListScreenHeader()
        UserListScreenContent(viewModel, navigator)
    }
}

@Composable
private fun UserListScreenHeader() {
    Row(
        modifier = Modifier
            .wrapContentHeight()
            .padding(top = REGULAR_ELEMENT_PADDING)
            .background(Color(84, 147, 255))
            .padding(horizontal = 15.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "최근 등록 매물",
            fontSize = 15.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun UserListScreenContent(viewModel: EstraderViewModel, navigator: (String) -> Unit) {
    Column(
        modifier = Modifier.containerScrollable(),
        horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.Top
    ) {
        val cacheSnapshot by viewModel.data.estateData.observeAsState(emptyMap())
        for ((key, item) in cacheSnapshot) {
            UserListScreenItemRow(key, item, navigator)
        }
    }
}

@Composable
private fun UserListScreenItemRow(
    key: Long,
    item: EstateListFetchResponse.SimpleEstateData,
    navigator: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 25.dp)
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable {
                navigator("itemDetail/${key}")
            },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                model = item.photo, placeholder = rememberVectorPainter(
                    image = Icons.Outlined.Image
                )
            ),
            contentDescription = null,
            modifier = Modifier
                .padding(10.dp)
                .size(128.dp)
                .border(1.dp, Color.DarkGray),
        )
        UserListScreenItemRowDescription(item)
    }
}

@Composable
private fun RowScope.UserListScreenItemRowDescription(item: EstateListFetchResponse.SimpleEstateData) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .padding(start = 20.dp)
    ) {
        Text(
            text = item.address,
            fontSize = 15.sp,
            color = Color.Black,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.Start
        )
        Text(
            text = item.court,
            fontSize = 15.sp,
            color = Color.Black,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.Start
        )
        Text(
            text = PRICE_FORMAT.format(item.pricing),
            fontSize = 15.sp,
            color = Color.Black,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.Start
        )
    }
}

@Composable
fun EstraderScreen.Companion.UserListScreen(navigator: (String) -> Unit) =
    UserListScreenInternal(navigator)