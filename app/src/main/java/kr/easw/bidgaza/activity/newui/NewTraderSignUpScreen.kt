package kr.easw.bidgaza.activity.newui

import PhoneNumberTransformation
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidgaza.data.AppColors
import kr.easw.bidgaza.data.model.EstraderViewModel
import kr.easw.bidgaza.data.requests.RegisterRequest

@Composable
fun NewTraderSignUpScreen(
    model: EstraderViewModel = viewModel(),
    phaseUpdater: (Int) -> Unit = {},
    navigator: (String) -> Unit = {},
    navigatorAndPopUp: (String) -> Unit = {},
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    val nameFocusRequester = remember { FocusRequester() }
    val phoneNumberFocusRequester = remember { FocusRequester() }
    val idFocusRequester = remember { FocusRequester() }
    val passwordFocusRequester = remember { FocusRequester() }
    val addressFocusRequester = remember { FocusRequester() }
    val corporationRegistrationNumberFocusRequester = remember { FocusRequester() }
    val preferredTypeFocusRequester = remember { FocusRequester() }

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = AppColors.AccentBlue,
        unfocusedBorderColor = AppColors.DividerColor,
        focusedLabelColor = AppColors.AccentBlue,
        cursorColor = AppColors.AccentBlue
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.SoftBackground)
            .padding(20.dp)
    ) {
        // Back button
        Box(
            modifier = Modifier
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
                .align(Alignment.Center)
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
                    .padding(28.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                var isLoading by remember { mutableStateOf(false) }
                var phase by remember { mutableIntStateOf(1) }
                var name by remember { mutableStateOf("") }
                var phoneNumber by remember { mutableStateOf("") }
                var address by remember { mutableStateOf("") }
                var corporationRegistrationNumber by remember { mutableStateOf("") }
                var preferredType by remember { mutableStateOf("") }
                var id by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }
                var passwordCheck by remember { mutableStateOf("") }
                var doesIdVerified by remember { mutableStateOf(false) }
                var passwordVisible by remember { mutableStateOf(false) }
                var passwordCheckVisible by remember { mutableStateOf(false) }
                var violations by remember { mutableStateOf(emptyList<String>()) }

                Text(
                    text = "중개사 회원가입",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.TextPrimary
                )

                Text(
                    text = "정보를 입력해주세요",
                    fontSize = 14.sp,
                    color = AppColors.TextSecondary
                )

                Spacer(modifier = Modifier.height(24.dp))

                DisposableEffect(phase) {
                    when (phase) {
                        1 -> nameFocusRequester.requestFocus()
                        2 -> phoneNumberFocusRequester.requestFocus()
                        3 -> addressFocusRequester.requestFocus()
                        4 -> corporationRegistrationNumberFocusRequester.requestFocus()
                        5 -> preferredTypeFocusRequester.requestFocus()
                        6 -> idFocusRequester.requestFocus()
                        7 -> passwordFocusRequester.requestFocus()
                    }
                    onDispose { }
                }

                AnimatedVisibility(visible = phase >= 1, enter = expandVertically()) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("이름", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(nameFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors
                        )
                    }
                }

                AnimatedVisibility(visible = phase >= 2, enter = expandVertically()) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = phoneNumber,
                            onValueChange = { phoneNumber = it },
                            label = { Text("전화번호", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            visualTransformation = PhoneNumberTransformation(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(phoneNumberFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors
                        )
                    }
                }

                AnimatedVisibility(visible = phase >= 3, enter = expandVertically()) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = address,
                            onValueChange = { address = it },
                            label = { Text("주소", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(addressFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors
                        )
                    }
                }

                AnimatedVisibility(visible = phase >= 4, enter = expandVertically()) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = corporationRegistrationNumber,
                            onValueChange = { corporationRegistrationNumber = it },
                            label = { Text("사업자등록번호", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(corporationRegistrationNumberFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors
                        )
                    }
                }

                AnimatedVisibility(visible = phase >= 5, enter = expandVertically()) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = preferredType,
                            onValueChange = { preferredType = it },
                            label = { Text("선호 매물", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(preferredTypeFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors
                        )
                    }
                }

                AnimatedVisibility(visible = phase >= 6, enter = expandVertically()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = id,
                            onValueChange = { id = it },
                            label = { Text("아이디", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier
                                .weight(1f)
                                .focusRequester(idFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors
                        )
                        Spacer(modifier = Modifier.width(10.dp))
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
                                .padding(top = 6.dp)
                                .height(52.dp),
                            colors = ButtonDefaults.buttonColors(AppColors.AccentBlue),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            Text("중복확인", fontSize = 13.sp, color = AppColors.WHITE)
                        }
                    }
                }

                AnimatedVisibility(visible = phase >= 7, enter = expandVertically()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("비밀번호", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(passwordFocusRequester),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors,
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
                        Text(
                            text = "영어, 숫자, 특수문자를 포함한 8~16자",
                            fontSize = 12.sp,
                            color = AppColors.TextMuted,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                        OutlinedTextField(
                            value = passwordCheck,
                            onValueChange = { passwordCheck = it },
                            label = { Text("비밀번호 확인", color = AppColors.TextSecondary) },
                            singleLine = true,
                            enabled = !isLoading,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = textFieldColors,
                            visualTransformation = if (passwordCheckVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .clickable { passwordCheckVisible = !passwordCheckVisible },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = if (passwordCheckVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                        contentDescription = if (passwordCheckVisible) "비밀번호 숨기기" else "비밀번호 보이기",
                                        tint = AppColors.TextSecondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                AnimatedVisibility(
                    visible = violations.isNotEmpty(),
                    enter = slideInVertically(initialOffsetY = { -100 }),
                    exit = slideOutVertically(targetOffsetY = { -100 })
                ) {
                    Column(modifier = Modifier.wrapContentSize()) {
                        for (violation in violations) {
                            Text(
                                text = violation,
                                color = AppColors.ArrowRed,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(AppColors.AccentBlue),
                    shape = RoundedCornerShape(14.dp),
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
                            violations += RegisterRequest.addressValidator.validate(address)
                                .violations()
                        }
                        if (phase >= 4) {
                            violations += RegisterRequest.corporationRegistrationNumberValidator.validate(
                                corporationRegistrationNumber
                            ).violations()
                        }
                        if (phase >= 5) {
                            violations += RegisterRequest.preferredTypeValidator.validate(
                                preferredType
                            ).violations()
                        }
                        if (phase >= 6) {
                            violations += RegisterRequest.idValidator.validate(id).violations()
                        }
                        if (phase >= 7) {
                            violations += RegisterRequest.passwordValidator.validate(password)
                                .violations()
                            if (violations.isEmpty()) {
                                if (password != passwordCheck) {
                                    violations += "비밀번호와 비밀번호 확인이 일치하지 않습니다."
                                } else {
                                    isLoading = true
                                    model.authenticator.register(
                                        context, RegisterRequest(
                                            id,
                                            password,
                                            name,
                                            phoneNumber,
                                            address,
                                            corporationRegistrationNumber,
                                            "TRADER",
                                            preferredType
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
                                                    navigatorAndPopUp("trader")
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
                    }
                ) {
                    Text(
                        "다음",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AppColors.WHITE
                    )
                }
            }
        }
    }
}