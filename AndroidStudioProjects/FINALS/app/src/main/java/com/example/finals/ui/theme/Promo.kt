package com.example.finals.ui.theme

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.finals.R
import android.content.Intent

class Promo : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_promo)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etPromoCode = findViewById<EditText>(R.id.etPromoCode)
        val btnApply = findViewById<Button>(R.id.btnApply)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Example: List of valid promo codes and their discount
        val promoCodes = mapOf(
            "SAVEALICE10" to "10% Discount Applied!",
            "WELCOME20" to "20% Discount Applied!",
            "SUMMER5" to "5% Discount Applied!"
        )

        btnApply.setOnClickListener {
            val code = etPromoCode.text.toString().trim().uppercase()

            if (code.isEmpty()) {
                Toast.makeText(this, "Enter a promo code", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = promoCodes[code]
            if (result != null) {
                tvResult.setTextColor(getColor(android.R.color.holo_green_light))
                tvResult.text = result
            } else {
                tvResult.setTextColor(getColor(android.R.color.holo_red_light))
                tvResult.text = "Invalid promo code!"
            }
            val btnHistory = findViewById<Button>(R.id.btnHistory) // create a button in Promo layout
            btnHistory.setOnClickListener {
                val intent = Intent(this, History::class.java)
                startActivity(intent)
            }
        }
    }
}