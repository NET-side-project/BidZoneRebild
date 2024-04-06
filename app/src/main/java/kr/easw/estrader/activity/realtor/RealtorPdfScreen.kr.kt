package kr.easw.estrader.activity.realtor


import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.widget.ImageView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import kr.easw.estrader.activity.EstraderScreen
import java.io.IOException

@Preview
@Composable
fun RealtorPdfScreenInternal(navigator: (String) -> Unit = {}) {
    val context = LocalContext.current
    val pdfUri = remember { mutableStateOf<Uri?>(null) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            pdfUri.value = result.data?.data
        }
    }

    LaunchedEffect(true) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/pdf"
        }
        filePickerLauncher.launch(intent)
    }

    pdfUri.value?.let { uri ->
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                ImageView(ctx).apply {
                    val pageBitmap = loadPdfPageBitmap(ctx, uri, 0)
                    setImageBitmap(pageBitmap)
                }
            }
        )
    }
}

fun loadPdfPageBitmap(context: Context, uri: Uri, pageIndex: Int): Bitmap? {
    try {
        context.contentResolver.openFileDescriptor(uri, "r").use { pfd ->
            PdfRenderer(pfd!!).use { pdfRenderer ->
                val currentPage = pdfRenderer.openPage(pageIndex)
                val bitmap = Bitmap.createBitmap(
                    currentPage.width,
                    currentPage.height,
                    Bitmap.Config.ARGB_8888
                )
                currentPage.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                currentPage.close()
                return bitmap
            }
        }
    } catch (e: IOException) {
        e.printStackTrace()
    }
    return null
}

@Composable
fun EstraderScreen.Companion.RealtorPdfScreen(navigator: (String) -> Unit) =
    RealtorPdfScreenInternal(navigator)
