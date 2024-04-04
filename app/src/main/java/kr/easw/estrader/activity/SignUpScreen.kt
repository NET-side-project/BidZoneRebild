package kr.easw.estrader.activity

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.expandIn
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kr.easw.estrader.common.requests.RegisterRequest
import kr.easw.estrader.data.model.EstraderViewModel


@Composable
fun SignUpInternal(model: EstraderViewModel = viewModel(), navigator: (String) -> Unit) {
    val controller = rememberNavController()
    val updater = { phase: Int -> controller.navigate("phase$phase") }
    NavHost(navController = controller, startDestination = "phase1") {
        composable("phase1") {
            SignUpInternalPhase1(model = model, phaseUpdater = updater, navigator)
        }
        // Add more phases here if needed..
    }
}

@Composable
@Preview
fun SignUpInternalPhase1(
    model: EstraderViewModel = viewModel(),
    phaseUpdater: (Int) -> Unit = {},
    navigator: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        val isLoading by remember { mutableStateOf(false) }
        val information by remember { mutableStateOf("회원가입") }
        var phase by remember { mutableIntStateOf(0) }
        var name by remember { mutableStateOf("") }
        var phoneNumber by remember { mutableStateOf("") }
        var id by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var passwordCheck by remember { mutableStateOf("") }
        var doesIdVerified by remember { mutableStateOf(false) }
        var passwordVisible by remember { mutableStateOf(false) }
        var passwordCheckVisible by remember { mutableStateOf(false) }

        var violations by remember { mutableStateOf(emptyList<String>()) }

        Text(text = information, fontSize = 20.sp)

        Spacer(modifier = Modifier.heightIn(20.dp))

        AnimatedVisibility(visible = phase >= 3, enter = expandIn()) {
            Column {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("비밀번호") },
                    singleLine = true,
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
                Spacer(modifier = Modifier.heightIn(20.dp))
                OutlinedTextField(value = passwordCheck,
                    onValueChange = { passwordCheck = it },
                    label = { Text("비밀번호 확인") },
                    singleLine = true,
                    visualTransformation = if (passwordCheckVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { passwordCheckVisible = !passwordCheckVisible }) {
                            Icon(
                                imageVector = if (passwordCheckVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                if (passwordCheckVisible) "비밀번호 숨기기" else "비밀번호 보이기"
                            )
                        }
                    })
                Spacer(modifier = Modifier.heightIn(20.dp))
            }
        }

        AnimatedVisibility(visible = phase >= 2, enter = expandIn()) {
            Column {
                OutlinedTextField(value = id,
                    onValueChange = { id = it },
                    label = { Text("ID") },
                    singleLine = true,
                    trailingIcon = {
                        Button(
                            onClick = { /*TODO*/ },
                            modifier = Modifier
                                .padding(end = 10.dp)
                                .padding(vertical = 5.dp)
                        ) {
                            Text(text = "Check")
                        }
                    })
                Spacer(modifier = Modifier.heightIn(20.dp))
            }
        }

        AnimatedVisibility(visible = phase >= 1, enter = expandIn()) {
            Column {
                OutlinedTextField(value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("전화번호") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone)
                )
                Spacer(modifier = Modifier.heightIn(20.dp))
            }
        }

        AnimatedVisibility(visible = true, enter = expandIn()) {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("이름") },
                    singleLine = true,
                )
                Spacer(modifier = Modifier.heightIn(20.dp))
            }
        }

        AnimatedVisibility(
            visible = violations.isNotEmpty(),
            enter = slideInHorizontally(initialOffsetX = { -300 }),
            exit = slideOutHorizontally(targetOffsetX = { -300 })
        ) {
            Column(modifier = Modifier.wrapContentSize()) {
                for (violation in violations) {
                    Text(text = violation, color = Color.Red, fontSize = 12.sp)
                }
            }
        }

        Button(modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 20.dp),
            onClick = {
                violations = emptyList()
                if (phase >= 0) {
                    violations += RegisterRequest.nameValidator.validate(name).violations()
                }
                if (phase >= 1) {
                    violations += RegisterRequest.phoneNumberValidator.validate(phoneNumber)
                        .violations()
                }
                if (phase >= 2) {
                    violations += RegisterRequest.idValidator.validate(id).violations()
                }
                if (phase >= 3) {
                    violations += RegisterRequest.passwordValidator.validate(password).violations()
                    if (violations.isEmpty()) {
                        if (password != passwordCheck) {
                            violations += "비밀번호와 비밀번호 확인이 일치하지 않습니다."
                        } else {
                            // If there's more phase..
                            // phaseUpdater(2)

                            return@Button
                        }
                    }
                }
                if (violations.isEmpty()) phase++
            }) { Text("다음") }
    }
}

fun onCheckViolations(

) {

}

@Composable
fun EstraderScreen.Companion.SignUpScreen(navigator: (String) -> Unit) =
    SignUpInternalPhase1(navigator = navigator)