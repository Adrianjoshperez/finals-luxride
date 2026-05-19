package com.example.lux

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Screen9PromoActivity : AppCompatActivity() {
    private var dValue = 0.0
    private var dType = "NONE"
    private var isSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen9_promo)

        val cards = listOf(
            findViewById<LinearLayout>(R.id.cardPromo1),
            findViewById<LinearLayout>(R.id.cardPromo2),
            findViewById<LinearLayout>(R.id.cardPromo3),
            findViewById<LinearLayout>(R.id.cardPromo4)
        )

        fun highlight(card: LinearLayout, value: Double, type: String) {
            cards.forEach { it.setBackgroundResource(R.drawable.car_border) }
            card.setBackgroundColor(Color.parseColor("#4DFFD700"))
            dValue = value
            dType = type
            isSelected = true
        }

        cards[0].setOnClickListener { highlight(cards[0], 0.20, "PERCENT") }
        cards[1].setOnClickListener { highlight(cards[1], 1.0, "PERCENT") }
        cards[2].setOnClickListener { highlight(cards[2], 0.30, "PERCENT") }
        cards[3].setOnClickListener { highlight(cards[3], 500.0, "FIXED") }

        findViewById<Button>(R.id.btnSelectPromo).setOnClickListener {
            if (!isSelected) {
                Toast.makeText(this, "Pick a card first!", Toast.LENGTH_SHORT).show()
            } else {
                val res = Intent()
                res.putExtra("DISCOUNT_VALUE", dValue)
                res.putExtra("DISCOUNT_TYPE", dType)
                setResult(RESULT_OK, res)
                finish()
            }
        }
        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}