import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setScreenshotProtection(true);

        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);

        webView.addJavascriptInterface(new WebAppPrivacyBridge(), "AndroidPrivacy");

        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://your-web-app-url.example.com");
    }

    public class WebAppPrivacyBridge {
        @JavascriptInterface
        public void setSecureScreen(final boolean enabled) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    setScreenshotProtection(enabled);
                }
            });
        }
    }

    public void setScreenshotProtection(boolean enabled) {
        if (enabled) {
            getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_SECURE,
                WindowManager.LayoutParams.FLAG_SECURE
            );
        } else {
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_SECURE);
        }
    }
}
