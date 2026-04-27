package mobi.samdroid.defensiveapp1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import okhttp3.OkHttpClient
import okhttp3.Request

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val username = prefs.getString("username", "Guest")
        val token = prefs.getString("auth_token", "")
        Log.d("DashboardActivity", "User: $username, Token: $token")

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        tvWelcome.text = "Welcome, $username!"

        findViewById<Button>(R.id.btnTransfer).setOnClickListener {
            startActivity(Intent(this, TransferActivity::class.java))
        }

        findViewById<Button>(R.id.btnWebView).setOnClickListener {
            val intent = Intent(this, WebViewActivity::class.java)
            intent.putExtra("url", "http://example.com/support")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnApi).setOnClickListener {
            val tvResult = findViewById<TextView>(R.id.tvApiResult)
            Thread {
                try {
                    val client = OkHttpClient()
                    val request = Request.Builder()
                        .url("http://example.com/api/account")
                        .addHeader("Authorization", "Bearer $token")
                        .build()

                    Log.d("DashboardActivity", "Making API call with token: $token")

                    val response = client.newCall(request).execute()
                    val body = response.body?.string() ?: "No response"
                    Log.d("DashboardActivity", "API Response: $body")

                    runOnUiThread { tvResult.text = body }
                } catch (e: Exception) {
                    Log.e("DashboardActivity", "API error", e)
                    runOnUiThread { tvResult.text = "Error: ${e.message}" }
                }
            }.start()
        }
    }
}
