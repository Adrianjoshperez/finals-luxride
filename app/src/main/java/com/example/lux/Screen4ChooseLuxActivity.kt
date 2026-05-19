package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Screen4ChooseLuxActivity : AppCompatActivity() {
    private var selectedCar = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen4_choose_lux)

        // VIP Membership
        findViewById<ImageButton>(R.id.btnVIP).setOnClickListener {
            startActivity(Intent(this, Screen9PromoActivity::class.java))
        }

        // Selection Logic
        findViewById<FrameLayout>(R.id.cardSedan).setOnClickListener { selectedCar = "Sedan"; toast("Sedan Selected") }
        findViewById<FrameLayout>(R.id.cardLambo).setOnClickListener { selectedCar = "Lambo"; toast("Lambo Selected") }
        findViewById<FrameLayout>(R.id.cardFerrari).setOnClickListener { selectedCar = "Ferrari"; toast("Ferrari Selected") }
        findViewById<FrameLayout>(R.id.cardBugatti).setOnClickListener { selectedCar = "Bugatti"; toast("Bugatti Selected") }

        // Go to Reviews (Screen 6)
        findViewById<Button>(R.id.btnReviews).setOnClickListener {
            if (selectedCar.isEmpty()) toast("Please select a car first")
            else {
                val intent = Intent(this, Screen6ReviewsActivity::class.java)
                intent.putExtra("car_name", selectedCar)
                startActivity(intent)
            }
        }

        // Confirm Selection -> Arrival (Screen 5)
        findViewById<Button>(R.id.btnConfirm).setOnClickListener {
            if (selectedCar.isEmpty()) toast("Please select a car first")
            else {
                val intent = Intent(this, Screen5ArrivalActivity::class.java)
                intent.putExtra("car_name", selectedCar)
                startActivity(intent)
            }
        }
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}