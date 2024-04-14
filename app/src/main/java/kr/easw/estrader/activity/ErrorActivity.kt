package kr.easw.estrader.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import kr.easw.estrader.util.AlignedColumn
import kr.easw.estrader.util.WrappedText

class ErrorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ErrorScreen()
        }
    }

    @Composable
    @Preview
    private fun ErrorScreen() {
        AlignedColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(49, 108, 228))
        ) {
            WrappedText(
                Modifier.fillMaxWidth(),
                "오류가\n발생하였습니다.",
                40.sp,
                Color.White,
                FontWeight.Bold,
                TextAlign.Center
            )
        }
    }
}