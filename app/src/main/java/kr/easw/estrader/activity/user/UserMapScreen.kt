package kr.easw.estrader.activity.user

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import kr.easw.estrader.activity.EstraderScreen

@Composable
@Preview
fun UserMapScreenInternal(navigator: (String) -> Unit = {}) {

}

@Composable
fun EstraderScreen.Companion.UserMapScreen(navigator: (String) -> Unit) = UserMapScreenInternal(navigator)