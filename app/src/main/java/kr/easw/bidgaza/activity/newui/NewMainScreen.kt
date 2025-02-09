package kr.easw.bidgaza.activity.newui

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
    // 사이드 알림탭으로 통일 예정
    val sampleStatus = listOf<Triple<Color, String, @Composable () -> Unit>>(
//        Triple(Color.Red, "5월 31일 오후 3시에 정기 정검이 예정되어 있습니다.") {
//            Icon(
//                Icons.Outlined.Warning,
//                "Warning",
//                tint = AppColors.WHITE,
//                modifier = Modifier.size(16.dp)
//            )
//        },
//        Triple(Color(119, 191, 146), "2명의 중개사가 당신의 매물에 관심을 보이고 있습니다.") {
//            Icon(Icons.Outlined.Boy, "Warning", tint = AppColors.WHITE, modifier = Modifier.size(16.dp))
//        },
    )
//    var isMenuVisible by remember { mutableStateOf(false) }
    Box(
        Modifier
//            .background(AppColors.NAVER_BACKGROUND)
            .background(AppColors.WHITE)
            .fillMaxSize()
    ) {
        Column {
            TopAnchor(
                redirector,
//            isMenuVisible,
                onMenuToggle = {
//                    isMenuVisible = !isMenuVisible
                }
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
                        HelloUserComponent(redirector)
                        VerticalSpacer(20.dp)
                        TrendingScreen(model, redirector)
                        VerticalSpacer(20.dp)
//                        BiddingProcessLayout()
                        VerticalSpacer(20.dp)
                        FrequencyAskComponent()
                    }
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
    }
}

@Composable
private fun BiddingProcessLayout() {
    Column(
        Modifier
            .padding(horizontal = 30.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.NAVER_BACKGROUND)
                    .padding(10.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    Icon(
                        Icons.Rounded.BookmarkAdd,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .size(32.dp),
                        contentDescription = "계약 시작"
                    )

                    VerticalSpacer(10.dp)

                    Text(
                        "계약 시작",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Row(
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.NAVER_BACKGROUND)
                    .padding(10.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    Icon(
                        Icons.Rounded.Bookmarks,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .size(32.dp),
                        contentDescription = "계약 중"
                    )

                    VerticalSpacer(10.dp)

                    Text(
                        "계약 중",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Row(
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.NAVER_BACKGROUND)
                    .padding(10.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    Icon(
                        Icons.Rounded.BookmarkAdded,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .size(32.dp),
                        contentDescription = "계약 완료"
                    )

                    VerticalSpacer(10.dp)

                    Text(
                        "계약 완료",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                    )
                }
            }
        }
    }
}

@Composable
private fun WeeklyItemStats() {
    Column(
        Modifier
            .padding(horizontal = 30.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.NAVER_BACKGROUND)
                    .border(0.dp, AppColors.WHITE, RoundedCornerShape(12.dp))
                    .padding(10.dp)
                    .align(alignment = Alignment.CenterVertically)
                    .weight(1f)
            ) {
                Column {
                    Text(
                        "지난 거래 물건 대비",
                        fontSize = 12.sp,
                        color = AppColors.Gray700,
                        fontWeight = FontWeight.Normal,
                    )
                    Row(
                        Modifier.padding(top = 5.dp, bottom = 10.dp)
                    )
                    {
                        Icon(
                            Icons.Default.ArrowDropUp,
                            "ArrowDropUp",
                            modifier = Modifier
                                .size(24.dp),
                            tint = AppColors.ArrowRed

                        )
                        Text(
                            "추가 물건",
                            fontSize = 14.sp,
                            color = AppColors.ArrowRed,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Row {
                        Text(
                            text = "0",
                            fontSize = 24.sp,
                            color = AppColors.Gray700,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = " 건",
                            fontSize = 12.sp,
                            color = AppColors.Gray700,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.padding(top = 10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Row(
                Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.NAVER_BACKGROUND)
                    .border(0.dp, AppColors.WHITE, RoundedCornerShape(12.dp))
                    .padding(10.dp)
                    .align(alignment = Alignment.CenterVertically)
                    .weight(1f)
            ) {
                Column {
                    Text(
                        "지난 거래 물건 대비",
                        fontSize = 12.sp,
                        color = AppColors.Gray700,
                        fontWeight = FontWeight.Normal,
                    )
                    Row(
                        Modifier.padding(top = 5.dp, bottom = 10.dp)
                    )
                    {
                        Icon(
                            Icons.Default.ArrowDropDown,
                            "ArrowDropUp",
                            modifier = Modifier
                                .size(24.dp),
                            tint = AppColors.ArrowBlue

                        )
                        Text(
                            "마감된 물건",
                            fontSize = 14.sp,
                            color = AppColors.ArrowBlue,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Row {
                        Text(
                            text = "0",
                            fontSize = 24.sp,
                            color = AppColors.Gray700,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = " 건",
                            fontSize = 12.sp,
                            color = AppColors.Gray700,
                            fontWeight = FontWeight.Normal,
                            modifier = Modifier.padding(top = 10.dp)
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
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(color)
            .padding(horizontal = 10.dp, vertical = 10.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        VerticalSpacer(20.dp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            HorizontalSpacer(10.dp)
            icon()
            HorizontalSpacer(10.dp)
            Text(text = text, fontSize = 11.sp, color = AppColors.WHITE)
        }
        IconButton(
            onClick = { /*TODO*/ }, modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(16.dp)
        ) {
            Icon(Icons.Default.Clear, "Clear", tint = AppColors.WHITE)
        }
    }
}

@Composable
private fun SearchScreen(navigator: (String) -> Unit) {
    var searchText by remember { mutableStateOf("") }

    VerticalSpacer(20.dp)
    Box(
        Modifier
            .clickable { navigator("ItemSearchScreen") }
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = AppColors.DEFAULT_COLOR,
                shape = RoundedCornerShape(10.dp)
            )
    ) {
        TextField(
            enabled = false,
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
                .background(AppColors.WHITE),
            singleLine = true,
            placeholder = {
                Text(
                    "검색어를 입력해주세요.",
                    fontSize = 12.sp,
                    lineHeight = 12.sp,
                    color = AppColors.Gray500
                )
            },
            textStyle = TextStyle.Default.copy(fontSize = 12.sp, lineHeight = 12.sp)
        )
//        IconButton(
//            onClick = {},
//            modifier = Modifier
//                .align(Alignment.CenterEnd)
//                .background(AppColors.WHITE)
//        ) {
            Icon(
                Icons.Default.Search,
                "Search",
                modifier = Modifier
                    .padding(10.dp)
                    .align(Alignment.CenterEnd)
                    .background(AppColors.WHITE)
            )
//        }
    }
}

@Composable
private fun HelloUserComponent(navigator: (String) -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp)
    ) {
        VerticalSpacer(10.dp)
        Text(
            "부동산 경매의 든든한 파트너, 지금 만나보세요.",
            fontSize = 18.sp,
            color = AppColors.BLACK,
            fontWeight = FontWeight.ExtraBold
        )
        SearchScreen(navigator = navigator)
    }
}

@Composable
private fun TrendingScreen(state: EstraderViewModel, navigator: (String) -> Unit) {
    val context = LocalContext.current
    val authData by state.authenticator.acquireAuthenticationLastData(context).observeAsState()

    var isFavorited by remember { mutableStateOf(false) }
    val onIconClick: () -> Unit = {
        isFavorited = !isFavorited //추후 찜 목록 API 구성
    }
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
            .clip(RoundedCornerShape(10.dp))
            .padding(horizontal = 30.dp)
    ) {
        val pagerState = rememberPagerState {
            sampleItems.size
        }
        Text(
            "요즘 뜨는 매물", fontSize = 18.sp, color = AppColors.BLACK, fontWeight = FontWeight.ExtraBold
        )
        VerticalSpacer(15.dp)
        HorizontalPager(
            modifier = Modifier.fillMaxWidth(),
            state = pagerState,
            contentPadding = PaddingValues(end = 30.dp),
            pageSpacing = 20.dp
        ) {
            val item = sampleItems[it]
            Box(
                Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .fillMaxWidth()
                    .height(200.dp)
                    .clickable {
                        if (authData?.isLoggedIn == true) {
                            navigator("map/${item.id}")
                        } else {
                            navigator("signin")
                        }
                    },
            ) {
                Image(
                    painter = rememberAsyncImagePainter(
                        item.photos[0],
                        placeholder = painterResource(id = R.drawable.background_temp),
                        error = painterResource(id = R.drawable.background_temp)
                    ),
                    contentDescription = "Image",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, AppColors.Gray300),
                    contentScale = ContentScale.FillBounds
                )
                Icon(
                    Icons.Filled.Favorite,
                    contentDescription = if (isFavorited) "Favorited" else "Unfavorite",
                    modifier = Modifier
                        .padding(top = 10.dp, end = 10.dp)
                        .size(32.dp)
                        .align(Alignment.TopEnd)
                        .clickable { onIconClick() },
                    tint = if (isFavorited) AppColors.ArrowRed else AppColors.Gray500
                )
                Column(
                    Modifier
                        .padding(start = 10.dp, bottom = 10.dp)
                        .background(AppColors.BLACK)
                        .border(1.dp, AppColors.WHITE)
                        .padding(5.dp)
                        .align(Alignment.BottomStart)
                ) {
                    Text(
                        text = item.address,
                        color = AppColors.WHITE,
                        fontSize = 10.sp,
                        lineHeight = 10.sp
                    )
                    Text(
                        text = PRICE_FORMAT.format(item.appraisalValue),
                        color = AppColors.Gray300,
                        fontSize = 8.sp,
                        lineHeight = 8.sp
                    )
                }
            }
        }
        VerticalSpacer(5.dp)
        Row(
            Modifier
                .wrapContentHeight()
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pagerState.pageCount) { iteration ->
                val color = if (pagerState.currentPage == iteration) AppColors.Gray500 else AppColors.Gray300
                HorizontalSpacer(5.dp)
                Box(
                    modifier = Modifier
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(5.dp)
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
            .padding(horizontal = 30.dp)
    ) {
        Text(
            "많이 물어보는 질문", fontSize = 18.sp, color = AppColors.BLACK, fontWeight = FontWeight.ExtraBold
        )
        VerticalSpacer(15.dp)
        QnAComponent(
            title = "Q. 요즘 뜨는 매물의 기준은 무엇인가요?", description = """
            "요즘 뜨는 매물"은 내 관심 위치 주위에서 가장 많은 조회수를 가진
            아직 성사되지 않은 매물을 기준으로 선정됩니다.
            요즘 뜨는 매물은 이 계약이 반드시 성사되는 것은 아니며,
            단순히 많은 관심을 받고 있는 매물을 의미합니다.
        """
        )
        QnAComponent(
            title = "Q. 중개사가 되려면 어떻게 해야하나요?", description = """
            Estrader에서, 중개사는 공인 인증을 통해 검증된 중개사를 의미합니다.
            중개사 자격을 얻고 싶으시다면, 공인중개사 자격증과 사업자 등록증을 준비하시고,
            support@estrader.com으로 문의해주세요.
        """
        )
        QnAComponent(
            title = "Q. 계약이 성사되었지만, 취소하고 싶어요.", description = """
            이미 성사된 계약은 Estrader을 넘어 중개 사무소와 법적 효력이 있는 계약이 맺어진 상태를 의미합니다.
            따라서, 계약이 성사된 이후에는 중개사무소와 상의하셔야 합니다.
            Estrader은 계약 성사 이후, 중개사무소와의 계약에 대한 책임을 지지 않습니다.
            계약 전 중개사무소와의 충분한 상담을 통해 계약을 성사하시기 바랍니다.
        """
        )
        QnAComponent(
            title = "Q. 상대방이 계약을 어기면 어떻게 해야하나요?", description = """
            중개 계약은 법적인 효력을 가집니다.
            상대방이 계약을 어기는 경우, 법적 절차를 통해 소송을 제기하실 수 있습니다.
        """
        )
    }
}

@Composable
private fun QnAComponent(title: String, description: String) {
    var display by remember { mutableStateOf(false) }

    HorizontalDivider(color = AppColors.Gray300)
    VerticalSpacer(10.dp)
    Box(
        Modifier
            .fillMaxWidth()
            .clickable(remember {
                MutableInteractionSource()
            }, null) { display = !display }) {
        Text(
            text = title, fontSize = 12.sp, color = AppColors.BLACK, fontWeight = FontWeight.Bold
        )
        IconButton(
            onClick = { }, modifier = Modifier
                .size(16.dp)
                .align(Alignment.CenterEnd)
        ) {
            Icon(Icons.Default.KeyboardArrowDown, "Forward")
        }
    }
    AnimatedVisibility(
        visible = display, enter = expandVertically(), exit = shrinkVertically()
    ) {
        VerticalSpacer(5.dp)
        Text(
            text = description.trimIndent(),
            fontSize = 10.sp,
            color = AppColors.Gray700,
            modifier = Modifier.padding(start = 20.dp)
        )
    }
    VerticalSpacer(10.dp)
}