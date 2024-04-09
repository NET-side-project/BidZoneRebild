package kr.easw.estrader.activity.realtor

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.flow.map
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.DealerData
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.data.model.dataStore
import java.text.DecimalFormat


private val PADDING_ELEMENTS = 20.dp

private val format = DecimalFormat("#,###원")

@Composable
fun RealtorWaitScreenInternal(
    navigator: (String) -> Unit = {},
    viewModel: EstraderViewModel = viewModel()
) {

    val context = LocalContext.current
    val dataReceived by viewModel.dealerData.acquireLastData(context).observeAsState()
    val snapshot = dataReceived
    println("Snapshot: $snapshot")
    if (snapshot != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.colorMain),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 25.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .clickable {
                            navigator("realtorItemDetail/${snapshot.itemId}")
                        },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = snapshot.imageUrl, placeholder = rememberVectorPainter(
                                image = Icons.Outlined.Image
                            )
                        ),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(128.dp),
                    )
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        Text(
                            text = snapshot.caseId,
                            fontSize = 15.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = format.format(snapshot.offeringPrice),
                            fontSize = 15.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.Light,
                            textAlign = TextAlign.Start
                        )
                    }

                }

                Text(
                    text = "대리위임\n신청이 왔습니다.",
                    fontSize = 30.sp,
                    color = AppColors.white,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = PADDING_ELEMENTS)
                        .padding(top = PADDING_ELEMENTS * 10),
                    textAlign = TextAlign.Start
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "잠시만 기다려 주십시오",
                    fontSize = 15.sp,
                    color = AppColors.white,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = PADDING_ELEMENTS),
                    textAlign = TextAlign.Start
                )
            }
        }

    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppColors.colorMain),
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
                    text = "대리위임\n대기 중 입니다.",
                    fontSize = 30.sp,
                    color = AppColors.white,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = PADDING_ELEMENTS)
                        .padding(top = PADDING_ELEMENTS * 10),
                    textAlign = TextAlign.Start
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "잠시만 기다려 주십시오",
                    fontSize = 15.sp,
                    color = AppColors.white,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = PADDING_ELEMENTS),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}


//미리보기
@Composable
@Preview
fun RealtorWaitScreenInternalPreview() {
    RealtorWaitScreenInternal(
        navigator = {}
    )
}

@Composable
fun EstraderScreen.Companion.RealtorAwaitScreen(navigator: (String) -> Unit) {
    RealtorWaitScreenInternal(navigator)
}