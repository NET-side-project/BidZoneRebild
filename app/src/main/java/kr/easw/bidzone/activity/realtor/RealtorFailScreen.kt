package kr.easw.bidzone.activity.realtor

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RemoveCircleOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.component.DebouncedButton
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.AlignedColumn
import kr.easw.bidzone.util.FilledRow
import kr.easw.bidzone.util.HorizontalSpacer
import kr.easw.bidzone.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidzone.util.VerticalSpacer
import kr.easw.bidzone.util.WrappedText
import kr.easw.bidzone.util.containerContents


@Composable
@Preview
fun RealtorFailScreenInternal(
    navigator: (String) -> Unit = {},
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    RealtorFailScreenLayout(context, navigator)
}

@Composable
private fun RealtorFailScreenLayout(context: Context, navigator: (String) -> Unit) {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.WHITE)
    ) {
        VerticalSpacer(100.dp)

        Icon(
            imageVector = Icons.Outlined.RemoveCircleOutline,
            contentDescription = "label",
            modifier = Modifier.size(128.dp),
            tint = AppColors.MAIN_COLOR
        )
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 10)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("제안하신 수수료 제안을\n선택하지 않았습니다.", 30.sp, AppColors.MAIN_COLOR, FontWeight.ExtraBold)
        }
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 2)

        DebouncedButton(modifier = Modifier.containerContents().padding(horizontal = 30.dp), colors = ButtonDefaults.buttonColors(
            AppColors.MAIN_COLOR_BUTTON
        ), shape = RoundedCornerShape(10.dp), onClick = { (context as? Activity)?.finish() }) {
            WrappedText("돌아가기", 20.sp, AppColors.WHITE, weight = FontWeight.ExtraBold)
        }
    }
}


@Composable
fun EstraderScreen.Companion.RealtorFailScreen(navigator: (String) -> Unit) =
    RealtorFailScreenInternal(navigator)
