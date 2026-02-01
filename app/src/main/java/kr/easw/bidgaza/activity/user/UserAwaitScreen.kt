package kr.easw.bidgaza.activity.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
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
import kotlinx.coroutines.isActive
import kr.easw.bidgaza.activity.EstraderScreen
import kr.easw.bidgaza.activity.animations.PingingLoadingIcon
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.RecruitmentStorage
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.AlignedColumn
import kr.easw.bidgaza.util.FilledRow
import kr.easw.bidgaza.util.HorizontalSpacer
import kr.easw.bidgaza.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidgaza.util.UserScreenNavigator
import kr.easw.bidgaza.util.VerticalSpacer
import kr.easw.bidgaza.util.WrappedText


@Composable
@Preview
fun UserAwaitScreenInternal(
    recruitmentId: Long = 0L, navigator: UserScreenNavigator = { _, _ -> }, model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    var count by remember { mutableIntStateOf(0) }
    val dataReceived by model.recruitmentDataForContract.acquireLastData(context).observeAsState()
    var lastData by remember { mutableStateOf<RecruitmentStorage.RecruitmentData?>(null) }
    var leftTime by remember { mutableIntStateOf(60) }
    if (dataReceived != null && lastData != dataReceived) {
        count += 1
        lastData = dataReceived
    }
    UserAwaitScreenLayout(count, leftTime)
    LaunchedEffect(recruitmentId) {
        model.recruitmentDataForContract.eraseLastData(context)
        count = 0
        try {
            while (leftTime > 0 && isActive) {
                delay(1000L)
                leftTime -= 1
            }
            if (isActive) {
                if (count == 0) {
//                    navigator("contractFailed", false)
                    navigator("confirmScreen/${recruitmentId}", false)
                } else {
                    navigator("recruitmentResult/${dataReceived!!.id}", true)
                }
            }
        } catch (e: Exception) {
            // Coroutine was cancelled, cleanup if needed
        }
    }
}

@Composable
private fun UserAwaitScreenLayout(count: Int, leftTime: Int) {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.WHITE)
    ) {
        EstraderScreen.Animation.PingingLoadingIcon(Modifier.size(256.dp), AppColors.MAIN_COLOR, 10f)
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 3)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("대리인을 찾는 중\n입니다.", 30.sp, AppColors.MAIN_COLOR, FontWeight.ExtraBold)
        }
        VerticalSpacer(16.dp)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("${count}명의 중개사를 찾았습니다.", 15.sp, AppColors.MAIN_COLOR, FontWeight.ExtraBold)
        }
        VerticalSpacer(16.dp)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText(leftTime.asTime(), 15.sp, AppColors.MAIN_COLOR, FontWeight.ExtraBold)
        }

    }
}

private fun Int.asTime(): String {
    val minutes = this / 60
    val seconds = this % 60
    return "%02d : %02d".format(minutes, seconds)
}

@Composable
fun EstraderScreen.Companion.UserAwaitScreen(recruitmentId: Long, navigator: UserScreenNavigator) =
    UserAwaitScreenInternal(recruitmentId, navigator)


