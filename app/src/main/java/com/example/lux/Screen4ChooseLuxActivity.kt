package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Screen4ChooseLuxActivity : AppCompatActivity() {
    private var isSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen4_choose_lux)

        val s = findViewById<FrameLayout>(R.id.cardSedan)
        val l = findViewById<FrameLayout>(R.id.cardLambo)
        val f = findViewById<FrameLayout>(R.id.cardFerrari)
        val b = findViewById<FrameLayout>(R.id.cardBugatti)
        val btn = findViewById<Button>(R.id.btnConfirm)

        s.setOnClickListener { isSelected = true; Toast.makeText(this, "Sedan Selected", Toast.LENGTH_SHORT).show() }
        l.setOnClickListener { isSelected = true; Toast.makeText(this, "Lambo Selected", Toast.LENGTH_SHORT).show() }
        f.setOnClickListener { isSelected = true; Toast.makeText(this, "Ferrari Selected", Toast.LENGTH_SHORT).show() }
        b.setOnClickListener { isSelected = true; Toast.makeText(this, "Bugatti Selected", Toast.LENGTH_SHORT).show() }

        btn.setOnClickListener {
            if (isSelected) {
                startActivity(Intent(this, Screen5MapActivity::class.java))
            } else {
                Toast.makeText(this, "Please select a car first", Toast.LENGTH_SHORT).show()
            }
        }
    }
}