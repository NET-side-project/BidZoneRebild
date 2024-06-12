package kr.easw.estrader.activity.newui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.coerceAtMost
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.naver.maps.geometry.LatLng
import com.naver.maps.map.CameraPosition
import com.naver.maps.map.compose.CameraPositionState
import com.naver.maps.map.compose.ExperimentalNaverMapApi
import com.naver.maps.map.compose.MapProperties
import com.naver.maps.map.compose.MapType
import com.naver.maps.map.compose.MapUiSettings
import com.naver.maps.map.compose.NaverMap
import kr.easw.estrader.common.requests.EstateFetchResponse
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.HorizontalSpacer
import kr.easw.estrader.util.PRICE_FORMAT
import kr.easw.estrader.util.VerticalSpacer

@OptIn(ExperimentalNaverMapApi::class)
@Composable
fun NewMapScreen(redirector: (String) -> Unit, id: Long, model: EstraderViewModel = viewModel()) {
    val context = LocalContext.current
    var data by remember {
        mutableStateOf<EstateFetchResponse.DetailedEstateData?>(null)
    }
    Box(modifier = Modifier.fillMaxSize()) {
        NaverMap(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.TopCenter),
            properties = MapProperties(
                MapType.Basic,
            ),
            cameraPositionState = remember {
                CameraPositionState(
                    position = CameraPosition(
                        LatLng(36.6300312, 127.455085), 15.0
                    )
                )
            },
            uiSettings = MapUiSettings(
                isLocationButtonEnabled = false
            )
        )

        MapTopAnchor(redirector)

        val maxHeight = 400.dp

        var height by remember {
            mutableStateOf(400.dp)
        }

        if (data != null && height > 0.dp) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .height(height)
                    .clip(RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp))
                    .align(Alignment.BottomCenter)
                    .shadow(3.dp)
                    .background(Color.Transparent)
                    .padding(top = 15.dp)
                    .clickable(remember { MutableInteractionSource() }, null) {}
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.background(
                        Color.White
                    )
                ) {
                    VerticalSpacer(10.dp)
                    Column(
                        Modifier
                            .width(30.dp)
                            .height(7.dp)
                            .clip(RoundedCornerShape(25.dp))
                            .background(Color.Gray)
                            .draggable(
                                orientation = Orientation.Vertical,
                                state = rememberDraggableState {
                                    height = (height - it.dp / 3).coerceAtMost(maxHeight)
                                })
                    ) {}
                    VerticalSpacer(10.dp)
                    Box(Modifier.fillMaxWidth()) {
                        Text(
                            text = data!!.address,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .padding(end = 60.dp)
                                .align(Alignment.CenterStart),
                            fontSize = 26.sp
                        )
                        IconButton(
                            onClick = { /*TODO*/ },
                            modifier = Modifier.align(Alignment.CenterEnd)
                        ) {
                            Icon(
                                painter = rememberVectorPainter(image = Icons.Filled.Favorite),
                                contentDescription = "",
                                tint = Color.Red,
                                modifier = Modifier.size(45.dp)
                            )
                        }
                    }
                }
                VerticalSpacer(10.dp)
                Row(
                    Modifier
                        .fillMaxWidth()
                        .background(Color.White), horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "가격")
                    Text(text = PRICE_FORMAT.format(data!!.pricing))
                }
            }
        }
    }
    LaunchedEffect(key1 = Unit) {
        if (id != -1L) {
            model.backend.opened.requestDataById(context, id) {
                it.onRight { map ->
                    data = map
                }
            }
        }
    }

}

@Composable
private fun BoxScope.MapTopAnchor(redirector: (String) -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .align(Alignment.TopStart)
            .padding(top = 15.dp)
            .padding(horizontal = 10.dp)
    ) {
        IconButton(
            onClick = { redirector("main") },
            modifier = Modifier
                .clip(RoundedCornerShape(5.dp))
                .size(50.dp)
                .background(Color.White)
                .border(1.dp, Color.Black, RoundedCornerShape(5.dp))
        ) {
            Icon(
                painter = rememberVectorPainter(image = Icons.Default.ArrowBackIosNew),
                contentDescription = "",
                tint = Color.Black
            )
        }
        HorizontalSpacer(10.dp)
        SearchScreen()
    }
}

@Composable
private fun SearchScreen() {
    var searchText by remember {
        mutableStateOf("")
    }
    Column {
        Box(Modifier.fillMaxWidth()) {
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .padding(end = 60.dp)
                    .border(1.dp, Color.Black),
                singleLine = true,
                placeholder = {
                    Text(
                        "경기도 성남시 분당구 미지로 113-4",
                        fontSize = 12.sp,
                        lineHeight = 12.sp,
                        color = Color.Gray
                    )
                },

                leadingIcon = {
                    Icon(Icons.Default.Search, "Search")
                },
                textStyle = TextStyle.Default.copy(fontSize = 12.sp, lineHeight = 12.sp)
            )
            IconButton(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(5.dp))
                    .size(50.dp)
                    .background(Color(36, 36, 36))
            ) {
                Icon(Icons.Default.ArrowForward, "Cart", tint = Color.White)
            }

        }
        VerticalSpacer(20.dp)
    }
}