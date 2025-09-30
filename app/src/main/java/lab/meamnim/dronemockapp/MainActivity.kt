package lab.meamnim.dronemockup2

import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView

    companion object {
        private const val TAG = "DroneMockApp"
        private const val DEFAULT_URL = "http://127.0.0.1:8080"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        setupWebView()
        webView.loadUrl(DEFAULT_URL)

        onBackPressedDispatcher.addCallback(this) {
            if (webView.canGoBack()) {
                webView.goBack()
            } else {
                finish()
            }
        }
    }

    @Suppress("SetJavaScriptEnabled")
    private fun setupWebView() = with(webView.settings) {
        javaScriptEnabled = true
        domStorageEnabled = true
        mediaPlaybackRequiresUserGesture = false
        setSupportZoom(false)
        allowFileAccess = true
        allowContentAccess = true

        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()
    }
}
