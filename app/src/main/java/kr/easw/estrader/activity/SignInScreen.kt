package kr.easw.estrader.activity

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.runBlocking
import kr.easw.estrader.R
import kr.easw.estrader.data.AppColors
import kr.easw.estrader.data.model.EstraderViewModel


@Composable
@Preview
fun SignInScreenInternal(navigator: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    val owner = LocalLifecycleOwner.current
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .background(Color(255, 255, 255))
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = R.drawable.bidgaza_logo),
            contentDescription = "Main Screen",
            modifier = Modifier
                .width(400.dp)
                .height(200.dp)
                .padding(30.dp)
                .padding(top = 50.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))
        var id by remember { mutableStateOf("") }
        var pw by remember { mutableStateOf("") }
        var phase by remember { mutableIntStateOf(0) }
        var isLoading by remember { mutableStateOf(false) }
        var passwordVisible by remember { mutableStateOf(false) }

        AnimatedVisibility(
            visible = phase == 0,
            exit = fadeOut() + shrinkVertically() + slideOutHorizontally { -500 }) {
            Box {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OutlinedTextField(
                        value = id,
                        onValueChange = { id = it },
                        label = { Text("ID") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = pw,
                        onValueChange = { pw = it },
                        label = { Text("비밀번호") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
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
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            Toast.makeText(context, "로그인중...", Toast.LENGTH_SHORT).show()
                            model.authenticator.processLogin(context, id, pw) {
                                it.onLeft {
                                    Toast.makeText(context, "로그인에 실패하였습니다.", Toast.LENGTH_SHORT)
                                        .show()
                                }.onRight {
                                    if (it.isRealtor) {
                                        runBlocking {
                                            model.dealerData.eraseLastData(context)
                                        }
                                        navigator("realtor_main")
                                    } else {
                                        runBlocking {
                                            model.recruitmentData.eraseLastData(context)
                                        }
                                        navigator("main")

                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(text = "로그인")
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(
                            text = "회원가입",
                            color = Color.Black,
                            modifier = Modifier.clickable {
                                navigator("signup")
                            }
                        )
                        Text(
                            text = "아이디 찾기",
                            color = Color.Black,
                            modifier = Modifier.clickable { }
                        )
                        Text(
                            text = "비밀번호 찾기",
                            color = Color.Black,
                            modifier = Modifier.clickable {


                            }
                        )
                    }
                }
            }
        }

    }
}

@Composable
fun EstraderScreen.Companion.SignInScreen(navigator: (String) -> Unit) =
    SignInScreenInternal(navigator)