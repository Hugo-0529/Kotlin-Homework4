package com.example.hw4

import android.app.Service
import android.content.Intent
import android.os.IBinder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class RadioService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var job: Job? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val channel = intent?.getStringExtra(EXTRA_CHANNEL)
        val program = PROGRAMS[channel]
        if (program == null) {
            broadcast("頻道錯誤")
            return START_NOT_STICKY
        }
        broadcast(program.first)
        // 切換頻道時取消上一個頻道還沒播出的節目
        job?.cancel()
        job = scope.launch {
            delay(3000)
            broadcast(program.second)
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent): IBinder? = null

    // setPackage 讓廣播只送給自己的 App
    private fun broadcast(msg: String) =
        sendBroadcast(Intent(ACTION_RADIO).setPackage(packageName).putExtra(EXTRA_MSG, msg))

    companion object {
        const val ACTION_RADIO = "com.example.hw4.RADIO"
        const val EXTRA_CHANNEL = "channel"
        const val EXTRA_MSG = "msg"

        val CHANNELS = listOf("music" to "音樂頻道", "news" to "新聞頻道", "sport" to "體育頻道")

        private val PROGRAMS = mapOf(
            "music" to ("歡迎來到音樂頻道" to "即將播放本月TOP10音樂"),
            "news" to ("歡迎來到新聞頻道" to "即將為您提供獨家新聞"),
            "sport" to ("歡迎來到體育頻道" to "即將播報本週NBA賽事"),
        )
    }
}
