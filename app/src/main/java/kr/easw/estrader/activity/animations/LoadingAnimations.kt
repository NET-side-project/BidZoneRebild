package kr.easw.estrader.activity.animations

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kr.easw.estrader.activity.EstraderScreen


@Composable
@Preview
fun EstraderScreen.Animation.Companion.SpinningProgressBar(modifier: Modifier = Modifier) {
    val count = 12

    val infiniteTransition = rememberInfiniteTransition()
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = count.toFloat(), animationSpec = infiniteRepeatable(
            animation = tween(count * 80, easing = LinearEasing), repeatMode = RepeatMode.Restart
        ), label = ""
    )

    Canvas(modifier = modifier.size(48.dp)) {

        val canvasWidth = size.width
        val canvasHeight = size.height

        val width = size.width * .3f
        val height = size.height / 8

        val cornerRadius = width.coerceAtMost(height) / 2

        for (i in 0..360 step 360 / count) {
            rotate(i.toFloat()) {
                drawRoundRect(
                    color = Color.LightGray.copy(alpha = .7f),
                    topLeft = Offset(canvasWidth - width, (canvasHeight - height) / 2),
                    size = Size(width, height),
                    cornerRadius = CornerRadius(cornerRadius, cornerRadius)
                )
            }
        }

        val coefficient = 360f / count

        for (i in 1..4) {
            rotate((angle.toInt() + i) * coefficient) {
                drawRoundRect(
                    color = Color.Gray.copy(alpha = (0.2f + 0.2f * i).coerceIn(0f, 1f)),
                    topLeft = Offset(canvasWidth - width, (canvasHeight - height) / 2),
                    size = Size(width, height),
                    cornerRadius = CornerRadius(cornerRadius, cornerRadius)
                )
            }
        }
    }
}

@Composable
@Preview
fun EstraderScreen.Animation.Companion.SpinningLoadingBar(
    modifier: Modifier = Modifier,
    color: Color = Color.Black
) {
    val transition = rememberInfiniteTransition(label = "")
    val angle by transition.animateFloat(
        initialValue = 110f, targetValue = 470f, animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing), repeatMode = RepeatMode.Restart
        ), label = ""
    )

    Canvas(modifier) {
        drawArc(
            color = color,
            topLeft = Offset(size.width / 4, size.height / 4),
            size = Size(size.width / 2, size.height / 2),
            startAngle = angle,
            sweepAngle = 180f,
            useCenter = false,
            style = Stroke(width = 6f, cap = StrokeCap.Round)
        )
    }

}


@Composable
@Preview
fun EstraderScreen.Animation.Companion.PingingLoadingIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.Black,
    strokeWidth: Float = 6f,
    animationTime: Int = 2000
) {
    val transition = rememberInfiniteTransition(label = "")
    val maxValue = 1000f
    val progress by transition.animateFloat(
        initialValue = 0f, targetValue = maxValue, animationSpec = infiniteRepeatable(
            animation = tween(animationTime, easing = LinearEasing), repeatMode = RepeatMode.Restart
        ), label = ""
    )

    Canvas(modifier) {
        if (progress < maxValue / 2) {
            drawCircle(
                color = color.copy(alpha = progress / maxValue),
                radius = (size.width / 2) * (progress / maxValue),
                style = Stroke(width = strokeWidth)
            )
        } else {
            drawCircle(
                color = color.copy(alpha = (maxValue - progress) / maxValue),
                radius = (size.width / 2) * (progress / maxValue),
                style = Stroke(width = strokeWidth)
            )
        }
    }

}

@Composable
@Preview
fun EstraderScreen.Animation.Companion.DotSwingLoadingIcon(
    modifier: Modifier = Modifier.size(64.dp),
    color: Color = Color.Black,
    dotCount: Int = 0,
    animationTime: Int = 2000
) {
    val transition = rememberInfiniteTransition(label = "")
    val maxValue = 1000f
    val timePerDot = animationTime / dotCount
    val progress by transition.animateFloat(
        initialValue = 0f, targetValue = maxValue, animationSpec = infiniteRepeatable(
            animation = tween(animationTime, easing = LinearEasing), repeatMode = RepeatMode.Restart
        ), label = ""
    )
    Canvas(modifier) {
        val currentDotAnimation = (progress % timePerDot) / timePerDot
        val dotSize = size.width / dotCount
        for (dot in 0 until dotCount) {
            drawCircle(Color.Black, center = Offset(dotSize * dot + dotSize / 2, size.height / 2), radius = dotSize / 2)
        }
    }
}