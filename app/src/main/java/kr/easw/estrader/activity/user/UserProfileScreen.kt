package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.WrappedText
import kr.easw.estrader.util.containerContents

@Composable
@Preview
fun UserProfileScreenInternal(navigator: UserScreenNavigator = { _, _ -> }) {
    Box{
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            // Profile Section
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.Gray, shape = RoundedCornerShape(5.dp))
                    .clip(RoundedCornerShape(5.dp))
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row (
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = "https://i.pinimg.com/474x/22/19/f2/2219f2ca90f8caf07f24771d5e2ec0a4.jpg", placeholder = rememberVectorPainter(
                                image = Icons.Outlined.Image
                            )
                        ),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                    )
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp),
                    ) {
                        Text("User Name")
                        Text("010-xxxx-xxxx")
                    }
                }
                Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
                IconButton(onClick = {
                    navigator("userinfochange", true)
                }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit Profile")
                }
            }

            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))

            // Interest Section
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, color = Color.Gray, shape = RoundedCornerShape(5.dp))
                    .clip(RoundedCornerShape(topStart = 5.dp, topEnd = 5.dp))
                    .background(AppColors.LINE_COLOR)
                    .padding(start = 10.dp, end = 10.dp, top = 10.dp)
            ) {
                Text(
                    text = "관심 지역",
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "충청북도 청주시 서원구",
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.padding(top = 5.dp))
                Divider(color = AppColors.BLACK, thickness = 1.dp)
            }

            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            // Property List Section
            Text(
                text = "찜목록",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .align(Alignment.Start)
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
                    .align(Alignment.Start)
            )
            LazyRow {
                items(5) { // Replace with actual data
                    PropertyItem()
                }
            }

            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            Divider(color = AppColors.LINE_COLOR, thickness = 1.dp)
            Spacer(modifier = Modifier.padding(top = REGULAR_ELEMENT_PADDING))
            // Logout Button
            Button(
                onClick = { /* Handle logout */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
                shape = RoundedCornerShape(10.dp)
            ) {
                WrappedText(
                    Modifier.containerContents(), "Logout", 14.sp, Color.White, align = TextAlign.Center
                )
            }
        }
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
                model = "https://cdn.pixabay.com/photo/2020/01/03/05/36/house-4737447_1280.png", placeholder = rememberVectorPainter(
                    image = Icons.Outlined.Image
                )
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