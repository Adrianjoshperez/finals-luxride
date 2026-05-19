package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Screen1SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen1_splash)

        findViewById<Button>(R.id.btnLogin1).setOnClickListener {
            startActivity(Intent(this, Screen2LoginActivity::class.java))
        }

        findViewById<Button>(R.id.btnRegister1).setOnClickListener {
            startActivity(Intent(this, Screen3RegisterActivity::class.java))
        }
    }
}