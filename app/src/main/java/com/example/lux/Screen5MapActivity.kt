package com.example.lux

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Screen5MapActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen5_map)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnBook = findViewById<Button>(R.id.btnBookRide)

        btnBack.setOnClickListener {
            finish()
        }

        btnBook.setOnClickListener {
            Toast.makeText(this, "Luxury Ride Requested in UAE!", Toast.LENGTH_LONG).show()
        }
    }
}