package com.example.hw4

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class RadioActivity : AppCompatActivity() {
    private val history = StringBuilder()

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            val msg = intent.getStringExtra(RadioService.EXTRA_MSG) ?: return
            message.text = msg
            history.insert(0, "• $msg\n")
            log.text = history
        }
    }

    private lateinit var message: TextView
    private lateinit var log: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = page("13 廣播電台")
        message = label("請選擇收聽頻道", 22)
        root.fill(message)
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        RadioService.CHANNELS.forEach { (channel, name) ->
            row.addView(button(name) { tune(channel) }, LinearLayout.LayoutParams(0, -2, 1f))
        }
        root.fill(row)
        root.fill(label("收到的廣播", 16))
        log = label("", 16)
        root.fill(log)

        // 只註冊一次，且只接收自己 App 發出的廣播
        ContextCompat.registerReceiver(
            this, receiver, IntentFilter(RadioService.ACTION_RADIO), ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    private fun tune(channel: String) {
        startService(Intent(this, RadioService::class.java).putExtra(RadioService.EXTRA_CHANNEL, channel))
    }

    override fun onDestroy() {
        unregisterReceiver(receiver)
        stopService(Intent(this, RadioService::class.java))
        super.onDestroy()
    }
}
