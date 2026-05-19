package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen10HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen10_history)

        val car = intent.getStringExtra("car_name") ?: "Vehicle"
        val dest = intent.getStringExtra("destination") ?: "Cebu"
        val rawFare = intent.getStringExtra("fare")?.toDoubleOrNull() ?: 0.0
        val dVal = intent.getDoubleExtra("DISCOUNT_VALUE", 0.0)
        val dType = intent.getStringExtra("DISCOUNT_TYPE") ?: "NONE"

        // MATH LOGIC
        val finalPrice = when(dType) {
            "PERCENT" -> rawFare - (rawFare * dVal)
            "FIXED" -> (rawFare - dVal).coerceAtLeast(0.0)
            else -> rawFare
        }
        val savings = rawFare - finalPrice

        val container = findViewById<LinearLayout>(R.id.historyContainer)

        val receiptText = """
            $car Journey to $dest
            
            Subtotal: ₱${String.format("%,.2f", rawFare)}
            Promo Savings: -₱${String.format("%,.2f", savings)}
            __________________________
            TOTAL PAID: ₱${String.format("%,.2f", finalPrice)}
        """.trimIndent()

        val tv = TextView(this).apply {
            text = receiptText
            setTextColor(android.graphics.Color.WHITE)
            textSize = 18f
            setPadding(40, 40, 40, 40)
            setBackgroundResource(R.drawable.car_border)
        }
        container.addView(tv)

        findViewById<Button>(R.id.btnHome).setOnClickListener {
            val i = Intent(this, Screen4ChooseLuxActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }
    }
}