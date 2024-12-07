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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun NewFindPWScreen(navigator: (String) -> Unit, model: EstraderViewModel = viewModel()) {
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
            FindIDBox(context, navigator = navigator, isLoading, model)
        }
    }
}

@Composable
private fun FindIDBox(
    context: Context,
    navigator: (String) -> Unit,
    loadingState: MutableState<Boolean>,
    model: EstraderViewModel
) {
    val nameState = remember { mutableStateOf("") }
    val phoneState = remember { mutableStateOf("") }
    val isLoading by loadingState
    WrappedText("회원가입시 입력한 정보를 적어주세요", 16.sp, weight = FontWeight.Bold, color = Color.Gray)

    FindPWNameField(nameState, isLoading)
    VerticalSpacer(16.dp)
    FindPWPhoneField(phoneState, isLoading)
    VerticalSpacer(16.dp)
    FindPWIDField(phoneState, isLoading)
    VerticalSpacer(16.dp)
    FindPWButton(context, model, navigator, loadingState, nameState, phoneState)
}

@Composable
private fun FindPWNameField(nameState: MutableState<String>, isLoading: Boolean) {
    var name by nameState
    OutlinedTextField(
        value = name,
        onValueChange = { name = it },
        label = { Text("이름") },
        singleLine = true,
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun FindPWPhoneField(phoneState: MutableState<String>, isLoading: Boolean) {
    var phone by phoneState
    OutlinedTextField(
        value = phone,
        onValueChange = { phone = it },
        label = { Text("전화번호") },
        singleLine = true,
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth()
    )
}
@Composable
private fun FindPWIDField(phoneState: MutableState<String>, isLoading: Boolean) {
    var phone by phoneState
    OutlinedTextField(
        value = phone,
        onValueChange = { phone = it },
        label = { Text("전화번호") },
        singleLine = true,
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun FindPWButton(
    context: Context,
    model: EstraderViewModel,
    navigator: (String) -> Unit,
    loadingState: MutableState<Boolean>,
    nameState: State<String>,
    phoneState: State<String>
) {
    val isLoading by loadingState
    Button(
        onClick = {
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
                Modifier.fillMaxWidth(), "비밀번호 찾기", 16.sp, Color.White, align = TextAlign.Center
            )
        }
    }
}