package kr.easw.estrader.activity.user

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.REGULAR_ELEMENT_PADDING
import kr.easw.estrader.util.defaultColumn
import kr.easw.estrader.util.observeOnce

@Composable
@Preview
fun UserMatchScreenInternal(
    navigator: (String) -> Unit = {},
    model: EstraderViewModel = viewModel()
) {

    val context = LocalContext.current
    val lifeCycle = LocalLifecycleOwner.current
    val dataReceived by model.recruitmentData.acquireLastData(context).observeAsState()
    if(dataReceived != null) {
        println("Updating to screen page")
        navigator("recruitmentResult/${dataReceived!!.id}")
    } else {
        UserMatchScreenLayout()
    }
}

@Composable
private fun UserMatchScreenLayout() {
    Box(
        modifier = Modifier.defaultColumn(0, AppColors.colorMain),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.AccountBox,
                contentDescription = "label",
                modifier = Modifier.size(128.dp),
                tint = AppColors.white
            )

            Text(
                text = "대리인을 찾는 중\n입니다. ",
                fontSize = 30.sp,
                color = AppColors.white,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = REGULAR_ELEMENT_PADDING)
                    .padding(top = REGULAR_ELEMENT_PADDING * 10),
                textAlign = TextAlign.Start,

                )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "잠시만 기다려 주십시오",
                fontSize = 15.sp,
                color = AppColors.white,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = REGULAR_ELEMENT_PADDING),
                textAlign = TextAlign.Start
            )

        }
    }
}


@Composable
fun EstraderScreen.Companion.UserMatchScreen(navigator: (String) -> Unit) =
    UserMatchScreenInternal(navigator)
