package mobi.samdroid.defensiveapp1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TransferActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transfer)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val etRecipient = findViewById<EditText>(R.id.etRecipient)
        val etAmount = findViewById<EditText>(R.id.etAmount)
        val btnSend = findViewById<Button>(R.id.btnSend)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        val data = intent.data
        if (data != null) {
            val recipient = data.getQueryParameter("to")
            val amount = data.getQueryParameter("amount")

            Log.d("TransferActivity", "Deep link transfer: to=$recipient, amount=$amount")
            etRecipient.setText(recipient ?: "")
            etAmount.setText(amount ?: "")
        }

        val extraRecipient = intent.getStringExtra("recipient")
        val extraAmount = intent.getStringExtra("amount")
        if (extraRecipient != null) {
            etRecipient.setText(extraRecipient)
            etAmount.setText(extraAmount ?: "")
        }

        btnSend.setOnClickListener {
            val recipient = etRecipient.text.toString()
            val amount = etAmount.text.toString()

            Log.d("TransferActivity", "Transfer: $amount to $recipient")

            val broadcastIntent = Intent("com.vulnbank.TRANSFER_SUCCESS")
            broadcastIntent.putExtra("recipient", recipient)
            broadcastIntent.putExtra("amount", amount)
            sendBroadcast(broadcastIntent)

            tvStatus.text = "Transferred $$amount to $recipient"
            Toast.makeText(this, "Transfer complete!", Toast.LENGTH_SHORT).show()
        }
    }
}
