package kr.easw.estrader.activity.user

import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandIn
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AssuredWorkload
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.NewLabel
import androidx.compose.material.icons.outlined.YoutubeSearchedFor
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.common.requests.EstateListFetchResponse
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.HorizontalAlignedColumn
import kr.easw.estrader.util.PRICE_FORMAT
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText
import kr.easw.estrader.util.containerContents
import kr.easw.estrader.util.containerScrollable
import kr.easw.estrader.util.defaultColumn
import kr.easw.estrader.util.pressClickEffect
@Composable
@Preview
fun UserHomeScreenInternal(navigator: UserScreenNavigator = { _, _ -> }) {
    val context = LocalContext.current
    val model: EstraderViewModel = viewModel()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .containerScrollable(AppColors.MAIN_COLOR_BUTTON)
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top
        ) {
            WrappedText(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .padding(bottom = 65.dp),
                text = "부동산 경매 O2O 서비스",
                size = 20.sp,
                color = Color.White,
                weight = FontWeight.Normal,
                align = TextAlign.Center
            )

            VerticalSpacer(10.dp)
            IconNavigationComponent(navigator, context)
            HorizontalEstateList(model, navigator)
            FrequentlyAskedQuestionsComponent()
        }
        UserInfo(
            context = context,
            model = model,
            navigator = navigator,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 80.dp)
                .zIndex(1f)
        )
    }
}

@Composable
private fun UserInfo(
    context: Context,
    model: EstraderViewModel,
    navigator: UserScreenNavigator,
    modifier: Modifier = Modifier
) {
    val isLoggedIn by model.isLoggedIn

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, AppColors.LINE_COLOR, RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(15.dp)
    ) {
        WrappedText(
            modifier = Modifier.clickable {
                if (isLoggedIn) {
                    Toast.makeText(context, "구현 중 입니다.", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "로그인을 해주세요", Toast.LENGTH_SHORT).show()
                    navigator("sign", false)
                }
            },
            text = if (isLoggedIn) "${"유저이름" ?: "알 수 없는 사용자"} 님" else "안녕하세요!",
            size = 20.sp,
            weight = FontWeight.Bold
        )
        WrappedText(
            text = if (isLoggedIn) "로그아웃" else "부동산 경매 O2O 서비스에 오신것을 환영합니다.",
            size = 16.sp,
            weight = FontWeight.Normal,
            modifier = Modifier.clickable {
                if (isLoggedIn) {
                    model.logout()
                    Toast.makeText(context, "로그아웃 되었습니다.", Toast.LENGTH_SHORT).show()
                } else {
                    navigator("sign", false)
                }
            }
        )
    }
}

@Composable
private fun HorizontalEstateList(viewModel: EstraderViewModel, navigator: UserScreenNavigator) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 15.dp, vertical = 10.dp)
    ) {
        WrappedText(
            Modifier.fillMaxWidth(),
            text = "새로운 매물",
            size = 16.sp,
            color = Color(84, 147, 255),
            weight = FontWeight.Bold,
            align = TextAlign.Center
        )

        val sampleData = mapOf(
            1L to EstateListFetchResponse.SimpleEstateData(
                photo = "https://via.placeholder.com/150",
                address = "Sample Address 1",
                court = "Sample Court 1",
                pricing = 1000000,
                caseId = "Sample CaseId 1",
                itemId = 1
            ),
            2L to EstateListFetchResponse.SimpleEstateData(
                photo = "https://via.placeholder.com/150",
                address = "Sample Address 2",
                court = "Sample Court 2",
                pricing = 2000000,
                caseId = "Sample CaseId 2",
                itemId = 2
            ),
            3L to EstateListFetchResponse.SimpleEstateData(
                photo = "https://via.placeholder.com/150",
                address = "Sample Address 3",
                court = "Sample Court 3",
                pricing = 3000000,
                caseId = "Sample CaseId 3",
                itemId = 3
            ),
            4L to EstateListFetchResponse.SimpleEstateData(
                photo = "https://via.placeholder.com/150",
                address = "Sample Address 4",
                court = "Sample Court 4",
                pricing = 4000000,
                caseId = "Sample CaseId 4",
                itemId = 4
            ),
            5L to EstateListFetchResponse.SimpleEstateData(
                photo = "https://via.placeholder.com/150",
                address = "Sample Address 5",
                court = "Sample Court 5",
                pricing = 5000000,
                caseId = "Sample CaseId 5",
                itemId = 5
            )
        )
        val cacheSnapshot by remember { mutableStateOf(sampleData) }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(cacheSnapshot.entries.toList()) { (key, item) ->
                UserListScreenItemRow(key, item, navigator)
            }
        }
    }
}

@Composable
private fun UserListScreenItemRow(
    key: Long, item: EstateListFetchResponse.SimpleEstateData, navigator: UserScreenNavigator
) {
    Column(
        modifier = Modifier
            .padding(10.dp)
            .width(150.dp)
            .background(Color.White)
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, Color.Gray, RoundedCornerShape(10.dp))
            .padding(top = 10.dp)
            .clickable {
                navigator("itemDetail/$key", true)
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                model = item.photo, placeholder = rememberVectorPainter(
                    image = Icons.Outlined.Image
                ),

                ),
            contentDescription = null,
            modifier = Modifier
                .padding(5.dp)
                .size(100.dp)
                .border(1.dp, Color.DarkGray)
            ,

            )
        UserListScreenItemRowDescription(item)
    }
}

@Composable
private fun UserListScreenItemRowDescription(item: EstateListFetchResponse.SimpleEstateData) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        WrappedText(item.address, 13.sp, weight = FontWeight.Light)
        WrappedText(item.court, 13.sp, weight = FontWeight.Light)
        WrappedText(PRICE_FORMAT.format(item.pricing), 13.sp, weight = FontWeight.Light)
    }
}

@Composable
private fun IconNavigationComponent(navigator: UserScreenNavigator, context: Context) {
    HorizontalAlignedColumn(
        modifier = Modifier
            .defaultColumn(background = Color.White)
            .fillMaxSize()
    ) {
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {


            PressablePanelIconButton(image = Icons.Outlined.NewLabel, text = "최신 매물 보기") {
                navigator("list", true)
            }

            PressablePanelIconButton(image = Icons.Outlined.CheckCircleOutline, text = "관심 매물") {
                navigator("error", true)
            }

            PressablePanelIconButton(image = Icons.Outlined.YoutubeSearchedFor, text = "안전 매물") {
                navigator("webview?url=https://www.naver.com", true)

            }
        }
        Row(
            modifier = Modifier

                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            PressablePanelIconButton(image = Icons.Outlined.Map, text = "지도 보기") {
                navigator("map", true)
            }
            PressablePanelIconButton(image = Icons.Outlined.AssuredWorkload, text = "사이트 방문") {
                navigator("webview?url=https://www.courtauction.go.kr/", true)
            }
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun PressablePanelIconButton(
    image: ImageVector, text: String, onClick: () -> Unit
) {
    AlignedColumn(
        modifier = Modifier
            .widthIn(120.dp)
            .heightIn(120.dp)
            .padding(10.dp)
            .pressClickEffect(onClick),
    ) {
        Icon(
            imageVector = image, contentDescription = null, modifier = Modifier.size(48.dp)
        )
        Text(text, modifier = Modifier.padding(top = 5.dp))
    }
}

@Composable
private fun FrequentlyAskedQuestionsComponent() {
    HorizontalAlignedColumn(
        modifier = Modifier.defaultColumn(background = Color.White)
    ) {
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        WrappedText(Modifier.fillMaxWidth(), "자주 묻는 질문", 25.sp, weight = FontWeight.Bold)
        VerticalSpacer(REGULAR_ELEMENT_PADDING)
        val texts = listOf("매물 등록 방법", "입찰 전 분석 사항의 개관 방법", "매물 등록시 주의 사항", "문의 사항이 있는 경우")
        val explanations = listOf(
            "테스트테스트테스트\nㅀㅀㅀㅀ",
            "테스트테스트테스트",
            "테스트테스트테스트",
            "테스트테스트테스트"
        )
        var expandedIndex by remember { mutableStateOf(-1) }

        Column(
            modifier = Modifier
                .shadow(1.dp, RoundedCornerShape(2.dp))
                .containerContents()
        ) {
            texts.forEachIndexed { index, text ->
                Column {
                    VerticalSpacer(10.dp)
                    WrappedText(
                        Modifier
                            .padding(start = 20.dp)
                            .clickable {
                                expandedIndex = if (expandedIndex == index) -1 else index
                            },
                        text,
                        16.sp,
                        weight = FontWeight.Light
                    )
                    AnimatedVisibility(
                        visible = expandedIndex == index,
                        enter = expandIn(
                            expandFrom = Alignment.TopStart,
                            animationSpec = tween(durationMillis = 300)
                        ) + fadeIn(
                            initialAlpha = 0.3f,
                            animationSpec = tween(durationMillis = 300)
                        ),
                        exit = shrinkOut(
                            shrinkTowards = Alignment.TopStart,
                            animationSpec = tween(durationMillis = 300)
                        ) + fadeOut(
                            targetAlpha = 0.3f,
                            animationSpec = tween(durationMillis = 300)
                        )
                    ) {
                        Card(
                            modifier = Modifier
                                .padding(start = 20.dp)
                                .animateContentSize(),
                            shape = RoundedCornerShape(4.dp),
                            elevation = CardDefaults.cardElevation(2.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Text(
                                text = explanations[index],
                                fontSize = 16.sp,
                                modifier = Modifier.padding(16.dp)
                            )
                        }

                    }
                    VerticalSpacer(10.dp)
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.UserHomeScreen(navigator: UserScreenNavigator) =
    UserHomeScreenInternal(navigator)