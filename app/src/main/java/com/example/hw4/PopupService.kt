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

class PopupService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var job: Job? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 重複按下只保留最後一次，避免同時跳出多個畫面
        job?.cancel()
        job = scope.launch {
            delay(DELAY_MS)
            startActivity(Intent(this@PopupService, SuccessActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            // 任務完成就結束 Service，不讓它一直留在背景
            stopSelf(startId)
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent): IBinder? = null

    companion object {
        const val DELAY_MS = 3000L
    }
}
