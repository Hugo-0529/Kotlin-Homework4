package com.example.hw4

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = page("Kotlin Homework 4")
        root.fill(label("選擇實作練習", 18))
        root.fill(button("12  背景彈出應用（Service）") { startActivity(Intent(this, PopupActivity::class.java)) })
        root.fill(button("13  廣播電台（BroadcastReceiver）") { startActivity(Intent(this, RadioActivity::class.java)) })
        root.fill(button("14  地圖應用（Google Maps）") { startActivity(Intent(this, MapActivity::class.java)) })
    }
}
