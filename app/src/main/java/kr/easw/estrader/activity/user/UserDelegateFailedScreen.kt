package kr.easw.estrader.activity.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.RemoveCircleOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import kr.easw.estrader.util.containerContents


@Composable
@Preview
fun UserDelegateFailedScreenInternal(
    navigator: UserScreenNavigator = {_, _ ->},
    model: EstraderViewModel = viewModel()
) {
    UserDelegateFailedScreenLayout(navigator)
}

@Composable
private fun UserDelegateFailedScreenLayout(navigator: UserScreenNavigator = {_, _ ->}) {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.MAIN_COLOR)
    ) {
        VerticalSpacer(100.dp)
        Icon(
            imageVector = Icons.Outlined.RemoveCircleOutline,
            contentDescription = "label",
            modifier = Modifier.size(128.dp),
            tint = AppColors.WHITE
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 10)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("대리 위임에\n실패하였습니다.", 30.sp, AppColors.WHITE, FontWeight.ExtraBold)
        }
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 2)

        Button(modifier = Modifier.containerContents().padding(horizontal = 30.dp), colors = ButtonDefaults.buttonColors(
            AppColors.MAIN_COLOR_BUTTON
        ), shape = RoundedCornerShape(10.dp), onClick = { navigator("home", true) }) {
            WrappedText("돌아가기", 20.sp, Color.White, weight = FontWeight.ExtraBold)
        }
    }
}


@Composable
fun EstraderScreen.Companion.UserDelegateFailedScreen(navigator: UserScreenNavigator) =
    UserDelegateFailedScreenInternal(navigator)
