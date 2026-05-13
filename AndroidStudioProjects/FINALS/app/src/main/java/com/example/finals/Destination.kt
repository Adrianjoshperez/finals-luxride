package com.example.finals

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class Destination : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_destination)

        val tvFare = findViewById<TextView>(R.id.tvFare)
        val btnBook = findViewById<Button>(R.id.btnBook)

        // Random luxury fare price
        val randomFare = Random.nextInt(5000, 25001)

        tvFare.text = "USD $randomFare"

        btnBook.setOnClickListener {

            Toast.makeText(
                this,
                "Booking Confirmed!\nFare: USD $randomFare",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}