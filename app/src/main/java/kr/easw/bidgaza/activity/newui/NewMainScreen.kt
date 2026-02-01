package kr.easw.bidgaza.activity.newui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.bidgaza.R
import kr.easw.bidgaza.activity.newui.anchors.TopAnchor
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.data.requests.EstateSummary
import kr.easw.bidgaza.util.HorizontalSpacer
import kr.easw.bidgaza.util.PRICE_FORMAT
import kr.easw.bidgaza.util.VerticalSpacer

@Composable
@Preview
fun NewMainScreen(redirector: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    val scrollState = rememberLazyListState()
    val sampleStatus = listOf<Triple<Color, String, @Composable () -> Unit>>()

    Box(
        Modifier
            .background(AppColors.SoftBackground)
            .fillMaxSize()
    ) {
        Column {
            TopAnchor(
                redirector,
                onMenuToggle = {}
            )
            LazyColumn(
                state = scrollState,
                modifier = Modifier
                    .scrollable(scrollState, Orientation.Vertical)
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                item {
                    Column(
                        Modifier.fillMaxWidth()
                    ) {
                        sampleStatus.forEach {
                            StatusComponent(it.first, it.second, it.third)
                            VerticalSpacer(10.dp)
                        }
                        // Hero Section
                        HeroSection(redirector)
                        VerticalSpacer(24.dp)
                        TrendingScreen(model, redirector)
                        VerticalSpacer(24.dp)
                        FrequencyAskComponent()
                        VerticalSpacer(32.dp)
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroSection(navigator: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(20.dp),
                    spotColor = AppColors.AccentBlue.copy(alpha = 0.15f)
                ),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                // Gradient accent bar
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(AppColors.AccentBlue, AppColors.AccentPurple)
                            )
                        )
                )
                VerticalSpacer(16.dp)
                Text(
                    "부동산 경매의\n든든한 파트너",
                    fontSize = 26.sp,
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 34.sp
                )
                VerticalSpacer(8.dp)
                Text(
                    "지금 바로 원하는 매물을 검색해보세요",
                    fontSize = 14.sp,
                    color = AppColors.TextSecondary,
                    fontWeight = FontWeight.Normal
                )
                VerticalSpacer(20.dp)
                ModernSearchBar(navigator = navigator)
            }
        }
    }
}

@Composable
private fun ModernSearchBar(navigator: (String) -> Unit) {
    var searchText by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigator("ItemSearchScreen") },
        shape = RoundedCornerShape(16.dp),
        color = AppColors.SoftBackground,
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Search,
                contentDescription = "Search",
                tint = AppColors.AccentBlue,
                modifier = Modifier.size(22.dp)
            )
            HorizontalSpacer(12.dp)
            Text(
                "지역, 매물 유형으로 검색",
                fontSize = 14.sp,
                color = AppColors.TextMuted
            )
        }
    }
}

//        AnimatedVisibility(
//            visible = isMenuVisible,
//            enter = slideInHorizontally(initialOffsetX = { -it }) + expandHorizontally(),
//            exit = slideOutHorizontally(targetOffsetX = { -it }) + shrinkHorizontally()
//        ) {
//            Box(
//                Modifier
//                    .fillMaxSize()
//                    .noIndicationClickable { isMenuVisible = false }
//            ) {
//                Column(
//                    Modifier
//                        .width(250.dp)
//                        .fillMaxHeight()
//                        .background(AppColors.WHITE)
//                        .padding(16.dp)
//                        .noIndicationClickable { }
//                ) {
//                    Row(
//                        Modifier
//                            .fillMaxWidth(),
//                            horizontalArrangement = Arrangement.SpaceBetween,
//                            verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Spacer(modifier = Modifier.width(24.dp))
//                        IconButton(onClick = { isMenuVisible = false }) {
//                            Icon(Icons.Default.Clear, contentDescription = "Close")
//                        }
//                    }
//
//                    Spacer(modifier = Modifier.height(16.dp))
//
//                    Text(
//                        "나의 정보",
//                        Modifier
//                            .noIndicationClickable { redirector("profile") }
//                            .padding(vertical = 16.dp),
//                        fontSize = 16.sp
//                    )
//                    Text(
//                        "물건 보기",
//                        Modifier
//                            .noIndicationClickable { /*TODO*/ }
//                            .padding(vertical = 16.dp),
//                        fontSize = 16.sp
//                    )
//                    Text(
//                        "지도",
//                        Modifier
//                            .noIndicationClickable { /*TODO*/ }
//                            .padding(vertical = 16.dp),
//                        fontSize = 16.sp
//                    )
//                    Text(
//                        "이벤트",
//                        Modifier
//                            .noIndicationClickable { /*TODO*/ }
//                            .padding(vertical = 16.dp),
//                        fontSize = 16.sp
//                    )
//                    Text(
//                        "문의하기",
//                        Modifier
//                            .noIndicationClickable { /*TODO*/ }
//                            .padding(vertical = 16.dp),
//                        fontSize = 16.sp
//                    )
//                    Spacer(modifier = Modifier.weight(1f))
//                    Row(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(vertical = 16.dp)
//                            .align(Alignment.CenterHorizontally)
//                            .noIndicationClickable { /*TODO*/ },
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Icon(
//                            imageVector = Icons.AutoMirrored.Outlined.Logout,
//                            contentDescription = "Logout Icon",
//                            tint = Color(255, 70, 0),
//                            modifier = Modifier.padding(end = 8.dp)
//                        )
//                        Text(
//                            "로그아웃",
//                            fontSize = 16.sp,
//                            color = Color(255, 70, 0)
//                        )
//                    }
//                }
//            }
//        }



@Composable
private fun BiddingProcessLayout() {
    Column(
        Modifier
            .padding(horizontal = 20.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf(
                Triple(Icons.Rounded.BookmarkAdd, "계약 시작", AppColors.SoftBlue),
                Triple(Icons.Rounded.Bookmarks, "계약 중", AppColors.SoftPurple),
                Triple(Icons.Rounded.BookmarkAdded, "계약 완료", AppColors.SoftBackground)
            ).forEach { (icon, label, bgColor) ->
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .shadow(
                            elevation = 4.dp,
                            shape = RoundedCornerShape(16.dp),
                            spotColor = AppColors.ShadowColor
                        ),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(bgColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                icon,
                                modifier = Modifier.size(24.dp),
                                contentDescription = label,
                                tint = AppColors.AccentBlue
                            )
                        }
                        VerticalSpacer(12.dp)
                        Text(
                            label,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = AppColors.TextPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WeeklyItemStats() {
    Column(
        Modifier.padding(horizontal = 20.dp)
    ) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 추가 물건 카드
            Card(
                modifier = Modifier
                    .weight(1f)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(16.dp),
                        spotColor = AppColors.ShadowColor
                    ),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        "지난 거래 대비",
                        fontSize = 12.sp,
                        color = AppColors.TextSecondary,
                        fontWeight = FontWeight.Normal,
                    )
                    VerticalSpacer(8.dp)
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(AppColors.ArrowRed.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.ArrowDropUp,
                                "ArrowDropUp",
                                modifier = Modifier.size(20.dp),
                                tint = AppColors.ArrowRed
                            )
                        }
                        HorizontalSpacer(8.dp)
                        Text(
                            "추가 물건",
                            fontSize = 13.sp,
                            color = AppColors.ArrowRed,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    VerticalSpacer(12.dp)
                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "0",
                            fontSize = 28.sp,
                            color = AppColors.TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        HorizontalSpacer(4.dp)
                        Text(
                            text = "건",
                            fontSize = 14.sp,
                            color = AppColors.TextSecondary,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                }
            }

            // 마감된 물건 카드
            Card(
                modifier = Modifier
                    .weight(1f)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(16.dp),
                        spotColor = AppColors.ShadowColor
                    ),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        "지난 거래 대비",
                        fontSize = 12.sp,
                        color = AppColors.TextSecondary,
                        fontWeight = FontWeight.Normal,
                    )
                    VerticalSpacer(8.dp)
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(AppColors.ArrowBlue.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.ArrowDropDown,
                                "ArrowDropDown",
                                modifier = Modifier.size(20.dp),
                                tint = AppColors.ArrowBlue
                            )
                        }
                        HorizontalSpacer(8.dp)
                        Text(
                            "마감된 물건",
                            fontSize = 13.sp,
                            color = AppColors.ArrowBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    VerticalSpacer(12.dp)
                    Row(
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "0",
                            fontSize = 28.sp,
                            color = AppColors.TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        HorizontalSpacer(4.dp)
                        Text(
                            text = "건",
                            fontSize = 14.sp,
                            color = AppColors.TextSecondary,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Modifier.noIndicationClickable(onClick: () -> Unit) = clickable(
    interactionSource = remember { MutableInteractionSource() },
    indication = null,
    onClick = onClick
)

@Composable
private fun StatusComponent(color: Color, text: String, icon: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            icon()
            HorizontalSpacer(12.dp)
            Text(
                text = text,
                fontSize = 13.sp,
                color = AppColors.WHITE,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = { },
                modifier = Modifier.size(20.dp)
            ) {
                Icon(Icons.Default.Clear, "Clear", tint = AppColors.WHITE.copy(alpha = 0.8f))
            }
        }
    }
}

@Composable
private fun TrendingScreen(state: EstraderViewModel, navigator: (String) -> Unit) {
    val context = LocalContext.current
    val authData by state.authenticator.acquireAuthenticationLastData(context).observeAsState()

    var sampleItems by remember {
        mutableStateOf(
            mutableListOf<EstateSummary>().apply {
                for (x in 1 until 10) {
                    add(
                        EstateSummary(
                            photos = listOf("https://"),
                            address = "경기도 성남시 분당구 미지로 113-4",
                            court = "Sample Court ${x}",
                            appraisalValue = 18287738991,
                            minimumSellValue = 18287738991,
                            saleDate = "날짜",
                            caseNumber = "Sample CaseId ${x}",
                            type = "상가, 오피스텔, 근린시설",
                            coordinateX = 35.1535741,
                            coordinateY = 129.0540614,
                            id = 1,
                        )
                    )
                }
            }.toList()
        )
    }

    LaunchedEffect(key1 = Unit) {
        state.backend.opened.requestItemData(context) { it ->
            it.onRight {
                sampleItems = it.values.toList()
            }
        }
    }

    Column(
        Modifier
            .wrapContentHeight()
            .padding(horizontal = 20.dp)
    ) {
        val pagerState = rememberPagerState {
            sampleItems.size
        }
        
        // Section Header with gradient accent
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(24.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(AppColors.AccentBlue, AppColors.AccentPurple)
                        )
                    )
            )
            HorizontalSpacer(12.dp)
            Text(
                "요즘 뜨는 매물",
                fontSize = 20.sp,
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
        VerticalSpacer(16.dp)
        
        HorizontalPager(
            modifier = Modifier.fillMaxWidth(),
            state = pagerState,
            contentPadding = PaddingValues(end = 20.dp),
            pageSpacing = 16.dp
        ) { index ->
            val item = sampleItems[index]
            var isFavorited by remember { mutableStateOf(false) }
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(20.dp),
                        spotColor = AppColors.ShadowColor
                    )
                    .clickable {
                        if (authData?.isLoggedIn == true) {
                            navigator("map/${item.id}")
                        } else {
                            navigator("signin")
                        }
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Image
                    Image(
                        painter = rememberAsyncImagePainter(
                            item.photos[0],
                            placeholder = painterResource(id = R.drawable.background_temp),
                            error = painterResource(id = R.drawable.background_temp)
                        ),
                        contentDescription = "Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    
                    // Gradient overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black.copy(alpha = 0.7f)
                                    ),
                                    startY = 100f
                                )
                            )
                    )
                    
                    // Favorite button
                    val heartColor by animateColorAsState(
                        targetValue = if (isFavorited) AppColors.ArrowRed else AppColors.TextSecondary,
                        animationSpec = tween(300),
                        label = "heartColor"
                    )
                    Box(
                        modifier = Modifier
                            .padding(10.dp)
                            .size(32.dp)
                            .align(Alignment.TopEnd)
                            .clip(CircleShape)
                            .background(AppColors.WHITE.copy(alpha = 0.95f))
                            .clickable { isFavorited = !isFavorited },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (isFavorited) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = heartColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    
                    // Info overlay
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        // Type badge
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = AppColors.AccentBlue.copy(alpha = 0.9f)
                        ) {
                            Text(
                                text = item.type.split(",").firstOrNull()?.trim() ?: "매물",
                                color = AppColors.WHITE,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        VerticalSpacer(8.dp)
                        Text(
                            text = item.address,
                            color = AppColors.WHITE,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 18.sp
                        )
                        VerticalSpacer(4.dp)
                        Text(
                            text = PRICE_FORMAT.format(item.appraisalValue),
                            color = AppColors.WHITE.copy(alpha = 0.85f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
        
        // Page indicators
        VerticalSpacer(16.dp)
        Row(
            Modifier
                .wrapContentHeight()
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pagerState.pageCount) { iteration ->
                val isSelected = pagerState.currentPage == iteration
                val width by animateFloatAsState(
                    targetValue = if (isSelected) 24f else 8f,
                    animationSpec = tween(300),
                    label = "indicatorWidth"
                )
                val color by animateColorAsState(
                    targetValue = if (isSelected) AppColors.AccentBlue else AppColors.DividerColor,
                    animationSpec = tween(300),
                    label = "indicatorColor"
                )
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .height(8.dp)
                        .width(width.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(color)
                )
            }
        }
    }
}

@Composable
private fun FrequencyAskComponent() {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        // Section Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(24.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(AppColors.AccentBlue, AppColors.AccentPurple)
                        )
                    )
            )
            HorizontalSpacer(12.dp)
            Text(
                "자주 묻는 질문",
                fontSize = 20.sp,
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
        VerticalSpacer(16.dp)
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(16.dp),
                    spotColor = AppColors.ShadowColor
                ),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
        ) {
            Column(
                modifier = Modifier.padding(8.dp)
            ) {
                QnAComponent(
                    title = "요즘 뜨는 매물의 기준은 무엇인가요?",
                    description = """
                        "요즘 뜨는 매물"은 내 관심 위치 주위에서 가장 많은 조회수를 가진
                        아직 성사되지 않은 매물을 기준으로 선정됩니다.
                        요즘 뜨는 매물은 이 계약이 반드시 성사되는 것은 아니며,
                        단순히 많은 관심을 받고 있는 매물을 의미합니다.
                    """.trimIndent()
                )
                QnAComponent(
                    title = "중개사가 되려면 어떻게 해야하나요?",
                    description = """
                        Estrader에서, 중개사는 공인 인증을 통해 검증된 중개사를 의미합니다.
                        중개사 자격을 얻고 싶으시다면, 공인중개사 자격증과 사업자 등록증을 준비하시고,
                        support@estrader.com으로 문의해주세요.
                    """.trimIndent()
                )
                QnAComponent(
                    title = "계약이 성사되었지만, 취소하고 싶어요.",
                    description = """
                        이미 성사된 계약은 Estrader을 넘어 중개 사무소와 법적 효력이 있는 계약이 맺어진 상태를 의미합니다.
                        따라서, 계약이 성사된 이후에는 중개사무소와 상의하셔야 합니다.
                        Estrader은 계약 성사 이후, 중개사무소와의 계약에 대한 책임을 지지 않습니다.
                        계약 전 중개사무소와의 충분한 상담을 통해 계약을 성사하시기 바랍니다.
                    """.trimIndent()
                )
                QnAComponent(
                    title = "상대방이 계약을 어기면 어떻게 해야하나요?",
                    description = """
                        중개 계약은 법적인 효력을 가집니다.
                        상대방이 계약을 어기는 경우, 법적 절차를 통해 소송을 제기하실 수 있습니다.
                    """.trimIndent(),
                    isLast = true
                )
            }
        }
    }
}

@Composable
private fun QnAComponent(title: String, description: String, isLast: Boolean = false) {
    var display by remember { mutableStateOf(false) }
    val rotationAngle by animateFloatAsState(
        targetValue = if (display) 180f else 0f,
        animationSpec = tween(300),
        label = "rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { display = !display }
            .padding(horizontal = 12.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(AppColors.SoftBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Q",
                        color = AppColors.AccentBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                HorizontalSpacer(12.dp)
                Text(
                    text = title,
                    fontSize = 14.sp,
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.Medium
                )
            }
            Icon(
                Icons.Default.KeyboardArrowDown,
                "Expand",
                modifier = Modifier
                    .size(20.dp)
                    .rotate(rotationAngle),
                tint = AppColors.TextSecondary
            )
        }
        
        AnimatedVisibility(
            visible = display,
            enter = expandVertically(animationSpec = tween(300)),
            exit = shrinkVertically(animationSpec = tween(300))
        ) {
            Column {
                VerticalSpacer(12.dp)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = AppColors.SoftBackground
                ) {
                    Text(
                        text = description,
                        fontSize = 13.sp,
                        color = AppColors.TextSecondary,
                        lineHeight = 20.sp,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
    
    if (!isLast) {
        HorizontalDivider(
            color = AppColors.DividerColor,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}