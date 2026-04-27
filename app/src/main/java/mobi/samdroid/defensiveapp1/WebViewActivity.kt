package mobi.samdroid.defensiveapp1

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WebViewActivity : AppCompatActivity() {

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_webview)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val webView = findViewById<WebView>(R.id.webView)

        webView.settings.javaScriptEnabled = true

        webView.settings.allowFileAccess = true
        webView.settings.allowFileAccessFromFileURLs = true
        webView.settings.allowUniversalAccessFromFileURLs = true

        webView.addJavascriptInterface(VulnJSInterface(), "AndroidBridge")

        webView.webViewClient = WebViewClient()

        val url = intent.getStringExtra("url") ?: "http://example.com"
        Log.d("WebViewActivity", "Loading URL: $url")
        webView.loadUrl(url)
    }

    inner class VulnJSInterface {

        @JavascriptInterface
        fun getAuthToken(): String {
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            val token = prefs.getString("auth_token", "") ?: ""
            Log.d("JSInterface", "Token accessed via JS: $token")
            return token
        }

        @JavascriptInterface
        fun getUserCredentials(): String {
            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
            val user = prefs.getString("username", "") ?: ""
            val pass = prefs.getString("password", "") ?: ""
            return "{\"username\":\"$user\",\"password\":\"$pass\"}"
        }

        @JavascriptInterface
        fun showToast(message: String) {
            Toast.makeText(this@WebViewActivity, message, Toast.LENGTH_SHORT).show()
        }
    }
}
