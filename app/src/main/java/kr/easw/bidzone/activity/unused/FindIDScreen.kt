package kr.easw.bidzone.activity.unused

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.HorizontalAlignedColumn
import kr.easw.bidzone.util.VerticalSpacer
import kr.easw.bidzone.util.WrappedText

@Preview
@Composable
fun FindIDScreenInternal(    navigator: (String) -> Unit = {}
                             , model: EstraderViewModel = viewModel()) {
    val context = LocalContext.current
    val isLoading = remember { mutableStateOf(false) }
    HorizontalAlignedColumn(
        modifier = Modifier
            .background(Color(255, 255, 255))
            .fillMaxSize()
    ) {
        VerticalSpacer(30.dp)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FindIDBox(context, navigator = navigator, isLoading, model)
        }
    }
}

@Composable
private fun FindIDBox(
    context: Context,
    navigator: (String) -> Unit = {},
    loadingState: MutableState<Boolean>,
    model: EstraderViewModel
) {
    val nameState = remember { mutableStateOf("") }
    val phoneState = remember { mutableStateOf("") }
    val isLoading by loadingState
    WrappedText("회원가입시 입력한 정보를 적어주세요", 16.sp, weight = FontWeight.Bold, color = Color.Gray)

    FindIDNameField(nameState, isLoading)
    VerticalSpacer(16.dp)
    FindIDPhoneField(phoneState, isLoading)
    VerticalSpacer(16.dp)
    FindIDButton(context, model, navigator = navigator, loadingState, nameState, phoneState)
}

@Composable
private fun FindIDNameField(nameState: MutableState<String>, isLoading: Boolean) {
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
private fun FindIDPhoneField(phoneState: MutableState<String>, isLoading: Boolean) {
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
private fun FindIDButton(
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
                Modifier.fillMaxWidth(), "아이디 찾기", 16.sp, Color.White, align = TextAlign.Center
            )
        }
    }
}

@Composable
fun EstraderScreen.Companion.FindIDScreen(navigator: (String) -> Unit) =
    FindIDScreenInternal(navigator = navigator)
