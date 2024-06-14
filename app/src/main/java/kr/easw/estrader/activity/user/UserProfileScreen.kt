package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator

@Composable
@Preview
fun UserProfileScreenInternal(navigator: UserScreenNavigator = { _, _ -> }) {
    Box {
        LazyColumn(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize()
        ) {
            item {
                // Profile Section
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(5.dp))
                        .padding(10.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = "https://dimg.donga.com/wps/NEWS/IMAGE/2022/08/17/114998051.2.jpg",
                            placeholder = rememberVectorPainter(image = Icons.Outlined.Image)
                        ),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Technoking", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Tesla@bitcoin.com", color = Color.Gray)
                }

                Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            }

            // Info Section
            items(
                listOf(
                    "이름(필수)" to "Technoking",
                    "유형" to "구매자",
                    "휴대전화" to "01012345678",
                    "유선전화" to "0212345678",
                    "관심위치" to "청주"
                )
            ) { (label, value) ->
                ProfileInfoItem(label = label, value = value)
            }

            item {
                Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
                Divider(color = AppColors.LINE_COLOR, thickness = 1.dp)
                Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))

                // Property List Section
                Text(
                    text = "찜목록",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                )
                LazyRow {
                    items(5) { // Replace with actual data
                        PropertyItem()
                    }
                }

                Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))

                // Recent Searches Section
                Text(
                    text = "최근 조회 물건",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                )
                LazyRow {
                    items(5) { // Replace with actual data
                        PropertyItem()
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileInfoItem(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(2.dp))
        Text(value, fontSize = 16.sp)
    }
}

@Composable
fun PropertyItem() {
    Column(
        modifier = Modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                model = "https://cdn.pixabay.com/photo/2020/01/03/05/36/house-4737447_1280.png",
                placeholder = rememberVectorPainter(image = Icons.Outlined.Image)
            ),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(5.dp))
        )
        Text("Name")
        Text("Property")
    }
}

@Composable
fun EstraderScreen.Companion.UserProfileScreen(navigator: UserScreenNavigator) =
    UserProfileScreenInternal(navigator)