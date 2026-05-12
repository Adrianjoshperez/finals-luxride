package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen2LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen2_login)

        val btnLogin = findViewById<Button>(R.id.loginButton)
        val tvGoToRegister = findViewById<TextView>(R.id.tvGoToRegister)

        btnLogin.setOnClickListener {
            startActivity(Intent(this, Screen4ChooseLuxActivity::class.java))
        }

        tvGoToRegister.setOnClickListener {
            startActivity(Intent(this, Screen3RegisterActivity::class.java))
        }
    }
}