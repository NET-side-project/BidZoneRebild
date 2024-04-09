package kr.easw.estrader.activity

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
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
import com.google.firebase.Firebase
import com.google.firebase.messaging.messaging
import kotlinx.coroutines.runBlocking
import kr.easw.estrader.R
import kr.easw.estrader.data.model.EstraderViewModel
import kr.easw.estrader.util.observeOnce


@Composable
@Preview
fun SignInScreenInternal(navigator: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    val owner = LocalLifecycleOwner.current
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .background(Color(255, 255, 255))
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = R.drawable.main_screen),
            contentDescription = "Main Screen",
            modifier = Modifier
                .size(400.dp)
                .padding(30.dp)
        )
        Text(
            text = "로그인", color = Color.Black, modifier = Modifier.wrapContentSize()
        )
        Spacer(modifier = Modifier.height(32.dp))
        var id by remember { mutableStateOf("") }
        var pw by remember { mutableStateOf("") }
        var phase by remember { mutableIntStateOf(0) }
        var isLoading by remember { mutableStateOf(false) }
        AnimatedVisibility(visible = phase == 0,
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
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            phase++
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text(text = "다음")
                    }
                }
            }
        }
        AnimatedVisibility(visible = phase == 1,
            enter = fadeIn() + expandVertically() + slideInVertically { 500 }) {
            Box {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    var passwordVisible by remember { mutableStateOf(false) }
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
                                        println("Running as realtor")
                                        Firebase.messaging.subscribeToTopic("recruitment")
                                            .addOnFailureListener {
                                                println("Failed to subscribe to recruitment")
                                                it.printStackTrace()
                                            }.addOnSuccessListener {
                                                println("Subscribed to recruitment")
                                            }
                                        navigator("realtor_main")
                                    } else {
                                        println("Running as client")
                                        Firebase.messaging.unsubscribeFromTopic("recruitment")
                                            .addOnSuccessListener {
                                                println("Unsubscribed from recruitment")
                                            }
                                            .addOnFailureListener {
                                                println("Failed to unsubscribe from recruitment")
                                                it.printStackTrace()
                                            }
                                        navigator("main")
                                    }
                                    Toast.makeText(context, "로그인에 성공하였습니다.", Toast.LENGTH_SHORT)
                                        .show()

                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text(text = "로그인")
                    }
                }
            }
        }
    }
}

@Composable
fun EstraderScreen.Companion.SignInScreen(navigator: (String) -> Unit) =
    SignInScreenInternal(navigator)