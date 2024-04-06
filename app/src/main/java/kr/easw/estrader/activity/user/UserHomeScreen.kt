package kr.easw.estrader.activity.user

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoMode
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.util.pressClickEffect

private val PADDING_ELEMENTS = 20.dp

@Composable
@Preview
fun UserHomeScreenInternal(navigator: (String) -> Unit = {}) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(
                Color.LightGray
            ), horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.Top
    ) {
        val columnModifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .background(Color.White)
            .padding(20.dp)
        Column(
            modifier = columnModifier, horizontalAlignment = Alignment.CenterHorizontally
        ) {
            var searchMeta by remember {
                mutableStateOf("")
            }
            Text(
                text = "BIDGAZA",
                fontSize = 20.sp,
                color = Color.Blue,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = PADDING_ELEMENTS),
                textAlign = TextAlign.Start
            )
            Text(
                text = "부동산 경매 물건 검색",
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = PADDING_ELEMENTS)
                    .fillMaxWidth(),
                textAlign = TextAlign.Start,
            )

            TextField(value = searchMeta,
                onValueChange = { searchMeta = it },
                label = { Text("아파트, 지역, 지하철역, 지역 검색") },
                trailingIcon = {
                    IconButton(onClick = {
                        Toast.makeText(context, "검색버튼 아직 안했구연.", Toast.LENGTH_SHORT).show()

                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "검색",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = PADDING_ELEMENTS)
                    .padding(horizontal = 5.dp)
            )
            Text(
                text = "최근 검색 > ",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = PADDING_ELEMENTS),
                textAlign = TextAlign.End
            )
        }
        Spacer(
            modifier = Modifier
                .heightIn(10.dp)
                .fillMaxWidth()
        )
        Column(
            modifier = columnModifier, horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "대리 위임 시작",
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = PADDING_ELEMENTS)
                    .fillMaxWidth(),
                textAlign = TextAlign.Start,
            )
            Row(
                modifier = Modifier
                    .padding(top = PADDING_ELEMENTS)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier
                    .widthIn(120.dp)
                    .heightIn(120.dp)
                    .padding(10.dp)
                    .border(1.dp, color = Color.Gray, shape = RoundedCornerShape(2.dp))
                    .pressClickEffect { }
                    .clickable { navigator("map") },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Map,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp)
                    )
                    Text("지도 보기", modifier = Modifier.padding(top = 5.dp))
                }

                Column(modifier = Modifier
                    .widthIn(120.dp)
                    .heightIn(120.dp)
                    .padding(10.dp)
                    .border(1.dp, color = Color.Gray, shape = RoundedCornerShape(2.dp))
                    .pressClickEffect { }
                    .clickable { navigator("error") },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoMode,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp)
                    )
                    Text("진행 중 매물", modifier = Modifier.padding(top = 5.dp))
                }

                Column(modifier = Modifier
                    .widthIn(120.dp)
                    .heightIn(120.dp)
                    .padding(10.dp)
                    .border(1.dp, color = Color.Gray, shape = RoundedCornerShape(2.dp))
                    .pressClickEffect { }
                    .clickable { navigator("error") },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp)
                    )
                    Text("완료 매물", modifier = Modifier.padding(top = 5.dp))
                }
            }
            Text(
                text = "어느 지역을 찾으시나요?",
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = PADDING_ELEMENTS * 2)
                    .fillMaxWidth(),
                textAlign = TextAlign.Start,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(100.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .padding(top = PADDING_ELEMENTS)
                    .background(Color.LightGray),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "이 패널은 현재 구현중입니다.",
                    fontSize = 20.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxSize(),
                    textAlign = TextAlign.Center,
                )
            }
        }

        Spacer(
            modifier = Modifier
                .heightIn(10.dp)
                .fillMaxWidth()
        )
        Column(
            modifier = columnModifier, horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "자주 묻는 질문",
                fontSize = 25.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = PADDING_ELEMENTS)
                    .fillMaxWidth(),
                textAlign = TextAlign.Start,
            )
            Spacer(modifier = Modifier.heightIn(PADDING_ELEMENTS))
            val texts = listOf("매물 등록 방법", "입찰 전 분석 사항의 개관 방법", "매물 등록시 주의 사항", "문의 사항이 있는 경우")

            Column(
                modifier = Modifier
                    .shadow(1.dp, RoundedCornerShape(2.dp))
                    .wrapContentHeight()
                    .fillMaxWidth()

            ) {
                for (x in texts) {
                    Text(
                        text = x,
                        fontSize = 15.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier
                            .padding(start = 20.dp)
                            .padding(vertical = 10.dp)
                            .fillMaxWidth(),
                    )
                    HorizontalDivider()
                }
            }
        }
    }


}

@Composable
fun EstraderScreen.Companion.UserHomeScreen(navigator: (String) -> Unit) =
    UserHomeScreenInternal(navigator)