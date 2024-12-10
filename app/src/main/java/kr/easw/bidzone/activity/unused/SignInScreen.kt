package kr.easw.bidzone.activity.unused

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.runBlocking
import kr.easw.bidzone.R
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.animations.SpinningLoadingBar
import kr.easw.bidzone.activity.realtor.RealtorMainPanelActivity
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.util.HorizontalAlignedColumn
import kr.easw.bidzone.util.UserScreenNavigator
import kr.easw.bidzone.util.VerticalSpacer
import kr.easw.bidzone.util.WrappedText
import kr.easw.bidzone.util.containerContents
import kr.easw.bidzone.util.toastShort


@Composable
@Preview
fun SignInScreenInternal(navigator: UserScreenNavigator = { _, _ -> }, model: EstraderViewModel = viewModel()) {
    val context = LocalContext.current
    val isLoading = remember { mutableStateOf(false) }
    val isLoggedIn = remember { mutableStateOf(false) }
    HorizontalAlignedColumn(
        modifier = Modifier
            .background(Color(255, 255, 255))
            .fillMaxSize()
    ) {
        VerticalSpacer(30.dp)
        Image(
            painter = painterResource(id = R.drawable.bidgaza_logo),
            contentDescription = "Main Screen",
            modifier = Modifier
                .width(400.dp)
                .height(200.dp)
                .padding(30.dp)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SignInLoginBox(context, navigator, isLoading, model)
            SignInToolBar(navigator, isLoading)
        }
    }
}

@Composable
private fun SignInLoginBox(
    context: Context,
    navigator: UserScreenNavigator,
    loadingState: MutableState<Boolean>,
    model: EstraderViewModel
) {
    val idState = remember { mutableStateOf("") }
    val pwState = remember { mutableStateOf("") }
    val isLoading by loadingState
    SignInUserNameField(idState, isLoading)
    VerticalSpacer(16.dp)
    SignInPasswordField(pwState, isLoading)
    VerticalSpacer(16.dp)
    SignInButton(context, model, navigator, loadingState, idState, pwState)
}

@Composable
private fun SignInUserNameField(idState: MutableState<String>, isLoading: Boolean) {
    var id by idState
    OutlinedTextField(
        value = id,
        onValueChange = { id = it },
        label = { Text("ID") },
        singleLine = true,
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun SignInPasswordField(passwordState: MutableState<String>, isLoading: Boolean) {
    var pw by passwordState
    var passwordVisible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = pw,
        onValueChange = { pw = it },
        label = { Text("비밀번호") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        enabled = !isLoading,
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                    if (passwordVisible) "비밀번호 숨기기" else "비밀번호 보이기"
                )
            }
        },
    )
}

@Composable
private fun SignInButton(
    context: Context,
    model: EstraderViewModel,
    navigator: UserScreenNavigator,
    loadingState: MutableState<Boolean>,
    idState: State<String>,
    pwState: State<String>
) {
    val isLoading by loadingState
    Button(
        onClick = {
            processLogin(
                context, model, { route -> navigator(route, true) }, loadingState, idState.value, pwState.value
            )
        },
        enabled = !isLoading,
        modifier = Modifier.containerContents(),
        colors = ButtonDefaults.buttonColors(
            containerColor = AppColors.MAIN_COLOR, disabledContainerColor = AppColors.SUB_COLOR
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        LoginButtonBox(isLoading)
    }
}

@Composable
private fun LoginButtonBox(isLoading: Boolean) {
    Box(Modifier.containerContents()) {
        Box {
            WrappedText(
                Modifier.containerContents(), "로그인", 14.sp, Color.White, align = TextAlign.Center
            )
        }
        if (isLoading) {
            Box(
                Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd
            ) {
                EstraderScreen.Animation.SpinningLoadingBar(Modifier.size(24.dp), Color.White)
            }
        }
    }
}

@Composable
private fun SignInToolBar(navigator: UserScreenNavigator, loadingState: State<Boolean>) {
    val isLoading by loadingState
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(text = "회원가입", color = Color.Black, modifier = Modifier.clickable {
            if (!isLoading) navigator("signup", false)
        })
        Text(text = "아이디 찾기", color = Color.Black, modifier = Modifier.clickable {
            navigator("findId", false)
        })
        Text(text = "비밀번호 찾기", color = Color.Black, modifier = Modifier.clickable {
            navigator("findpw", false)
        })
    }
}

private fun processLogin(
    context: Context,
    model: EstraderViewModel,
    navigator: (String) -> Unit,
    loadingState: MutableState<Boolean>,
    id: String,
    pw: String
) {
    var isLoading by loadingState
    isLoading = true
    model.authenticator.processLogin(context, id, pw) {
        it.onLeft {
            isLoading = false
            context.toastShort("로그인에 실패하였습니다.")
        }.onRight { result ->
            runBlocking {
                model.dealerDataForContract.eraseLastData(context)
                model.recruitmentDataForContract.eraseLastData(context)
                model.contractDataForContract.eraseLastData(context)
            }
            if (result.isRealtor) {
                context.startActivity(Intent(context, RealtorMainPanelActivity::class.java))
            } else {
                context.startActivity(Intent(context, UserMainActivity::class.java))
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.SignInScreen(navigator: UserScreenNavigator) =
    SignInScreenInternal(navigator)