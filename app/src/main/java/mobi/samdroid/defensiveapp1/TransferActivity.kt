package mobi.samdroid.defensiveapp1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TransferActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transfer)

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
