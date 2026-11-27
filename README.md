# Kotlin Homework 4

應用軟體實習作業：以 Kotlin 製作 Android App，包含 Chapter 12 背景彈出應用（Service）、Chapter 13 廣播電台（BroadcastReceiver）與 Chapter 14 地圖應用（Google Maps）。

## 功能

- 背景彈出應用：按下按鈕啟動 `PopupService` 並關閉畫面，3 秒後由 Service 啟動「成功」畫面，完成後 `stopSelf()` 結束服務。
- 廣播電台：選擇音樂／新聞／體育頻道，`RadioService` 立即廣播歡迎訊息，3 秒後再廣播節目預告；`BroadcastReceiver` 收到後更新畫面並保留收聽紀錄。
- 地圖應用：`SupportMapFragment` 顯示地圖，標記台北101、台北車站，以藍色線段連接，並在取得定位權限後顯示目前位置。

程式位於 `app/src/main/java/com/example/hw4/`，執行畫面在 `screenshots/`。

| 檔案 | 內容 |
| --- | --- |
| `PopupActivity.kt`、`PopupService.kt`、`SuccessActivity.kt` | Chapter 12 |
| `RadioActivity.kt`、`RadioService.kt` | Chapter 13 |
| `MapActivity.kt` | Chapter 14 |

## 建置

1. 在 `local.properties` 加入自己的 Google Maps API 金鑰（此檔不納入版本控制）：

   ```properties
   MAPS_API_KEY=你的金鑰
   ```

2. 以 Android Studio 開啟專案，或在 Windows 執行：

   ```powershell
   .\gradlew.bat :app:assembleDebug
   ```

## 參考資料

- 講義指定範例：[MMSLAB-Android-Kotlin](https://github.com/taipeitechmmslab/MMSLAB-Android-Kotlin)，參考 `Lab12`、`Lab13`、`Lab14`。
