package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen10History : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen10_history)

        val container = findViewById<LinearLayout>(R.id.historyContainer)
        val btnHome = findViewById<Button>(R.id.btnHome)

        val prefs = getSharedPreferences("ride_history", MODE_PRIVATE)
        val historySet = prefs.getStringSet("rides", mutableSetOf()) ?: mutableSetOf()

        val car = intent.getStringExtra("car_name")
        val destination = intent.getStringExtra("destination")
        val fare = intent.getStringExtra("fare")

        if (car != null && destination != null && fare != null) {
            val ride = "$car|$destination|$fare"
            historySet.add(ride)
            prefs.edit().putStringSet("rides", historySet).apply()
        }

        container.removeAllViews()

        for (ride in historySet.reversed()) {

            val parts = ride.split("|")

            val card = TextView(this)
            card.text =
                "🚗 Car: ${parts[0]}\n" +
                        "📍 Destination: ${parts[1]}\n" +
                        "💰 Fare: ₱${parts[2]}\n" +
                        "------------------------"

            card.setTextColor(getColor(android.R.color.white))
            card.textSize = 16f
            card.setPadding(0, 20, 0, 20)

            container.addView(card)
        }

        // ✅ HOME BUTTON FUNCTION
        btnHome.setOnClickListener {
            val intent = Intent(this, Screen4ChooseLuxActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}