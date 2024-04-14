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
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText
import kr.easw.estrader.util.containerScrollable

@Composable
@Preview
fun UserListScreenInternal(
    navigator: UserScreenNavigator = { _, _ -> }, viewModel: EstraderViewModel = viewModel()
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
                        navigator("network_error", true)
                    }

                    NetworkCommunicationState.AUTHORIZATION_FAILED -> {
                        Toast.makeText(context, "인증 오류가 발생했습니다.", Toast.LENGTH_SHORT).show()
                        navigator("title", true)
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
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        UserListScreenHeader()
        UserListScreenContent(viewModel, navigator)
    }
}

@Composable
private fun UserListScreenHeader() {
    Column(
        modifier = Modifier
            .wrapContentHeight()
            .background(Color(84, 147, 255))
            .padding(horizontal = 15.dp, vertical = 10.dp)
    ) {
        WrappedText(
            Modifier.fillMaxWidth(),
            "최근 등록 매물",
            15.sp,
            Color.White,
            FontWeight.Bold,
            TextAlign.Center
        )
    }
}

@Composable
private fun UserListScreenContent(viewModel: EstraderViewModel, navigator: UserScreenNavigator) {
    Column(
        modifier = Modifier.containerScrollable(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        val cacheSnapshot by viewModel.data.estateData.observeAsState(emptyMap())
        for ((key, item) in cacheSnapshot) {
            UserListScreenItemRow(key, item, navigator)
        }
    }
}

@Composable
private fun UserListScreenItemRow(
    key: Long, item: EstateListFetchResponse.SimpleEstateData, navigator: UserScreenNavigator
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 25.dp)
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable {
                navigator("itemDetail/${key}", true)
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
        WrappedText(item.address, 15.sp, weight = FontWeight.Light)
        WrappedText(item.court, 15.sp, weight = FontWeight.Light)
        WrappedText(PRICE_FORMAT.format(item.pricing), 15.sp, weight = FontWeight.Light)
    }
}

@Composable
fun EstraderScreen.Companion.UserListScreen(navigator: UserScreenNavigator) =
    UserListScreenInternal(navigator)