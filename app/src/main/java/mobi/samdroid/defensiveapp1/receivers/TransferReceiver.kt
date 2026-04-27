package mobi.samdroid.defensiveapp1.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class TransferReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val recipient = intent.getStringExtra("recipient") ?: "unknown"
        val amount = intent.getStringExtra("amount") ?: "0"

        Log.d("TransferReceiver", "Transfer received: $amount to $recipient")

        Toast.makeText(context, "Transfer of $$amount to $recipient confirmed!", Toast.LENGTH_LONG).show()
    }
}
