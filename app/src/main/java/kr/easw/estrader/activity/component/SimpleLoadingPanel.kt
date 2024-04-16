package kr.easw.estrader.activity.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kr.easw.estrader.activity.EstraderScreen
import kr.easw.estrader.activity.animations.PingingLoadingIcon
import kr.easw.estrader.util.AlignedColumn

@Composable
@Preview
private fun SimpleLoadingPanelInternal(visible: Boolean = true) {
    AlignedColumn(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f))) {
        EstraderScreen.Animation.PingingLoadingIcon(Modifier.size(160.dp), Color.White)
    }
}

@Composable
fun EstraderScreen.Component.Companion.SimpleLoadingPanel(visible: Boolean) {
    SimpleLoadingPanelInternal(visible)
}