import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.viewinterop.AndroidView
import org.json.JSONObject

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(mUrl: String) {
    AndroidView(factory = {
        WebView(it).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
            webViewClient = object : WebViewClient() {

                override fun shouldOverrideUrlLoading(
                    view: WebView?, request: android.webkit.WebResourceRequest?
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
fun WebViewExtractDataBackground(
    context: Context, url: String, onDataExtracted: (Map<String, String>) -> Unit
) {
    DisposableEffect(url) {
        val webView = WebView(context).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadWithOverviewMode = true
            settings.useWideViewPort = true
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    view?.evaluateJavascript(
                        """
                                (function() {
                                    const extractTableData = (table, thText) => {
                                        const rows = table.querySelectorAll('tr');
                                        let value = null;
                                
                                        rows.forEach(row => {
                                            const headers = row.querySelectorAll('th');
                                            const cells = row.querySelectorAll('td');
                                
                                            headers.forEach((header, index) => {
                                                if (header.innerText.trim() === thText) {
                                                    value = cells[index].innerText
                                                        .replace(/\s+/g, ' ')
                                                        .replace(/\[.*?\]/g, '')
                                                        .replace(/원/g, '')
                                                        .replace(/,/g, '')
                                                        .trim();
                                                }
                                            });
                                        });
                                        return value;
                                    };
                                
                                                                 const extractFirstImageUrl = (table) => {
                                    const firstImage = table.querySelector('li div.photo_td a img');
                                    if (firstImage) {
                                        let src = firstImage.src;
                                        src = src.replace(/(filename|downloadfilename)=T_/g, '${'$'}1=');
                                        return src;
                                    }
                                    return null;
                                };                               
                                    const imageTable = document.querySelector('table.Ltbl_dt[summary="물건기본정보 사진정보 표"]');
                                    const infoTable = document.querySelector('table.Ltbl_dt[summary="물건기본정보 표"]');
                                    if (infoTable) {
                                        return JSON.stringify({
                                            caseNumber: extractTableData(infoTable, '사건번호'),
                                            caseHandler: extractTableData(infoTable, '담당'),
                                            auctionDate: extractTableData(infoTable, '매각기일'),
                                            minimumPrice: extractTableData(infoTable, '최저매각가격'),
                                            appraisalValue: extractTableData(infoTable, '감정평가액'),
                                            propertyType: extractTableData(infoTable, '물건종류'),
                                            bidMethod: extractTableData(infoTable, '입찰방법'),
                                            propertyNote: extractTableData(infoTable, '물건비고'),
                                            image: imageTable ? extractFirstImageUrl(imageTable) : null
                                        });
                                    }
                                })();
                    """
                    ) { json ->
                        try {
                            val cleanedJson = json.removeSurrounding("\"").replace("\\\"", "\"")
                            val map = JSONObject(cleanedJson).let { jsonObj ->
                                jsonObj.keys().asSequence()
                                    .associateWith { key -> jsonObj.getString(key) }
                            }
                            onDataExtracted(map)
                        } catch (e: Exception) {
                            Log.e("WebViewExtract", "Error parsing JSON", e)
                            onDataExtracted(emptyMap())
                        } finally {
                            view?.destroy()
                        }
                    }
                }
            }
            visibility = View.GONE
            loadUrl(url)
        }

        onDispose {
            webView.destroy()
        }
    }
}