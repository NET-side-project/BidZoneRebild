package kr.easw.bidzone.activity.newui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import kr.easw.bidzone.data.AppColors
import kr.easw.bidzone.data.model.EstraderViewModel

@Composable
@Preview
fun ItemConfirmScreen(redirector: (String) -> Unit = {}, model: EstraderViewModel = viewModel()) {
    Box(
        Modifier
            .background(AppColors.WHITE)
            .fillMaxSize()
    ) {
        ItemBox(model)

    }
}

@Composable
fun ItemBox(model: EstraderViewModel) {

}