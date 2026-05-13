package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen6 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_screen6)

        val imgCar = findViewById<ImageView>(R.id.imgCar)
        val txtCarName = findViewById<TextView>(R.id.txtCarName)
        val txtReview = findViewById<TextView>(R.id.txtReview)

        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnBookRide = findViewById<Button>(R.id.btnBookRide)
        val btnPromo = findViewById<Button>(R.id.btnPromo) // ✅ ADDED FIX

        val selectedCar = intent.getStringExtra("car_name")

        when (selectedCar) {

            "Sedan" -> {
                imgCar.setImageResource(R.drawable.sedan)
                txtCarName.text = "Luxury Sedan"
                txtReview.text =
                    "Comfortable and smooth ride. Perfect for business trips and city driving."
            }

            "Lambo" -> {
                imgCar.setImageResource(R.drawable.lambo)
                txtCarName.text = "Lamborghini"
                txtReview.text =
                    "Extremely fast and stylish. One of the most exciting supercars available."
            }

            "Ferrari" -> {
                imgCar.setImageResource(R.drawable.ferrari)
                txtCarName.text = "Ferrari"
                txtReview.text =
                    "Luxury mixed with racing performance. A true Italian masterpiece."
            }

            "Bugatti" -> {
                imgCar.setImageResource(R.drawable.bugatti)
                txtCarName.text = "Bugatti"
                txtReview.text =
                    "Ultimate luxury hypercar with world-class speed and comfort."
            }
        }

        // 🚗 BOOK → Screen7
        btnBookRide.setOnClickListener {
            val intent = Intent(this, Screen7::class.java)
            intent.putExtra("car_name", selectedCar)
            startActivity(intent)
        }

        // 🎟️ PROMO → Screen9
        btnPromo.setOnClickListener {
            val intent = Intent(this, Screen9::class.java)
            intent.putExtra("car_name", selectedCar)
            startActivity(intent)
        }

        // 🔙 BACK
        btnBack.setOnClickListener {
            finish()
        }
    }
}