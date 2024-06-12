package kr.easw.estrader.util

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
fun WrappedText(
    text: String,
    size: TextUnit = 20.sp,
    color: Color = Color.Black,
    weight: FontWeight = FontWeight.Normal,
    align: TextAlign? = TextAlign.Start
) {
    WrappedText(Modifier, text, size, color, weight, align)
}

@Composable
fun WrappedText(
    modifier: Modifier,
    text: String,
    size: TextUnit = 20.sp,
    color: Color = Color.Black,
    weight: FontWeight = FontWeight.Normal,
    align: TextAlign? = TextAlign.Start
) {
    Text(
        text = text,
        fontSize = size,
        modifier = modifier,
        color = color,
        fontWeight = weight,
        textAlign = align ?: TextAlign.Start
    )
}

@Composable
fun CenteredText(
    text: String,
    size: TextUnit = 20.sp,
    color: Color = Color.Black,
    weight: FontWeight = FontWeight.Normal
) {
    WrappedText(
        text = text,
        size = size,
        color = color,
        weight = weight,
        align = TextAlign.Center
    )
}

@Composable
fun Modifier.containerContents(): Modifier {
    return fillMaxWidth().wrapContentHeight()
}

@Composable
fun HorizontalAlignedColumn(
    modifier: Modifier = Modifier,
    contents: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier,
        content = contents,
        horizontalAlignment = Alignment.CenterHorizontally
    )
}

@Composable
fun VerticalAlignedColumn(
    modifier: Modifier = Modifier,
    contents: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier,
        content = contents,
        verticalArrangement = Arrangement.Center
    )
}

@Composable
fun AlignedColumn(
    modifier: Modifier = Modifier,
    contents: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier,
        content = contents,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
}


@Composable
fun VerticalSpacer(
    size: Dp = Dp.Unspecified,
    color: Color = Color.Transparent
) {
    Spacer(
        modifier = Modifier
            .heightIn(min = size)
            .fillMaxWidth()
            .background(color)
    )
}

@Composable
fun HorizontalSpacer(
    size: Dp = Dp.Unspecified,
    color: Color = Color.Transparent
) {
    Spacer(
        modifier = Modifier
            .widthIn(min = size)
            .background(color),
    )
}

@Composable
fun FilledRow(
    modifier: Modifier = Modifier,
    contents: @Composable RowScope.() -> Unit
) {
    Row(
        modifier = modifier.containerContents(),
        content = contents
    )
}

@Composable
fun AlignedRow(
    modifier: Modifier = Modifier,
    contents: @Composable RowScope.() -> Unit
) {
    Row(
        modifier = modifier.containerContents(),
        content = contents,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    )
}