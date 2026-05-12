package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class Screen1SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen1_splash)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, Screen2LoginActivity::class.java))
            finish()
        }, 3000)
    }
}