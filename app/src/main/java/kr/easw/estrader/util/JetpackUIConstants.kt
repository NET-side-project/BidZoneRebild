package kr.easw.estrader.util

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import java.text.DecimalFormat

val REGULAR_ELEMENT_PADDING = 20.dp


val PRICE_FORMAT = DecimalFormat("#,###원")

@Composable
fun Modifier.defaultColumn(paddingMultiplier: Int = 1): Modifier {
    return fillMaxWidth()
        .wrapContentHeight()
        .padding((20 * paddingMultiplier).dp)
}

@Composable
fun Modifier.defaultColumn(paddingMultiplier: Int = 1, background: Color): Modifier {
    return fillMaxWidth()
        .wrapContentHeight()
        .background(background)
        .padding(REGULAR_ELEMENT_PADDING * paddingMultiplier)
}

@Composable
fun Modifier.containerScrollable(): Modifier {
    return fillMaxWidth()
        .wrapContentHeight()
        .verticalScroll(rememberScrollState())
}

@Composable
fun Modifier.containerScrollable(background: Color): Modifier {
    return containerScrollable().background(background)
}

@Composable
fun VerticalSpacer(
    size: Dp = Dp.Unspecified,
) {
    Spacer(
        modifier = Modifier
            .heightIn(min = size)
            .fillMaxWidth()
    )
}

@Composable
fun HorizontalSpacer(
    size: Dp = Dp.Unspecified
) {
    Spacer(
        modifier = Modifier
            .widthIn(min = size)
            .fillMaxHeight()
    )
}

