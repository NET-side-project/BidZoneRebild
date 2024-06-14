package kr.easw.estrader.activity.newui.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import kr.easw.estrader.R
import kr.easw.estrader.data.enumeration.NetworkCommunicationState
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.HorizontalAlignedColumn
import kr.easw.estrader.util.VerticalSpacer
import kr.easw.estrader.util.toastShort

@Composable
fun LoginOverlay(
    visible: Boolean,
    model: EstraderViewModel,
    loginAction: () -> Unit,
    closeAction: () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        Modifier
            .fillMaxSize()
            .background(Color.LightGray.copy(0.6f))
            .clickable(
                remember {
                    MutableInteractionSource()
                }, null
            ) {},
        enter = fadeIn(), exit = fadeOut(),
    ) {
        val context = LocalContext.current
        var loading by remember { mutableStateOf(false) }
        val id = remember {
            mutableStateOf("")
        }

        val pw =  remember {
            mutableStateOf("")
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Box(
                Modifier
                    .width(400.dp)
                    .height(500.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(Color.White)
                    .padding(20.dp),
            ) {
                IconButton(onClick = { closeAction() },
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

                    SignInUserNameField(idState = id, isLoading = loading)
                    SignInPasswordField(passwordState = pw, isLoading = loading)

                    VerticalSpacer(20.dp)

                    TextButton(onClick = {
                        loading = true
                        model.authenticator.processLogin(context, id.value, pw.value) {
                            it.onLeft { errorState ->
                                if (errorState == NetworkCommunicationState.NETWORK_FAILURE) {
                                    context.toastShort("서버와의 통신에 문제가 발생하였습니다.")
                                } else {
                                    context.toastShort("로그인에 실패하였습니다.")
                                }
                            }.onRight {
                                loginAction()
                            }
                            loading = false
                        }
                    }, Modifier.fillMaxWidth().padding(horizontal = 30.dp).background(Color.Blue.copy(0.8f)), shape = RoundedCornerShape(5.dp)) {
                        Text("로그인", color = Color.White)
                    }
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
