package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen9 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_screen9)

        val txtPromo = findViewById<TextView>(R.id.txtPromo)
        val btnApply = findViewById<Button>(R.id.btnApplyPromo)

        val selectedCar = intent.getStringExtra("car_name")

        txtPromo.text = "🔥 PROMO AVAILABLE FOR $selectedCar\nGet 20% OFF your ride!"

        btnApply.setOnClickListener {

            val intent = Intent(this, Screen7::class.java)

            intent.putExtra("car_name", selectedCar)
            intent.putExtra("discount", 20) // percent discount

            startActivity(intent)

            finish()
        }
    }
}