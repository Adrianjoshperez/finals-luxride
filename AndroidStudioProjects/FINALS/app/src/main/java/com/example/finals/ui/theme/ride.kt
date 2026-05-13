package com.example.finals.ui.theme

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.finals.R

class ride : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ride)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvCarName = findViewById<TextView>(R.id.tvCarName)
        val tvFare = findViewById<TextView>(R.id.tvFare)
        val tvLocation = findViewById<TextView>(R.id.tvLocation)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val carName = intent.getStringExtra("carName") ?: "Toyota Prius"
        val fare = intent.getStringExtra("fare") ?: "$12.50"
        val location = intent.getStringExtra("location") ?: "Downtown → Airport"

        tvCarName.text = "Car: $carName"
        tvFare.text = "Fare: $fare"
        tvLocation.text = "Route: $location"

        btnBack.setOnClickListener { finish() }
    }
}