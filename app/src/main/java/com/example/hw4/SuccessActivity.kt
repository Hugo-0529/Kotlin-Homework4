package com.example.hw4

import android.os.Bundle
import android.view.Gravity
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = page("12 背景彈出應用")
        root.fill(label("成功", 48).apply { gravity = Gravity.CENTER })
        root.fill(label("這個畫面是由 PopupService 在背景啟動的。", 16).apply { gravity = Gravity.CENTER })
        root.fill(button("關閉") { finish() })
    }
}
