package kr.easw.bidzone.activity.component

import android.os.SystemClock
import androidx.compose.foundation.clickable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Shape

fun Modifier.debouncedClickable(
    onClick: () -> Unit
): Modifier = composed {
    val debounceInterval = 600L
    // Using rememberUpdatedState to capture the latest onClick lambda
    val currentOnClick by rememberUpdatedState(onClick)
    val lastClickTime = remember { mutableLongStateOf(0L) }

    this.clickable {
        val currentTime = SystemClock.elapsedRealtime()
        if (currentTime - lastClickTime.longValue >= debounceInterval) {
            lastClickTime.longValue = currentTime
            currentOnClick()
        }
    }
}

@Composable
fun DebouncedButton(
    modifier: Modifier = Modifier,
    colors: ButtonColors,
    shape: Shape,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    val debounceMillis = 600L
    // Remember the last time the button was clicked
    val lastClickTime = remember { mutableLongStateOf(0L) }

    Button(
        onClick = {
            val currentTime = SystemClock.elapsedRealtime()
            if (currentTime - lastClickTime.longValue >= debounceMillis) {
                lastClickTime.longValue = currentTime
                onClick()
            }
        },
        modifier = modifier
    ) {
        content()
    }
}