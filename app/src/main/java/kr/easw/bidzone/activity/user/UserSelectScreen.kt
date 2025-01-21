package kr.easw.bidzone.activity.user

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.component.CustomAlertDialog
import kr.easw.bidzone.activity.component.debouncedClickable
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.data.requests.EstateDetail
import kr.easw.bidzone.data.requests.RecruitmentDetail
import kr.easw.bidzone.util.AlignedColumn
import kr.easw.bidzone.util.PRICE_FORMAT
import kr.easw.bidzone.util.UserScreenNavigator
import kr.easw.bidzone.util.VerticalAlignedColumn
import kr.easw.bidzone.util.WrappedText
import kr.easw.bidzone.util.toastShort

@Composable
@Preview
fun UserSelectScreenInternal(
    recruitmentId: Long = 0L,
    navigator: UserScreenNavigator = { _, _ -> },
    model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    var items by remember {
        mutableStateOf<RecruitmentDetail?>(null)
    }
    var itemData by remember {
        mutableStateOf<EstateDetail?>(null)
    }
    LaunchedEffect(Unit) {
        model.taskManager.runAtIo {
            model.backend.shared.requestRecruitmentData(context, recruitmentId) { it ->
                it.onRight {
                    items = it.detail
                    model.backend.opened.requestDataById(context, it.detail.itemId) { response ->
                        response.onRight { data ->
                            itemData = data
                        }
                    }
                }
            }
        }
    }

    // Retrieve the current Activity
    val activity = LocalContext.current as? Activity

    // State to control whether the confirmation dialog is shown.
    var showExitDialog by remember { mutableStateOf(false) }

    // Handle the back button press to show the exit confirmation dialog.
    BackHandler {
        showExitDialog = true
    }

    // Show an AlertDialog if the user pressed the back button.
    if (showExitDialog) {
        CustomAlertDialog(
            text = "Are you sure you want to exit the app?",
            onClickConfirm = { activity?.finish() },
            onClickCancel = { showExitDialog = false }
        )
    }

    if (items == null || itemData == null) {
        AlignedColumn {
            WrappedText("데이터 불러오는 중...", 20.sp, weight = FontWeight.Bold)
        }
        return
    }
    Column(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(25.dp)

        ) {
            WrappedText("사건 번호: ${itemData!!.summary.caseNumber}", 20.sp, weight = FontWeight.Bold)
            WrappedText("관할 법원: ${itemData!!.summary.court}", 20.sp, weight = FontWeight.Bold)
            WrappedText("유저가 입력한 가격: ${PRICE_FORMAT.format(items!!.offeringPrice)}", 20.sp, weight = FontWeight.Bold)
            WrappedText("입찰 대리를 희망(신청)한 대리인 리스트", 20.sp, weight = FontWeight.Bold)
        }


        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            val cacheSnapshot = items ?: // TODO : 로딩 중 화면 추가하기
            return
            for (target in cacheSnapshot.member) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 25.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .debouncedClickable {
                            model.backend.client.requestContractComplete(
                                context,
                                recruitmentId,
                                target.applicantId
                            ) {
                                it
                                    .onLeft {
                                        println("Failed, navigating to home")
                                        context.toastShort("서버 오류로 인해 계약에 실패하였습니다.")
                                        (context as? Activity)?.finish()

                                    }
                                    .onRight {
                                        println("Complete, navigating to contractComplete")
                                        context.toastShort("계약이 완료되었습니다.")
                                        navigator("contractComplete", false)
                                    }
                            }
                        },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = target.photo, placeholder = rememberVectorPainter(
                                image = Icons.Outlined.Image
                            )
                        ),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(128.dp),
                    )
                    VerticalAlignedColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        WrappedText(target.userId, 15.sp, weight = FontWeight.Bold)
                        WrappedText("수수료 : ${PRICE_FORMAT.format(target.offeringPrice)}", 15.sp, weight = FontWeight.Light)
                    }
                }
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.UserSelectScreen(
    recruitmentId: Long, navigator: UserScreenNavigator
) = UserSelectScreenInternal(recruitmentId, navigator)