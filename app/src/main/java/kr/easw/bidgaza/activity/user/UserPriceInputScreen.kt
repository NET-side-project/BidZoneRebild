package kr.easw.bidgaza.activity.user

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
import kr.easw.bidgaza.activity.EstraderScreen
import kr.easw.bidgaza.activity.component.DebouncedButton
import kr.easw.bidgaza.activity.component.PriceInputPanel
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.AlignedColumn
import kr.easw.bidgaza.util.HorizontalAlignedColumn
import kr.easw.bidgaza.util.REGULAR_ELEMENT_PADDING
import kr.easw.bidgaza.util.UserScreenNavigator
import kr.easw.bidgaza.util.containerContents
import kr.easw.bidgaza.util.toastShort


@Composable
@Preview
fun UserPriceInputScreenInternal(
    itemId: Long = 0L,
    navigator: UserScreenNavigator = { _, _ -> },
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    AlignedColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        val pricingState = remember { mutableLongStateOf(0L) }
        val pricing by pricingState
        
        // 헤더
        Text(
            text = "입찰 가격 입력",
            fontSize = 22.sp,
            color = Color(0xFF1A1A1A),
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 20.dp),
            textAlign = TextAlign.Center
        )
        
        // 가격 입력 패널
        HorizontalAlignedColumn(modifier = Modifier.weight(1f)) {
            EstraderScreen.Component.PriceInputPanel(pricingState)
        }

        // 하단 버튼
        DebouncedButton(
            onClick = { onRequestRecruitment(context, model, navigator, itemId, pricing) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp),
            colors = ButtonDefaults.buttonColors(Color(0xFF424CFF)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "위임 신청",
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 4.dp)
            )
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
