package kr.easw.bidgaza.activity.newui

import WebViewExtractDataBackground
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.PopupProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidgaza.activity.newui.anchors.TopAnchor
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.ItemSearchData
import kr.easw.bidgaza.data.model.EstraderViewModel

@Composable
@Preview
fun ItemSearchScreen(redirector: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    Column(
        Modifier.background(AppColors.SoftBackground)
    ) {
        TopAnchor(
            redirector,
            onMenuToggle = {}
        )
        Column(
            Modifier
                .background(AppColors.SoftBackground)
                .fillMaxSize(),
        ) {
            Sogae()
            Search(redirector = redirector, model = model)
        }
    }
}

@Composable
fun Sogae() {
    Column(
        modifier = Modifier
            .padding(vertical = 24.dp, horizontal = 20.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "의뢰하실 경매 사건을",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.TextPrimary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "입력해주세요",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.AccentBlue
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Search(redirector: (String) -> Unit = {}, model: EstraderViewModel) {
    var saYear by remember { mutableStateOf("") }
    var saSer by remember { mutableStateOf("") }
    var jiwonNm by remember { mutableStateOf("") }
    var webUrl by remember { mutableStateOf<String?>(null) }
    var expanded by remember { mutableStateOf(false) }
    var showErrorDialog by remember { mutableStateOf(false) }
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

    if (showErrorDialog) {
        AlertDialog(
            onDismissRequest = { showErrorDialog = false },
            title = { Text(text = "오류", fontWeight = FontWeight.Bold) },
            text = { Text("없는 물건번호 입니다.", color = AppColors.TextSecondary) },
            confirmButton = {
                Button(
                    onClick = { showErrorDialog = false },
                    colors = ButtonDefaults.buttonColors(AppColors.AccentBlue)
                ) {
                    Text("확인", color = AppColors.WHITE)
                }
            },
            containerColor = AppColors.WHITE
        )
    }

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = AppColors.AccentBlue,
        unfocusedBorderColor = AppColors.DividerColor,
        focusedLabelColor = AppColors.AccentBlue,
        cursorColor = AppColors.AccentBlue,
        focusedContainerColor = AppColors.WHITE,
        unfocusedContainerColor = AppColors.WHITE
    )

    if (webUrl == null) {
        Card(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(20.dp),
                    spotColor = AppColors.ShadowColor
                ),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    text = "사건연도",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AppColors.TextPrimary
                )
                OutlinedTextField(
                    value = saYear,
                    onValueChange = { saYear = it },
                    colors = textFieldColors,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = {
                        Text(
                            "타경 앞의 4자리 숫자 예) 2021",
                            fontSize = 14.sp,
                            color = AppColors.TextMuted
                        )
                    }
                )

                Text(
                    text = "사건번호",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AppColors.TextPrimary
                )
                OutlinedTextField(
                    value = saSer,
                    onValueChange = { saSer = it },
                    colors = textFieldColors,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = {
                        Text(
                            "타경 뒤의 숫자 예) 12345",
                            fontSize = 14.sp,
                            color = AppColors.TextMuted
                        )
                    }
                )

                Text(
                    text = "관할법원",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AppColors.TextPrimary
                )
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = {
                    expanded = !expanded
                }) {
                    OutlinedTextField(
                        value = jiwonNm,
                        onValueChange = {
                            jiwonNm = it
                            expanded = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = textFieldColors,
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        placeholder = {
                            Text(
                                "법원을 입력해주세요",
                                fontSize = 14.sp,
                                color = AppColors.TextMuted
                            )
                        },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        }
                    )

                    val filteredCourtNames = courtNames.filter {
                        it.contains(jiwonNm, ignoreCase = true)
                    }

                    DropdownMenu(
                        expanded = expanded && filteredCourtNames.isNotEmpty(),
                        onDismissRequest = { expanded = false },
                        properties = PopupProperties(focusable = false)
                    ) {
                        filteredCourtNames.forEach { court ->
                            DropdownMenuItem(
                                text = { Text(court, color = AppColors.TextPrimary) },
                                onClick = {
                                    jiwonNm = court
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        if (saYear.isNotBlank() && saSer.isNotBlank() && jiwonNm.isNotBlank()) {
                            webUrl = generateUrl(saYear, saSer, jiwonNm)
                            Log.d("Generated URL", webUrl ?: "null")
                        }
                    },
                    enabled = saYear.isNotBlank() && saSer.isNotBlank() && jiwonNm.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.AccentBlue,
                        disabledContainerColor = AppColors.DividerColor
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        "사건조회",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AppColors.WHITE
                    )
                }
            }
        }
    } else {
        Box(modifier = Modifier.fillMaxSize()) {
            WebViewExtractDataBackground(context = LocalContext.current,
                url = webUrl!!,
                onDataExtracted = { data ->
                    if (data.isNotEmpty()) {
                        Log.d("서울서부지방법원", data.toString())

                        val itemSearchData = ItemSearchData(
                            caseNumber = data["caseNumber"] ?: "",
                            caseHandler = data["caseHandler"] ?: "",
                            auctionDate = data["auctionDate"] ?: "",
                            minimumPrice = data["minimumPrice"] ?: "",
                            appraisalValue = data["appraisalValue"] ?: "",
                            propertyType = data["propertyType"] ?: "",
                            propertyNote = data["propertyNote"] ?: "",
                            image = data["image"] ?: ""
                        )

                        model.saveItemSearchData(itemSearchData)
                        redirector("item_confirm")
                    } else {
                        Log.d("서울서부지방법원서울서부지방법원서울서부지방법원", "xxxxxxxx")
                        showErrorDialog = true
                        webUrl = null
                    }
                })
            Text(
                "데이터를 불러오는 중입니다.",
                color = AppColors.TextSecondary,
                modifier = Modifier
                    .align(Alignment.Center)
            )
        }
    }
}

private fun generateUrl(saYear: String, saSer: String, jiwonNm: String): String {
    if (saYear.isBlank() || saSer.isBlank() || jiwonNm.isBlank()) {
        return ""
    }
    val saNo = "${saYear}013${saSer.padStart(7, '0')}"
    val encodedJiwonNm = java.net.URLEncoder.encode(jiwonNm, "EUC-KR")

    return "https://www.courtauction.go.kr/RetrieveRealEstCarHvyMachineMulDetailInfo.laf?" + "jiwonNm=$encodedJiwonNm&saNo=$saNo" + "&_CUR_SRNID=PNO102014&_CUR_CMD=InitMulSrch.laf" + "&_SRCH_SRNID=PNO102001&_NEXT_CMD=%2FRetrieveRealEstCarHvyMachineMulDetailInfo.laf"
}
