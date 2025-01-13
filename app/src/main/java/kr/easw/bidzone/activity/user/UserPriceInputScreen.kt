package kr.easw.bidzone.activity.user

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.component.DebouncedButton
import kr.easw.bidzone.activity.component.PriceInputPanel
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.AlignedColumn
import kr.easw.bidzone.util.HorizontalAlignedColumn
import kr.easw.bidzone.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidzone.util.UserScreenNavigator
import kr.easw.bidzone.util.containerContents
import kr.easw.bidzone.util.toastShort


@Composable
@Preview
fun UserPriceInputScreenInternal(
    itemId: Long = 0L,
    navigator: UserScreenNavigator = { _, _ -> },
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    AlignedColumn(modifier = Modifier.fillMaxSize()) {
        val pricingState = remember { mutableLongStateOf(0L) }
        val pricing by pricingState
        HorizontalAlignedColumn {
            Text(
                text = "입찰 신청 가격",
                fontSize = 20.sp,
                color = Color.Black,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = REGULAR_ELEMENT_PADDING * 3),
                textAlign = TextAlign.Center
            )
            EstraderScreen.Component.PriceInputPanel(pricingState)

            DebouncedButton(
                onClick = { onRequestRecruitment(context, model, navigator, itemId, pricing) },
                modifier = Modifier
                    .containerContents()
                    .padding(20.dp),
                colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(text = "위임 신청", fontSize = 20.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.UserPriceInputScreen(itemId: Long, navigator: UserScreenNavigator) =
    UserPriceInputScreenInternal(itemId, navigator = navigator)

private fun onRequestRecruitment(
    context: Context,
    model: EstraderViewModel,
    navigator: UserScreenNavigator,
    itemId: Long,
    pricing: Long
) {
    model.backend.client.requestRecruitmentTo(context, itemId, pricing) { result ->
        result.onLeft {
            context.toastShort("입찰 신청에 실패했습니다.")
            (context as? Activity)?.finish()
        }.onRight { recruitmentId ->
            navigator("await/${recruitmentId}", false)
        }
    }
}
