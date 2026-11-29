package com.wmccast.receiver

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val status = findViewById<TextView>(R.id.status)
        val info = findViewById<TextView>(R.id.deviceInfo)
        val start = findViewById<Button>(R.id.startButton)

        start.setOnClickListener {
            val intent = Intent(this, CastService::class.java)
            startForegroundService(intent)
            status.text = "接收服务正在运行"
            info.text = "WMC Cast 基础服务已启动"
            start.text = "服务运行中"
            start.isEnabled = false
        }
    }
}
