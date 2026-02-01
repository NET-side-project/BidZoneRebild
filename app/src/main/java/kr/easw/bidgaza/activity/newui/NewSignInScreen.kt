package kr.easw.bidgaza.activity.newui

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
    val id = remember { mutableStateOf("") }
    val pw = remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.SoftBackground),
        contentAlignment = Alignment.Center
    ) {
        // Back button
        Box(
            modifier = Modifier
                .padding(16.dp)
                .size(40.dp)
                .align(Alignment.TopStart)
                .clip(CircleShape)
                .background(AppColors.WHITE)
                .clickable { navigator("back") },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = rememberVectorPainter(image = Icons.AutoMirrored.Filled.ArrowBack),
                contentDescription = "뒤로가기",
                tint = AppColors.TextPrimary,
                modifier = Modifier.size(20.dp)
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(24.dp),
                    spotColor = AppColors.ShadowColor
                ),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.WHITE)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_with_text),
                    contentDescription = "",
                    modifier = Modifier.height(50.dp),
                    contentScale = ContentScale.Fit
                )

                VerticalSpacer(32.dp)

                Text(
                    "로그인",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.TextPrimary
                )

                VerticalSpacer(8.dp)

                Text(
                    "계정에 로그인하세요",
                    fontSize = 14.sp,
                    color = AppColors.TextSecondary
                )

                VerticalSpacer(28.dp)

                SignInUserNameField(idState = id, isLoading = loading.value)
                VerticalSpacer(16.dp)
                SignInPasswordField(passwordState = pw, isLoading = loading.value)

                VerticalSpacer(28.dp)

                Button(
                    onClick = {
                        loading.value = true
                        model.authenticator.processLogin(context, id.value, pw.value) {
                            it.onLeft { errorState ->
                                if (errorState == NetworkCommunicationState.NETWORK_FAILURE) {
                                    context.toastShort("서버와의 통신에 문제가 발생하였습니다.")
                                } else {
                                    context.toastShort("로그인에 실패하였습니다.")
                                }
                            }.onRight { response ->
                                if (response.isRealtor) {
                                    navigatorAndPopUp("trader")
                                } else {
                                    navigatorAndPopUp("home")
                                }
                            }
                            loading.value = false
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.AccentBlue
                    )
                ) {
                    Text(
                        "로그인",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AppColors.WHITE
                    )
                }

                VerticalSpacer(20.dp)

                SignInToolBar(navigator, loading)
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
        label = { Text("아이디", color = AppColors.TextSecondary) },
        singleLine = true,
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AppColors.AccentBlue,
            unfocusedBorderColor = AppColors.DividerColor,
            focusedLabelColor = AppColors.AccentBlue,
            cursorColor = AppColors.AccentBlue
        )
    )
}

@Composable
private fun SignInPasswordField(passwordState: MutableState<String>, isLoading: Boolean) {
    var pw by passwordState
    var passwordVisible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = pw,
        onValueChange = { pw = it },
        label = { Text("비밀번호", color = AppColors.TextSecondary) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        enabled = !isLoading,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AppColors.AccentBlue,
            unfocusedBorderColor = AppColors.DividerColor,
            focusedLabelColor = AppColors.AccentBlue,
            cursorColor = AppColors.AccentBlue
        ),
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable { passwordVisible = !passwordVisible },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                    contentDescription = if (passwordVisible) "비밀번호 숨기기" else "비밀번호 보이기",
                    tint = AppColors.TextSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    )
}

@Composable
private fun SignInToolBar(navigator: (String) -> Unit, loadingState: State<Boolean>) {
    val isLoading by loadingState
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "계정이 없으신가요?",
            color = AppColors.TextSecondary,
            fontSize = 14.sp
        )
        Text(
            text = " 회원가입",
            color = AppColors.AccentBlue,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.clickable {
                if (!isLoading) navigator("member_type")
            }
        )
    }
}