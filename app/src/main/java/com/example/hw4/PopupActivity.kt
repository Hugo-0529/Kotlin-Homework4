package com.example.hw4

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PopupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = page("12 背景彈出應用")
        root.fill(label("按下按鈕後會啟動 Service 並關閉此頁，${PopupService.DELAY_MS / 1000} 秒後由 Service 在背景彈出新畫面。", 16))
        root.fill(button("啟動 Service") {
            startService(Intent(this, PopupService::class.java))
            Toast.makeText(this, "啟動 Service", Toast.LENGTH_SHORT).show()
            finish()
        })
    }
}
