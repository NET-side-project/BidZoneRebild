package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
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
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel

@Composable
@Preview
fun UserSelectScreenInternal(
    recruitmentId: Long = 0L,
    navigator: (String) -> Unit = {},
    viewModel: EstraderViewModel = viewModel()
) {
    val columnModifier = Modifier
        .wrapContentHeight()
        .fillMaxWidth()
        .padding(20.dp)
    val context = LocalContext.current
    Column() {
        Text(
            text = "BIDGAZA",
            fontSize = 20.sp,
            color = AppColors.colorMain,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
                .padding(start = 20.dp),
            textAlign = TextAlign.Start
        )
        Column(
            modifier =
            columnModifier
                .fillMaxWidth()
                .wrapContentHeight()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.Top
        ) {
            val items by viewModel.data.recruitmentData.observeAsState()
            val cacheSnapshot = items
            if (cacheSnapshot != null) {
                for (target in cacheSnapshot.member) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 25.dp)
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .clickable {
                                navigator("itemDetail/${target}")
                            },
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(
                                model = "about:blank", placeholder = rememberVectorPainter(
                                    image = Icons.Outlined.Image
                                )
                            ),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(10.dp)
                                .size(128.dp),
                        )
                        Column(
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                        ) {
                            Text(
                                text = target.userId,
                                fontSize = 15.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Start
                            )
                            Text(
                                text = target.userId,
                                fontSize = 15.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.Light,
                                textAlign = TextAlign.Start
                            )
                        }

                    }
                }
            }

        }
    }
    LaunchedEffect(Unit) {
        viewModel.runAtIo {
            viewModel.data.requestRecruitmentData(context, recruitmentId)
        }
    }

}

@Composable
fun EstraderScreen.Companion.UserSelectScreen(recruitmentId: Long, navigator: (String) -> Unit) =
    UserSelectScreenInternal(recruitmentId, navigator)