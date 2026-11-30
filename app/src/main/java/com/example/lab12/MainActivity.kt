
package com.example.lab12

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 啟用 Edge-to-Edge 顯示模式
        enableEdgeToEdge()

        // 載入畫面
        setContentView(R.layout.activity_main)

        // 處理系統狀態列與導覽列的空間
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // 取得開始按鈕
        val btnStart = findViewById<Button>(R.id.btnStart)

        // 設定按鈕點擊事件
        btnStart.setOnClickListener {

            // 建立啟動 Service 的 Intent
            val serviceIntent = Intent(
                this,
                MyService::class.java
            )

            // 啟動 Service
            startService(serviceIntent)

            // 顯示提示訊息
            Toast.makeText(
                this,
                "啟動Service",
                Toast.LENGTH_SHORT
            ).show()

            // 關閉目前的 Activity
            finish()
        }
    }
}
