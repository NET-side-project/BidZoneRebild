import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kr.easw.bidzone.activity.EstraderScreen
import kr.easw.bidzone.activity.realtor.RealtorMainPanelActivity
import kr.easw.bidzone.activity.user.UserMainActivity
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel
import kr.easw.bidzone.data.requests.RegisterRequest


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
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    // Create FocusRequesters for each phase
    val nameFocusRequester = remember { FocusRequester() }
    val phoneNumberFocusRequester = remember { FocusRequester() }
    val idFocusRequester = remember { FocusRequester() }
    val passwordFocusRequester = remember { FocusRequester() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        var isLoading by remember { mutableStateOf(false) }
        val information by remember { mutableStateOf("회원가입") }
        var phase by remember { mutableIntStateOf(1) }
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

        DisposableEffect(phase) {
            when (phase) {
                1 -> nameFocusRequester.requestFocus()
                2 -> phoneNumberFocusRequester.requestFocus()
                3 -> idFocusRequester.requestFocus()
                4 -> passwordFocusRequester.requestFocus()
            }
            onDispose { }
        }

        AnimatedVisibility(visible = phase >= 1, enter = expandVertically()) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("이름") },
                    singleLine = true,
                    enabled = !isLoading,
                    modifier = Modifier.focusRequester(nameFocusRequester)
                )
            }
        }

        AnimatedVisibility(visible = phase >= 2, enter = expandVertically()) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("전화번호") },
                    singleLine = true,
                    enabled = !isLoading,
//                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone),
                    visualTransformation = PhoneNumberTransformation(),
                    modifier = Modifier.focusRequester(phoneNumberFocusRequester)
                )
            }
        }

        AnimatedVisibility(visible = phase >= 3, enter = expandVertically()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 45.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = id,
                    onValueChange = { id = it },
                    label = { Text("ID") },
                    singleLine = true,
                    enabled = !isLoading,
                    modifier = Modifier
                        .weight(3f)
                        .focusRequester(idFocusRequester)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {
                        isLoading = true
                        model.authenticator.checkDuplication(context, id) { result ->
                            result.onLeft {
                                violations = listOf("오류로 인해 ID 검증에 실패하였습니다. (${it.name})")
                            }.onRight {
                                doesIdVerified = it
                                if (it) {
                                    violations = listOf("이미 존재하는 ID입니다.")
                                }
                            }
                            isLoading = false
                        }
                    },
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .weight(0.7f)
                        .height(60.dp),
                    colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(
                        start = 0.dp,
                        top = 0.dp,
                        end = 0.dp,
                        bottom = 0.dp
                    )
                ) {
                    Text(text = "중복\n확인", fontSize = 12.sp, textAlign = TextAlign.Center)
                }
            }
        }

        AnimatedVisibility(visible = phase >= 4, enter = expandVertically()) {
            Column {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("비밀번호") },
                    singleLine = true,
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
                    modifier = Modifier.focusRequester(passwordFocusRequester)
                )
                Text(
                    text = "비밀번호는 영어, 숫자, 특수문자를\n 이용해 8~16글자 이내로 설정해주세요.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
                OutlinedTextField(
                    value = passwordCheck,
                    onValueChange = { passwordCheck = it },
                    label = { Text("비밀번호 확인") },
                    singleLine = true,
                    enabled = !isLoading,
                    visualTransformation = if (passwordCheckVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = { passwordCheckVisible = !passwordCheckVisible }) {
                            Icon(
                                imageVector = if (passwordCheckVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                if (passwordCheckVisible) "비밀번호 숨기기" else "비밀번호 보이기"
                            )
                        }
                    })
            }
        }

        AnimatedVisibility(
            visible = violations.isNotEmpty(),
            enter = slideInVertically(initialOffsetY = { -300 }),
            exit = slideOutVertically(targetOffsetY = { -300 })
        ) {
            Column(modifier = Modifier.wrapContentSize()) {
                for (violation in violations) {
                    Text(text = violation, color = Color.Red, fontSize = 12.sp)
                }
            }
        }

        Button(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 45.dp)
            .wrapContentHeight(),
            colors = ButtonDefaults.buttonColors(AppColors.MAIN_COLOR),
            shape = RoundedCornerShape(10.dp),
            onClick = {
                violations = emptyList()
                if (phase >= 1) {
                    violations += RegisterRequest.nameValidator.validate(name).violations()
                }
                if (phase >= 2) {
                    violations += RegisterRequest.phoneNumberValidator.validate(phoneNumber)
                        .violations()
                }
                if (phase >= 3) {
                    violations += RegisterRequest.idValidator.validate(id).violations()
                }
                if (phase >= 4) {
                    violations += RegisterRequest.passwordValidator.validate(password).violations()
                    if (violations.isEmpty()) {
                        if (password != passwordCheck) {
                            violations += "비밀번호와 비밀번호 확인이 일치하지 않습니다."
                        } else {
                            isLoading = true
                            model.authenticator.register(
                                context, RegisterRequest(
                                    id, password, name, phoneNumber, null, null, "USER", null
                                )
                            ) {
                                it.onLeft {
                                    violations = listOf("회원가입 중 오류가 발생하였습니다.")
                                    isLoading = false
                                }.onRight {
                                    model.authenticator.processLogin(
                                        context,
                                        id,
                                        password
                                    ) { loginResult ->
                                        loginResult.onLeft {
                                            violations = listOf("로그인 중 오류가 발생하였습니다.")
                                            isLoading = false
                                        }.onRight {
                                            if (it.isRealtor) {
                                                context.startActivity(
                                                    Intent(
                                                        context,
                                                        RealtorMainPanelActivity::class.java
                                                    )
                                                )
                                            } else {
                                                context.startActivity(
                                                    Intent(
                                                        context,
                                                        UserMainActivity::class.java
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            return@Button
                        }
                    }
                }
                if (violations.isEmpty()) {
                    phase++
                }
            }) { Text("다음") }
    }
}

@Composable
fun EstraderScreen.Companion.SignUpScreen(navigator: (String) -> Unit) =
    SignUpInternalPhase1(navigator = navigator)
