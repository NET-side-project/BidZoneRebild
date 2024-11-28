package kr.easw.bidzone.activity.newui

import WebViewExtractDataBackground
import WebViewScreen
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import android.content.Context
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.platform.LocalContext


@Composable
@Preview
fun ItemSearchScreen(redirector: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    Box(
        Modifier
            .background(AppColors.WHITE)
            .fillMaxSize()
    ) {
        Search(model)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Search(model: EstraderViewModel) {
    var saYear by remember { mutableStateOf("") }
    var saSer by remember { mutableStateOf("") }
    var jiwonNm by remember { mutableStateOf("") }
    var webUrl by remember { mutableStateOf<String?>(null) }
    var expanded by remember { mutableStateOf(false) }
    var extractedData by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    val courtNames = listOf(
        "서울중앙지방법원",
        "서울동부지방법원",
        "서울서부지방법원",
        "서울남부지방법원",
        "서울북부지방법원",
        "춘천지방법원",
        "원주지원",
        "강릉지원",
        "속초지원",
        "영월지원",
        "인천지방법원",
        "부천지원",
        "의정부지방법원",
        "고양지원",
        "남양주지원",
        "수원지방법원",
        "성남지원",
        "여주지원",
        "평택지원",
        "안산지원",
        "안양지원",
        "부산지방법원",
        "동부지원",
        "서부지원",
        "창원지방법원",
        "마산지원",
        "거창지원",
        "진주지원",
        "밀양지원",
        "통영지원",
        "울산지방법원",
        "광주지방법원",
        "목포지원",
        "장흥지원",
        "순천지원",
        "해남지원",
        "전주지방법원",
        "군산지원",
        "정읍지원",
        "남원지원",
        "제주지방법원",
        "대전지방법원",
        "공주지원",
        "논산지원",
        "서산지원",
        "천안지원",
        "홍성지원",
        "청주지방법원",
        "충주지원",
        "제천지원",
        "영동지원",
        "대구지방법원",
        "서부지원",
        "안동지원",
        "포항지원",
        "경주지원",
        "김천지원",
        "영덕지원",
        "상주지원",
        "의성지원"
    )

    if (webUrl == null) {
        Column {
            TextField(
                value = saYear,
                onValueChange = { saYear = it },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(AppColors.WHITE),
                singleLine = true,
                placeholder = {
                    Text(
                        "년도", fontSize = 12.sp, lineHeight = 12.sp, color = Color.Gray
                    )
                },
                textStyle = TextStyle.Default.copy(fontSize = 12.sp, lineHeight = 12.sp)
            )
            TextField(
                value = saSer,
                onValueChange = { saSer = it },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(AppColors.WHITE),
                singleLine = true,
                placeholder = {
                    Text(
                        "사건번호", fontSize = 12.sp, lineHeight = 12.sp, color = Color.Gray
                    )
                },
                textStyle = TextStyle.Default.copy(fontSize = 12.sp, lineHeight = 12.sp)
            )

            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                TextField(value = jiwonNm,
                    onValueChange = {
                        jiwonNm = it
//                        if (it.isNotEmpty()) {
//                            expanded = true 서울
//                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                    ),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    placeholder = {
                        Text(
                            "법원", fontSize = 12.sp, lineHeight = 12.sp, color = Color.Gray
                        )
                    },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) })
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    courtNames.filter { it.contains(jiwonNm, ignoreCase = true) }.forEach { court ->
                        DropdownMenuItem(onClick = {
                            jiwonNm = court
                            expanded = false
                        }, text = { Text(court) })
                    }
                }
            }


            IconButton(
                onClick = {
                    if (saYear.isNotBlank() && saSer.isNotBlank() && jiwonNm.isNotBlank()) {
                        webUrl = generateUrl(saYear, saSer, jiwonNm)
                    }
                },
                enabled = saYear.isNotBlank() && saSer.isNotBlank() && jiwonNm.isNotBlank(),
                modifier = Modifier.background(AppColors.WHITE)
            ) {
                Icon(Icons.Default.Search, "Search", Modifier.background(AppColors.WHITE))
            }

        }
    } else {
        WebViewExtractDataBackground(
            context = LocalContext.current,
            url = webUrl!!,
            onDataExtracted = { data ->            extractedData = data
            model.saveExtractedData(extractedData)
            Log.d("extractedData",model.extractedData.toString())
        })
    }
}




private fun generateUrl(saYear: String, saSer: String, jiwonNm: String): String {
    if (saYear.isBlank() || saSer.isBlank() || jiwonNm.isBlank()) {
        return ""
    }
    val saNo = "${saYear}01300${saSer}"

    val encodedJiwonNm = java.net.URLEncoder.encode(jiwonNm, "EUC-KR")

    return "https://www.courtauction.go.kr/RetrieveRealEstCarHvyMachineMulDetailInfo.laf?" +
            "jiwonNm=$encodedJiwonNm&saNo=$saNo" +
            "&_CUR_SRNID=PNO102014&_CUR_CMD=InitMulSrch.laf" +
            "&_SRCH_SRNID=PNO102001&_NEXT_CMD=%2FRetrieveRealEstCarHvyMachineMulDetailInfo.laf"
}

