package com.omnimsg

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // 简单的日志输出，验证应用运行
        println("🚀 OmniMessage应用已启动 - 无菌骨架验证成功")
    }
}