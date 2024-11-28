import android.annotation.SuppressLint
import android.util.Log
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import io.ktor.websocket.Frame
import org.json.JSONObject

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(mUrl: String) {
    AndroidView(factory = {
        WebView(it).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            webViewClient = object : WebViewClient() {

                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: android.webkit.WebResourceRequest?
                ): Boolean {
                    view?.loadUrl(request?.url.toString())
                    return true
                }
            }
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true

        }
    }, update = {
        it.loadUrl(mUrl)
    })
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewExtractDataScreen(url: String, onDataExtracted: (Map<String, String>) -> Unit) {
    AndroidView(
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)
                        view?.evaluateJavascript(
                            """
                            (function() {
                                const data = {};
                                const table = document.querySelector('.Ltbl_dt');
                                
                                if (table) {
                                    const rows = table.querySelectorAll('tr');
                                    rows.forEach(row => {
                                        const header = row.querySelector('th');
                                        const cell = row.querySelector('td');
                                        
                                        if (header && cell) {
                                            const key = header.innerText.trim();
                                            const value = cell.innerText.trim();
                                            data[key] = value;
                                        }
                                    });
                                }
                                
                                return JSON.stringify(data);
                            })();
                            """
                        ) { json ->
                            try {
                                val cleanedJson = json.removeSurrounding("\"").replace("\\\"", "\"")
                                val map = JSONObject(cleanedJson).let { jsonObj ->
                                    jsonObj.keys().asSequence()
                                        .associateWith { key -> jsonObj.getString(key) }
                                }
                                Log.d("WebViewExtract", "Parsed data: $map")
                                onDataExtracted(map)
                                // WebView는 계속 유지됨
                            } catch (e: Exception) {
                                Log.e("WebViewExtract", "Error parsing JSON", e)
                                onDataExtracted(emptyMap())
                            }
                        }
                    }
                }
                loadUrl(url)
            }
        },
        modifier = Modifier.fillMaxSize()
    )
}
