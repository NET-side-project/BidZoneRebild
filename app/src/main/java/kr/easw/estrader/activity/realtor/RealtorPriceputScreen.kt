package kr.easw.estrader.activity.realtor

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.component.PriceInputPanel
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.containerContents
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

    AlignedColumn {
        val pricing = remember { mutableLongStateOf(0L) }

        EstraderScreen.Component.PriceInputPanel(pricing)

        Button(
            onClick = {
                navigator("realtorAwait")
            },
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


private fun applyToRecruitment(
    recruitmentId: Long,
    context: Context,
    offeringPrice: Long,
    model: EstraderViewModel,
    navigator: (String) -> Unit
) {
    model.data.applyRecruitment(context, recruitmentId, offeringPrice) {
        it.onLeft {
            Toast.makeText(context, "입찰에 실패했습니다.", Toast.LENGTH_SHORT).show()
            navigator("realtorAwait")
        }.onRight {
            navigator("realtorPdf")
        }
    }
}

@Composable
fun EstraderScreen.Companion.RealtorPriceInputScreen(
    recruitmentId: Long, navigator: (String) -> Unit = {}
) = RealtorPriceInputScreenInternal(recruitmentId, navigator = navigator)