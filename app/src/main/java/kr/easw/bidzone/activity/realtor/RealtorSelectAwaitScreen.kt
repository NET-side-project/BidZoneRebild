package kr.easw.bidzone.activity.realtor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.animations.PingingLoadingIcon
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
fun RealtorSelectAwaitScreenInternal(
    navigator: (String) -> Unit = {},
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    val contractReceived by model.contractDataForContract.acquireLastData(context).observeAsState()
    val contract = contractReceived
    if (contract != null) {
        if (contract.isSuccess)
            navigator("realtorContractComplete")
        else
            navigator("realtorContractFailed")
    } else {
        RealtorSelectAwaitScreenLayout(navigator)
    }
}

@Composable
private fun RealtorSelectAwaitScreenLayout(navigator: (String) -> Unit) {
    AlignedColumn(
        Modifier
            .fillMaxSize()
            .background(AppColors.WHITE)
    ) {
        VerticalSpacer(100.dp)
        EstraderScreen.Animation.PingingLoadingIcon(Modifier.size(256.dp), AppColors.MAIN_COLOR, 10f)
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 10)
        FilledRow {
            HorizontalSpacer(REGULAR_ELEMENT_PADDING)
            WrappedText("신청인의 수락을\n기다리는 중입니다.", 30.sp, AppColors.MAIN_COLOR, FontWeight.ExtraBold)
        }
        VerticalSpacer(REGULAR_ELEMENT_PADDING * 2)

        DebouncedButton(modifier = Modifier
            .containerContents()
            .padding(horizontal = 30.dp),
            colors = ButtonDefaults.buttonColors(
                AppColors.MAIN_COLOR_BUTTON
            ),
            shape = RoundedCornerShape(10.dp),
            onClick = { navigator("realtorAwait") }) {
            WrappedText("메인화면가기", 20.sp, AppColors.MAIN_COLOR, weight = FontWeight.ExtraBold)
        }
    }
}


@Composable
fun EstraderScreen.Companion.RealtorSelectAwaitScreen(navigator: (String) -> Unit) =
    RealtorSelectAwaitScreenInternal(navigator)
