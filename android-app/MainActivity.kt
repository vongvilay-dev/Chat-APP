import android.os.Bundle
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ເປີດປ້ອງກັນການແຄັບໜ້າຈໍຕັ້ງແຕ່ເຂົ້າໜ້າແອັບ
        setScreenshotProtection(true)

        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        val settings: WebSettings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.mediaPlaybackRequiresUserGesture = false

        // ເຊື່ອມ JS Interface ໃຫ້ HTML/Web App ເອີ້ນໃຊ້ງານໄດ້
        webView.addJavascriptInterface(WebAppPrivacyBridge(), "AndroidPrivacy")

        webView.webViewClient = WebViewClient()
        webView.loadUrl("https://your-web-app-url.example.com")
    }

    inner class WebAppPrivacyBridge {
        @JavascriptInterface
        fun setSecureScreen(enabled: Boolean) {
            runOnUiThread {
                setScreenshotProtection(enabled)
            }
        }
    }

    fun setScreenshotProtection(enabled: Boolean) {
        if (enabled) {
            window.setFlags(
                WindowManager.LayoutParams.FLAG_SECURE,
                WindowManager.LayoutParams.FLAG_SECURE
            )
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }
}
