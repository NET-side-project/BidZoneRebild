package kr.easw.bidgaza.activity.newui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AlignVerticalCenter
import androidx.compose.material.icons.outlined.Compare
import androidx.compose.material.icons.outlined.CurtainsClosed
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceAtMost
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.naver.maps.geometry.LatLng
import com.naver.maps.map.CameraPosition
import com.naver.maps.map.compose.CameraPositionState
import com.naver.maps.map.compose.ExperimentalNaverMapApi
import com.naver.maps.map.compose.MapEffect
import com.naver.maps.map.compose.MapProperties
import com.naver.maps.map.compose.MapType
import com.naver.maps.map.compose.MapUiSettings
import com.naver.maps.map.compose.NaverMap
import com.naver.maps.map.overlay.Marker
import kr.easw.bidgaza.activity.newui.overlay.LoginOverlay
import kr.easw.bidgaza.activity.newui.overlay.RequestItemRecruitmentConfirmOverlay
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.AlignedColumn
import kr.easw.bidgaza.util.HorizontalSpacer
import kr.easw.bidgaza.util.PRICE_FORMAT
import kr.easw.bidgaza.util.VerticalSpacer
import kr.easw.bidgaza.R
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.requests.EstateDetail

import kotlin.math.ceil

@OptIn(ExperimentalNaverMapApi::class)
@Composable
fun NewMapScreen(redirector: (String) -> Unit, id: Long, model: EstraderViewModel = viewModel()) {
    val context = LocalContext.current
    var data by remember {
        mutableStateOf<EstateDetail?>(null)
    }
    var cameraPosition by remember {
        mutableStateOf(CameraPositionState(CameraPosition(LatLng(36.6300312, 127.455085), 15.0)))
    }
    val displayMode = remember {
        mutableIntStateOf(0)
    }

    val overlayUpdater: (Int) -> Unit = {
        displayMode.intValue = it
    }

    var marker by remember {
        mutableStateOf<Marker?>(null)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        NaverMap(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.TopCenter),
            properties = MapProperties(
                MapType.Basic,
            ),
            cameraPositionState = cameraPosition,
            uiSettings = MapUiSettings(
                isLocationButtonEnabled = false,
            )
        ) {
            MapEffect(marker) {
                if (marker != null) {
                    marker!!.map = it
                }
            }

        }

        MapTopAnchor(redirector)
        if (id != -1L) {
            ItemDrawer(data, model, overlayUpdater)
            LaunchedEffect(key1 = Unit) {
                model.backend.opened.requestDataById(context, id) {
                    it.onRight { map ->
                        data = map
                        cameraPosition = CameraPositionState(
                            CameraPosition(
                                LatLng(map.summary.coordinateX, map.summary.coordinateY), 18.0
                            )
                        )
                        marker = Marker().apply {
                            position = LatLng(map.summary.coordinateX, map.summary.coordinateY)
                        }
                    }
                }
            }
        }
    }

    // Overlay
    when (displayMode.intValue) {
        1 -> {
            RequestItemRecruitmentConfirmOverlay(
                context = context, visible = true, data = data!!, itemId = id, redirector = redirector
            ) { displayMode.intValue = 0 }
        }

        2 -> {
            LoginOverlay(
                visible = true,
                model = model,
                loginAction = { displayMode.intValue = 1 }) {
                displayMode.intValue = 0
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
            onClick = { redirector("back") },
            modifier = Modifier
                .clip(RoundedCornerShape(5.dp))
                .size(50.dp)
                .background(AppColors.WHITE)
                .border(1.dp, AppColors.Gray300, RoundedCornerShape(5.dp))
        ) {
            Icon(
                painter = rememberVectorPainter(image = Icons.Default.ArrowBackIosNew),
                contentDescription = "",
                tint = AppColors.BLACK
            )
        }
//        HorizontalSpacer(10.dp)
//        SearchScreen()
    }
}

@Composable
private fun BoxScope.ItemDrawer(
    data: EstateDetail?,
    model: EstraderViewModel,
    overlayUpdater: (Int) -> Unit
) {

    val maxHeight = 400.dp

    val height = remember {
        mutableStateOf(300.dp)
    }

    if (height.value > 0.dp) {
        val scrollState = rememberLazyListState()
        LazyColumn(
            Modifier
                .fillMaxWidth()
                .height(height.value)
                .clip(RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp))
                .align(Alignment.BottomCenter)
                .border(
                    1.dp, AppColors.Gray300, RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp)
                )
                .shadow(20.dp, shape = RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp))
                .background(AppColors.WHITE)
                .padding(top = 15.dp)
                .clickable(remember { MutableInteractionSource() }, null) {},
            state = scrollState,
        ) {
            item {
                if (data != null) {
                    MapItemInfoDrawer(
                        height = height,
                        maxHeight = maxHeight,
                        model = model,
                        data = data,
                        overlayUpdater = overlayUpdater
                    )
                } else {
                    MapInfoLoadingDrawer()
                }
            }
        }
    }
}

@Composable
private fun MapInfoLoadingDrawer() {
    AlignedColumn(Modifier.fillMaxSize()) {
        Text("데이터를 불러오는 중..", fontWeight = FontWeight.ExtraBold)
    }
}


@Composable
private fun MapItemInfoDrawer(
    data: EstateDetail,
    model: EstraderViewModel,
    height: MutableState<Dp>,
    maxHeight: Dp,
    overlayUpdater: (Int) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier
            .background(
                AppColors.WHITE
            )
            .padding(horizontal = 40.dp)
    ) {
        VerticalSpacer(10.dp)
        DraggableButton(height = height, maxHeight = maxHeight)
        VerticalSpacer(10.dp)
        ItemInfoTitle(data, model, overlayUpdater)
        VerticalSpacer(10.dp)
        Row(
            Modifier.fillMaxWidth()
        ) {
            Text(text = "44km")
            Text(text = " | 아파트", color =AppColors.Gray500)
        }
        VerticalSpacer(20.dp)
        HorizontalDivider()
        VerticalSpacer(20.dp)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = rememberVectorPainter(image = Icons.Outlined.AlignVerticalCenter),
                contentDescription = "",
                tint = AppColors.Gray300
            )
            HorizontalSpacer(10.dp)
            Column {
                Text(text = "감정가", fontWeight = FontWeight.Bold)
                Text(text = PRICE_FORMAT.format(data.summary.appraisalValue))
                Text(text = convertNumberToKorean(data.summary.appraisalValue), color =AppColors.Gray500)
            }
        }
        VerticalSpacer(20.dp)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = rememberVectorPainter(image = Icons.Outlined.LocationOn),
                contentDescription = "",
                tint = AppColors.Gray300
            )
            HorizontalSpacer(10.dp)
            Column {
                Text(text = "주소", fontWeight = FontWeight.Bold)
                Text(text = data.summary.address)
            }
        }
        VerticalSpacer(20.dp)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = rememberVectorPainter(image = Icons.Outlined.CurtainsClosed),
                contentDescription = "",
                tint = AppColors.Gray300
            )
            HorizontalSpacer(10.dp)
            Column {
                Text(text = "관할 법원", fontWeight = FontWeight.Bold)
                Text(text = data.summary.court)
            }
        }

        VerticalSpacer(20.dp)
        HorizontalDivider()
        VerticalSpacer(20.dp)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = rememberVectorPainter(image = Icons.Outlined.Compare),
                contentDescription = "",
                tint = AppColors.Gray300
            )
            HorizontalSpacer(10.dp)
            Text(text = "매물 사진", fontWeight = FontWeight.Bold)
        }
        VerticalSpacer(10.dp)

        Column(
            Modifier
                .height(ceil(data.summary.photos.size / 3.0).toFloat() * 100.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(5.dp))
        ) {
            LazyVerticalGrid(columns = GridCells.Fixed(3)) {
                items(data.summary.photos.size) {
                    Box(
                        Modifier
                            .size(100.dp)
                            .padding(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .border(1.dp,AppColors.Gray500),
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(
                                data.summary.photos[it],
                                placeholder = painterResource(id = R.drawable.background_temp),
                                error = painterResource(id = R.drawable.background_temp)
                            ),
                            contentDescription = "Image",
                            modifier = Modifier.border(1.dp, AppColors.Gray300),
                            contentScale = ContentScale.FillBounds
                        )
                    }
                    HorizontalSpacer(5.dp)
                }
            }
        }
        VerticalSpacer(20.dp)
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
                    unfocusedContainerColor = AppColors.WHITE,
                    focusedContainerColor = AppColors.WHITE,
                    disabledContainerColor = AppColors.WHITE,
                    unfocusedIndicatorColor = AppColors.Transparent,
                    focusedIndicatorColor = AppColors.Transparent,
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .padding(end = 60.dp)
                    .border(1.dp, AppColors.Gray300),
                singleLine = true,
                placeholder = {
                    Text(
                        "경기도 성남시 분당구 미지로 113-4",
                        fontSize = 12.sp,
                        lineHeight = 12.sp,
                        color =AppColors.Gray500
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
                Icon(Icons.Default.ArrowForward, "Cart", tint = AppColors.WHITE)
            }

        }
        VerticalSpacer(20.dp)
    }
}

@Composable
private fun DraggableButton(height: MutableState<Dp>, maxHeight: Dp) {
    Column(
        Modifier
            .width(30.dp)
            .height(7.dp)
            .clip(RoundedCornerShape(25.dp))
            .background(Color.Gray)
            .draggable(orientation = Orientation.Vertical, state = rememberDraggableState {
                height.value = (height.value - it.dp / 3.3f).coerceAtMost(maxHeight)
            })
    ) {}
}

@Composable
private fun ItemInfoTitle(
    data: EstateDetail,
    model: EstraderViewModel,
    overlayUpdater: (Int) -> Unit
) {
    val context = LocalContext.current
    Box(
        Modifier.fillMaxWidth()
    ) {
        Text(
            text = data.summary.caseNumber,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(end = 60.dp)
                .align(Alignment.CenterStart),
            fontSize = 26.sp
        )
        Row(Modifier.align(Alignment.CenterEnd)) {
            IconButton(
                onClick = {
                    model.taskManager.runAtIo {
                        if (model.sessionData.exists(context)) {
                            model.taskManager.runAtUI { overlayUpdater(1) }
                        } else {
                            model.taskManager.runAtUI { overlayUpdater(2) }
                        }
                    }
                },
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(66, 76, 255))
                    .border(
                        1.dp, AppColors.MAIN_COLOR, CircleShape
                    )
            ) {
                Icon(
                    painter = rememberVectorPainter(image = Icons.Outlined.ShoppingCart),
                    contentDescription = "",
                    tint = AppColors.WHITE,
                    modifier = Modifier.size(20.dp)
                )
            }
            HorizontalSpacer(20.dp)


            IconButton(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(AppColors.WHITE)
                    .border(
                        1.dp, AppColors.Gray300, CircleShape
                    )
            ) {
                Icon(
                    painter = rememberVectorPainter(image = Icons.Outlined.FavoriteBorder),
                    contentDescription = "Favorite - Disabled",
                    tint = Color(230, 80, 88),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

private fun convertNumberToKorean(number: Long): String {
    if (number <= 0) {
        return "0원"
    }
    val units = arrayOf("", "만", "억", "조", "경")
    val numbers = arrayOf("", "일", "이", "삼", "사", "오", "육", "칠", "팔", "구")
    val positions = arrayOf("", "십", "백", "천")

    var remaining = number
    var won = ""
    var index = 0

    while (remaining > 0) {
        val part = remaining % 10000
        var partString = ""
        var temp = part

        for (i in 0..3) {
            val digit = temp % 10
            if (digit > 0) {
                partString = numbers[digit.toInt()] + positions[i] + partString
            }
            temp /= 10
        }
        if (part > 0) {
            won = partString + units[index] + won
        }
        remaining /= 10000
        index++
    }
    return won + "원"
}
