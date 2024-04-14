package kr.easw.estrader.activity.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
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
fun UserDelegateDoneScreenInternal(
    navigator: UserScreenNavigator = {_, _ ->},
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    val dataReceived by model.recruitmentData.acquireLastData(context).observeAsState()
    if (dataReceived != null) {
        println("Updating to screen page")
        navigator("recruitmentResult/${dataReceived!!.id}", true)
    } else {
        UserDelegateDoneScreenLayout()
    }
}

@Composable
private fun UserDelegateDoneScreenLayout() {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR)
    ) {
        VerticalSpacer(100.dp)
        Icon(
            imageVector = Icons.Outlined.CheckCircle,
            contentDescription = "label",
            modifier = Modifier.size(128.dp),
            tint = AppColors.WHITE
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 10)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("대리위임이 \n완료 되었습니다!", 30.sp, AppColors.WHITE, FontWeight.ExtraBold)
        }
    }
}


@Composable
fun EstraderScreen.Companion.UserDelegateDoneScreen(navigator: UserScreenNavigator) =
    UserDelegateDoneScreenInternal(navigator)
