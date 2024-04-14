package kr.easw.estrader.activity.user

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.VerticalAlignedColumn
import kr.easw.estrader.util.WrappedText

@Composable
@Preview
fun UserSelectScreenInternal(
    recruitmentId: Long = 0L,
    navigator: UserScreenNavigator = { _, _ -> },
    viewModel: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.runAtIo {
            viewModel.data.requestRecruitmentData(context, recruitmentId)
        }
    }
    Column(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(25.dp)

        ) {
            WrappedText("사건 번호: ", 32.sp, weight = FontWeight.Bold)
            WrappedText("관할 법원: ", 32.sp, weight = FontWeight.Bold)
            WrappedText("유저가 입력한 가격: ", 32.sp, weight = FontWeight.Bold)
            WrappedText("입찰 대리를 희망(신청)한 대리인 리스트", 20.sp, weight = FontWeight.Bold)
        }


        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            val items by viewModel.data.recruitmentData.observeAsState()
            val cacheSnapshot = items ?: // TODO : 로딩 중 화면 추가하기
            return
            for (target in cacheSnapshot.member) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 25.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .clickable {
                            navigator("itemDetail/${target}", true)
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
                    VerticalAlignedColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        WrappedText(target.userId, 15.sp, weight = FontWeight.Bold)
                        WrappedText("수수료 : ${target.userId}", 15.sp, weight = FontWeight.Light)
                    }
                }
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.UserSelectScreen(
    recruitmentId: Long, navigator: UserScreenNavigator
) = UserSelectScreenInternal(recruitmentId, navigator)