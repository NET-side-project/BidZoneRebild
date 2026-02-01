package kr.easw.bidgaza.activity.realtor

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kr.easw.bidgaza.activity.EstraderScreen
import kr.easw.bidgaza.activity.component.DebouncedButton
import kr.easw.bidgaza.activity.component.PriceInputPanel
import kr.easw.bidgaza.activity.user.component.TitleBarComponentInternal
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.AlignedColumn
import kr.easw.bidgaza.util.containerContents
import kr.easw.bidgaza.util.toastShort
import java.text.DecimalFormat


private val DIGIT_MAPPER = DecimalFormat("#,###원")
private val DIGITS = listOf(
    "1", "2", "3", "4", "5", "6", "7", "8", "9", "00", "0", null
)

@Composable
@Preview
fun RealtorPriceInputScreenInternal(
    recruitmentId: Long = 0L,
    navigator: (String) -> Unit = {},
    model: EstraderViewModel = viewModel()
) {
    Column(modifier = Modifier.fillMaxSize()){
        TitleBarComponentInternal()
        AlignedColumn(modifier = Modifier.padding(top = 200.dp)) {

            val context = LocalContext.current
            val priceState = remember { mutableLongStateOf(0L) }
            val pricing by priceState
            Text(text = "수수료 제안", fontSize = 20.sp, color = Color.Black)

            EstraderScreen.Component.PriceInputPanel(priceState)

            DebouncedButton(
                onClick = {
                    applyToRecruitment(
                        recruitmentId, context, pricing, model, navigator
                    )
                },
                modifier = Modifier
                    .containerContents()
                    .padding(20.dp),
                colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(text = "수수료 제안", fontSize = 20.sp, color = Color.White)
            }
        }
    }


}


private fun applyToRecruitment(
    recruitmentId: Long,
    context: Context,
    offeringPrice: Long,
    model: EstraderViewModel,
    navigator: (String) -> Unit
) {
    model.backend.realtor.applyRecruitment(context, recruitmentId, offeringPrice) {
        it.onLeft {
            context.toastShort("입찰에 실패했습니다.")
            navigator("realtorAwait")
        }.onRight {
            CoroutineScope(Dispatchers.IO).launch {
                model.dealerDataForContract.eraseLastData(context)
                model.contractDataForContract.eraseLastData(context)
            }
            context.toastShort("입찰에 참여하였습니다.\n제안자가 수락하는 대로, 알림이 도착합니다.")
            navigator("realtorWaitAccept")
        }
    }
}

@Composable
fun EstraderScreen.Companion.RealtorPriceInputScreen(
    recruitmentId: Long, navigator: (String) -> Unit = {}
) = RealtorPriceInputScreenInternal(recruitmentId, navigator = navigator)