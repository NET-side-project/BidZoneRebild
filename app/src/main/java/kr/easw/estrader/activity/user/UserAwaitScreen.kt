package kr.easw.estrader.activity.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.FilledRow
import kr.easw.estrader.util.HorizontalSpacer
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.UserScreenNavigator
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.WrappedText


@Composable
@Preview
fun UserAwaitScreenInternal(
    navigator: UserScreenNavigator = { _, _ -> },
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    val dataReceived by model.recruitmentData.acquireLastData(context).observeAsState()
    var counter by remember { mutableStateOf(10) }

// LaunchedEffect로 데이터 수신 여부를 확인하고, 데이터가 수신 안되면 10초 동안 카운터 진행
    LaunchedEffect(Unit) {
        if (dataReceived == null) {
            while (counter > 0) {
                delay(1000)
                counter -= 1
            }
            if (counter == 0) {
                navigator("confirmScreen", true)
            }
        }
    }

    if (dataReceived != null) {
        println("Updating to screen page")
        navigator("recruitmentResult/${dataReceived!!.id}", true)
    } else {
        UserAwaitScreenLayout(counter)
    }
}

@Composable
private fun UserAwaitScreenLayout(counter: Int) {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR)
    ) {
        VerticalSpacer(100.dp)
        Icon(
            imageVector = Icons.Outlined.AccountBox,
            contentDescription = "label",
            modifier = Modifier.size(128.dp),
            tint = AppColors.WHITE
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 10)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("대리인을 찾는 중\n입니다.", 30.sp, AppColors.WHITE, FontWeight.ExtraBold)
        }
        VerticalSpacer(16.dp)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("잠시만 기다려 주십시오", 15.sp, AppColors.WHITE, FontWeight.ExtraBold)
        }
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("$counter 초 후에 목록 화면으로 돌아갑니다.", 15.sp, AppColors.WHITE, FontWeight.ExtraBold)
        }
    }
}


@Composable
fun EstraderScreen.Companion.UserAwaitScreen(navigator: UserScreenNavigator) =
    UserAwaitScreenInternal(navigator)
