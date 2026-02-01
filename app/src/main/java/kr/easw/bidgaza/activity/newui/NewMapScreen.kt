package kr.easw.bidgaza.activity.newui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Photo
import androidx.compose.material.icons.outlined.PriceChange
import androidx.compose.material.icons.outlined.TrendingDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

// 하단 시트 상태
enum class SheetState {
    COLLAPSED,  // 미니 (기본 정보만)
    HALF,       // 중간 (상세 정보)
    EXPANDED    // 전체 (사진 포함)
}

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
    
    // 사진 뷰어 상태
    var selectedPhotoUrl by remember { mutableStateOf<String?>(null) }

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
            ItemDrawer(data, model, overlayUpdater) { photoUrl ->
                selectedPhotoUrl = photoUrl
            }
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
        
        // 사진 뷰어 오버레이
        PhotoViewerOverlay(
            photoUrl = selectedPhotoUrl,
            onDismiss = { selectedPhotoUrl = null }
        )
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
    Surface(
        modifier = Modifier
            .align(Alignment.TopStart)
            .padding(top = 16.dp, start = 16.dp)
            .size(44.dp),
        shape = CircleShape,
        color = AppColors.WHITE,
        shadowElevation = 4.dp,
        onClick = { redirector("back") }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBackIosNew,
                contentDescription = "뒤로가기",
                tint = AppColors.TextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

// 사진 뷰어 오버레이
@Composable
private fun PhotoViewerOverlay(
    photoUrl: String?,
    onDismiss: () -> Unit
) {
    if (photoUrl != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.9f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                ),
            contentAlignment = Alignment.Center
        ) {
            // 닫기 버튼
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
                    .size(40.dp),
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.2f),
                onClick = onDismiss
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "닫기",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            // 사진
            Image(
                painter = rememberAsyncImagePainter(
                    photoUrl,
                    placeholder = painterResource(id = R.drawable.background_temp),
                    error = painterResource(id = R.drawable.background_temp)
                ),
                contentDescription = "매물 사진",
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {} // 사진 클릭 시 닫히지 않도록
                    ),
                contentScale = ContentScale.Fit
            )
            
            // 하단 안내 텍스트
            Text(
                text = "화면을 탭하면 닫힙니다",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            )
        }
    }
}

@Composable
private fun BoxScope.ItemDrawer(
    data: EstateDetail?,
    model: EstraderViewModel,
    overlayUpdater: (Int) -> Unit,
    onPhotoClick: (String) -> Unit
) {
    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    
    // 3단계 높이 정의
    val collapsedHeight = 180.dp
    val halfHeight = screenHeight * 0.55f
    val expandedHeight = screenHeight * 0.85f
    
    var sheetState by remember { mutableStateOf(SheetState.COLLAPSED) }
    var dragOffsetY by remember { mutableStateOf(0f) }
    
    val targetHeight = when (sheetState) {
        SheetState.COLLAPSED -> collapsedHeight
        SheetState.HALF -> halfHeight
        SheetState.EXPANDED -> expandedHeight
    }
    
    val animatedHeight by animateDpAsState(
        targetValue = targetHeight,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "sheetHeight"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(animatedHeight)
            .align(Alignment.BottomCenter)
            .shadow(24.dp, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        color = AppColors.WHITE
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {}
        ) {
            // 드래그 핸들 & 확장 버튼
            SheetHandle(
                sheetState = sheetState,
                onStateChange = { sheetState = it },
                onDragDelta = { delta ->
                    dragOffsetY += delta
                },
                onDragEnd = {
                    // 드래그 종료 시 상태 결정
                    val threshold = 100f
                    sheetState = when {
                        dragOffsetY < -threshold -> {
                            // 위로 드래그
                            when (sheetState) {
                                SheetState.COLLAPSED -> SheetState.HALF
                                SheetState.HALF -> SheetState.EXPANDED
                                SheetState.EXPANDED -> SheetState.EXPANDED
                            }
                        }
                        dragOffsetY > threshold -> {
                            // 아래로 드래그
                            when (sheetState) {
                                SheetState.COLLAPSED -> SheetState.COLLAPSED
                                SheetState.HALF -> SheetState.COLLAPSED
                                SheetState.EXPANDED -> SheetState.HALF
                            }
                        }
                        else -> sheetState
                    }
                    dragOffsetY = 0f
                }
            )
            
            if (data != null) {
                // 스크롤 가능한 컨텐츠
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    state = rememberLazyListState()
                ) {
                    // 헤더: 제목 + 액션 버튼
                    item {
                        ItemHeader(data, model, overlayUpdater)
                        VerticalSpacer(16.dp)
                    }
                    
                    // 가격 정보 카드
                    item {
                        PriceInfoCard(data)
                        VerticalSpacer(16.dp)
                    }
                    
                    // HALF 이상일 때 상세 정보 표시
                    if (sheetState != SheetState.COLLAPSED) {
                        item {
                            DetailInfoSection(data)
                            VerticalSpacer(16.dp)
                        }
                    }
                    
                    // EXPANDED일 때 사진 표시
                    if (sheetState == SheetState.EXPANDED) {
                        item {
                            PhotoSection(data, onPhotoClick)
                            VerticalSpacer(24.dp)
                        }
                    }
                    
                    // 하단 여백
                    item {
                        VerticalSpacer(16.dp)
                    }
                }
            } else {
                // 로딩 상태
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "데이터를 불러오는 중...",
                        fontWeight = FontWeight.SemiBold,
                        color = AppColors.TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun SheetHandle(
    sheetState: SheetState,
    onStateChange: (SheetState) -> Unit,
    onDragDelta: (Float) -> Unit,
    onDragEnd: () -> Unit
) {
    val draggableState = rememberDraggableState { delta ->
        onDragDelta(delta)
    }
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .draggable(
                state = draggableState,
                orientation = Orientation.Vertical,
                onDragStopped = { onDragEnd() }
            )
            .padding(top = 12.dp, bottom = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 드래그 핸들 바
        Box(
            modifier = Modifier
                .width(40.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(AppColors.Gray300)
        )
        
        VerticalSpacer(8.dp)
        
        // 상태 전환 버튼
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 현재 상태 표시
            Text(
                text = when (sheetState) {
                    SheetState.COLLAPSED -> "기본 정보"
                    SheetState.HALF -> "상세 정보"
                    SheetState.EXPANDED -> "전체 보기"
                },
                fontSize = 12.sp,
                color = AppColors.TextSecondary,
                fontWeight = FontWeight.Medium
            )
            
            // 확장/축소 버튼들
            Row {
                if (sheetState != SheetState.COLLAPSED) {
                    Surface(
                        onClick = {
                            onStateChange(
                                when (sheetState) {
                                    SheetState.EXPANDED -> SheetState.HALF
                                    else -> SheetState.COLLAPSED
                                }
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        color = AppColors.SoftBackground
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.ExpandMore,
                                contentDescription = "축소",
                                modifier = Modifier.size(16.dp),
                                tint = AppColors.TextSecondary
                            )
                            HorizontalSpacer(4.dp)
                            Text("접기", fontSize = 12.sp, color = AppColors.TextSecondary)
                        }
                    }
                    HorizontalSpacer(8.dp)
                }
                
                if (sheetState != SheetState.EXPANDED) {
                    Surface(
                        onClick = {
                            onStateChange(
                                when (sheetState) {
                                    SheetState.COLLAPSED -> SheetState.HALF
                                    else -> SheetState.EXPANDED
                                }
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        color = AppColors.AccentBlue.copy(alpha = 0.1f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.ExpandLess,
                                contentDescription = "확장",
                                modifier = Modifier.size(16.dp),
                                tint = AppColors.AccentBlue
                            )
                            HorizontalSpacer(4.dp)
                            Text(
                                if (sheetState == SheetState.COLLAPSED) "더보기" else "전체보기",
                                fontSize = 12.sp,
                                color = AppColors.AccentBlue,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ItemHeader(
    data: EstateDetail,
    model: EstraderViewModel,
    overlayUpdater: (Int) -> Unit
) {
    val context = LocalContext.current
    var isFavorited by remember { mutableStateOf(false) }
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            // 타입 뱃지
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = AppColors.AccentBlue.copy(alpha = 0.1f)
            ) {
                Text(
                    text = data.summary.type.split(",").firstOrNull()?.trim() ?: "매물",
                    color = AppColors.AccentBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            
            VerticalSpacer(8.dp)
            
            // 사건번호
            Text(
                text = data.summary.caseNumber,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextPrimary
            )
            
            VerticalSpacer(4.dp)
            
            // 주소 (한 줄)
            Text(
                text = data.summary.address,
                fontSize = 14.sp,
                color = AppColors.TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        
        HorizontalSpacer(12.dp)
        
        // 액션 버튼들
        Row {
            // 찜 버튼
            IconButton(
                onClick = { isFavorited = !isFavorited },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(if (isFavorited) Color(0xFFFFF0F0) else AppColors.SoftBackground)
            ) {
                Icon(
                    if (isFavorited) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "찜하기",
                    tint = if (isFavorited) Color(0xFFE65058) else AppColors.TextSecondary,
                    modifier = Modifier.size(22.dp)
                )
            }
            
            HorizontalSpacer(8.dp)
            
            // 접수 신청 버튼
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
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(AppColors.AccentBlue)
            ) {
                Icon(
                    Icons.Filled.ShoppingCart,
                    contentDescription = "접수 신청",
                    tint = AppColors.WHITE,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
private fun PriceInfoCard(data: EstateDetail) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.SoftBackground
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 감정가
            PriceItem(
                modifier = Modifier.weight(1f),
                label = "감정가",
                price = data.summary.appraisalValue,
                icon = Icons.Outlined.PriceChange,
                iconTint = AppColors.AccentBlue
            )
            
            // 구분선
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(60.dp)
                    .background(AppColors.DividerColor)
            )
            
            // 최저가
            PriceItem(
                modifier = Modifier.weight(1f),
                label = "최저가",
                price = data.summary.minimumSellValue,
                icon = Icons.Outlined.TrendingDown,
                iconTint = Color(0xFFE65058)
            )
        }
    }
}

@Composable
private fun PriceItem(
    modifier: Modifier = Modifier,
    label: String,
    price: Long,
    icon: ImageVector,
    iconTint: Color
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = iconTint
            )
            HorizontalSpacer(4.dp)
            Text(
                text = label,
                fontSize = 12.sp,
                color = AppColors.TextSecondary
            )
        }
        VerticalSpacer(4.dp)
        Text(
            text = PRICE_FORMAT.format(price),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.TextPrimary
        )
        Text(
            text = convertNumberToKorean(price),
            fontSize = 11.sp,
            color = AppColors.TextSecondary
        )
    }
}

@Composable
private fun DetailInfoSection(data: EstateDetail) {
    Column {
        Text(
            "상세 정보",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.TextPrimary
        )
        VerticalSpacer(12.dp)
        
        // 정보 카드들을 가로 2열로 배치
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DetailInfoItem(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.AccountBalance,
                label = "관할 법원",
                value = data.summary.court
            )
            DetailInfoItem(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.CalendarMonth,
                label = "매각기일",
                value = data.bid.saleDate
            )
        }
        
        VerticalSpacer(12.dp)
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DetailInfoItem(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.LocationOn,
                label = "위치",
                value = data.summary.address,
                maxLines = 2
            )
            DetailInfoItem(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.Gavel,
                label = "유찰 횟수",
                value = "${data.bid.droppedCount}회"
            )
        }
        
        // 비고가 있으면 표시
        if (data.note.isNotBlank()) {
            VerticalSpacer(12.dp)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF8E1)
                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        "📝 비고",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFFF8F00)
                    )
                    VerticalSpacer(4.dp)
                    Text(
                        text = data.note,
                        fontSize = 13.sp,
                        color = AppColors.TextPrimary,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailInfoItem(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    maxLines: Int = 1
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.SoftBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    icon,
                    contentDescription = null,
                    modifier = Modifier.size(14.dp),
                    tint = AppColors.TextSecondary
                )
                HorizontalSpacer(4.dp)
                Text(
                    text = label,
                    fontSize = 11.sp,
                    color = AppColors.TextSecondary
                )
            }
            VerticalSpacer(4.dp)
            Text(
                text = value,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppColors.TextPrimary,
                maxLines = maxLines,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun PhotoSection(data: EstateDetail, onPhotoClick: (String) -> Unit) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Outlined.Photo,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = AppColors.TextPrimary
            )
            HorizontalSpacer(8.dp)
            Text(
                "매물 사진",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.TextPrimary
            )
            HorizontalSpacer(8.dp)
            Text(
                "${data.summary.photos.size}장",
                fontSize = 14.sp,
                color = AppColors.TextSecondary
            )
        }
        VerticalSpacer(12.dp)
        
        if (data.summary.photos.isEmpty()) {
            // 사진 없음
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.SoftBackground)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "등록된 사진이 없습니다",
                        color = AppColors.TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            // 가로 스크롤 사진 목록
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(data.summary.photos) { photoUrl ->
                    Card(
                        modifier = Modifier
                            .size(width = 200.dp, height = 150.dp)
                            .clickable { onPhotoClick(photoUrl) },
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                painter = rememberAsyncImagePainter(
                                    photoUrl,
                                    placeholder = painterResource(id = R.drawable.background_temp),
                                    error = painterResource(id = R.drawable.background_temp)
                                ),
                                contentDescription = "매물 사진",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            // 확대 힌트 아이콘
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(Color.Black.copy(alpha = 0.5f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Photo,
                                    contentDescription = "확대",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
            
            // 탭해서 확대 안내
            VerticalSpacer(8.dp)
            Text(
                "사진을 탭하면 크게 볼 수 있습니다",
                fontSize = 11.sp,
                color = AppColors.TextSecondary
            )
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
