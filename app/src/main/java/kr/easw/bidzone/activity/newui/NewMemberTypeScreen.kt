package kr.easw.bidzone.activity.newui

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.VerticalSpacer
import kr.easw.bidzone.util.WrappedText

@Composable
fun NewMemberTypeScreen(navigator: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    val context = LocalContext.current
    val isLoading = remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
        .fillMaxSize()
        .padding(20.dp)
    ) {
        IconButton(
            onClick = { navigator("back") },
            modifier = Modifier
                .align(Alignment.TopStart)
                .size(50.dp)
        ) {
            Icon(
                painter = rememberVectorPainter(image = Icons.AutoMirrored.Filled.ArrowBack),
                contentDescription = ""
            )
        }
        VerticalSpacer(30.dp)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            GoToButton(context, navigator = navigator, isLoading, model)
        }
    }
}

@Composable
private fun GoToButton(
    context: Context,
    navigator: (String) -> Unit = {},
    loadingState: MutableState<Boolean>,
    model: EstraderViewModel
) {
    val isLoading by loadingState
    WrappedText("가입할 회원 가입 유형을 선택해주세요.", 16.sp, weight = FontWeight.Bold, color = Color.Gray)
    VerticalSpacer(16.dp)
    UserButton(navigator, isLoading)
    VerticalSpacer(16.dp)
    TraderButton(navigator, isLoading)
    VerticalSpacer(16.dp)
}

@Composable
fun TraderButton(
    navigator: (String) -> Unit = {},
    isLoading: Boolean
) {
    Button(
        onClick = {
            if (!isLoading) navigator("trader_signup")
        },
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = AppColors.MAIN_COLOR, disabledContainerColor = AppColors.SUB_COLOR
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        Box(Modifier.fillMaxWidth()) {
            WrappedText(
                Modifier.fillMaxWidth(), "대리인 회원 가입", 16.sp, Color.White, align = TextAlign.Center
            )
        }
    }
}

@Composable
fun UserButton(
    navigator: (String) -> Unit = {},
    isLoading: Boolean,
) {
    Button(
        onClick = {
            if (!isLoading) navigator("user_signup")
        },
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = AppColors.MAIN_COLOR, disabledContainerColor = AppColors.SUB_COLOR
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        Box(Modifier.fillMaxWidth()) {
            WrappedText(
                Modifier.fillMaxWidth(), "사용자 회원 가입", 16.sp, Color.White, align = TextAlign.Center
            )
        }
    }
}