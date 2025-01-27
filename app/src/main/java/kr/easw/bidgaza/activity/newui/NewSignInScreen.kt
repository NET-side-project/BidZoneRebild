package kr.easw.bidgaza.activity.newui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidgaza.R
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.enumeration.NetworkCommunicationState
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.util.AlignedColumn
import kr.easw.bidgaza.util.VerticalSpacer
import kr.easw.bidgaza.util.toastShort

@Composable
fun NewSignInScreen(
    navigator: (String) -> Unit = {}, navigatorAndPopUp: (String) -> Unit = {}, model: EstraderViewModel = viewModel()
) {
    val context = LocalContext.current
    val loading = remember { mutableStateOf(false) }
    val id = remember {
        mutableStateOf("")
    }

    val pw =  remember {
        mutableStateOf("")
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Box(
            Modifier
                .fillMaxWidth()
                .padding(20.dp),
        ) {
            IconButton(onClick = { navigator("back") },
                Modifier
                    .align(Alignment.TopStart)
                    .size(50.dp)) {
                Icon(
                    painter = rememberVectorPainter(image = Icons.AutoMirrored.Filled.ArrowBack),
                    contentDescription = ""
                )
            }
            AlignedColumn(Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = R.drawable.logo_with_text),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp),
                    contentScale = ContentScale.Fit
                )

                VerticalSpacer(20.dp)

                SignInUserNameField(idState = id, isLoading = loading.value)
                SignInPasswordField(passwordState = pw, isLoading = loading.value)
                VerticalSpacer(20.dp)
                SignInToolBar(navigator, loading)
                VerticalSpacer(20.dp)

                TextButton(onClick = {
                    loading.value = true
                    model.authenticator.processLogin(context, id.value, pw.value) {
                        it.onLeft { errorState ->
                            if (errorState == NetworkCommunicationState.NETWORK_FAILURE) {
                                context.toastShort("서버와의 통신에 문제가 발생하였습니다.")
                            } else {
                                context.toastShort("로그인에 실패하였습니다.")
                            }
                        }.onRight { response ->
                            if(response.isRealtor) {
                                navigatorAndPopUp("trader")
                            } else {
                                navigatorAndPopUp("home")
                            }
                        }
                        loading.value = false
                    }
                }, Modifier.fillMaxWidth().padding(horizontal = 30.dp).background(AppColors.MAIN_COLOR.copy(0.8f)), shape = RoundedCornerShape(5.dp)) {
                    Text("로그인", color = AppColors.WHITE)
                }
            }
        }
    }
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
        modifier = Modifier.fillMaxWidth().padding(horizontal = 30.dp)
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
        modifier = Modifier.fillMaxWidth().padding(horizontal = 30.dp),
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
private fun SignInToolBar(navigator: (String) -> Unit, loadingState: State<Boolean>) {
    val isLoading by loadingState
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(text = "회원가입", color = AppColors.BLACK, modifier = Modifier.clickable {
            if (!isLoading) navigator("member_type")
        })
//        Text(text = "아이디 찾기", color = AppColors.BLACK, modifier = Modifier.clickable {
//            if (!isLoading) navigator("findId")
//        })
//        Text(text = "비밀번호 찾기", color = AppColors.BLACK, modifier = Modifier.clickable {
//            if (!isLoading) navigator("findpw")
//        })
    }
}