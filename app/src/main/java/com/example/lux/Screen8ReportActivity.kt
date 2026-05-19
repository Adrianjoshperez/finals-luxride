package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Screen8ReportActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen8_report)

        findViewById<Button>(R.id.btnContinue).setOnClickListener {
            val i = Intent(this, Screen10HistoryActivity::class.java)
            // THE FIX: This ensures the promo data reaches Screen 10!
            intent.extras?.let { i.putExtras(it) }
            startActivity(i)
        }
    }
}