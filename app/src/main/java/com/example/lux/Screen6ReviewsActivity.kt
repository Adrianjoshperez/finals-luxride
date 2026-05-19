package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Screen6ReviewsActivity : AppCompatActivity() {
    private var dValue = 0.0
    private var dType = "NONE"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen6_reviews)

        val car = intent.getStringExtra("car_name") ?: "Sedan"
        val imgCar = findViewById<ImageView>(R.id.imgCar)
        val txtCarName = findViewById<TextView>(R.id.txtCarName)
        val txtReview = findViewById<TextView>(R.id.txtReview)

        txtCarName.text = car
        when (car) {
            "Sedan" -> { imgCar.setImageResource(R.drawable.sedan); txtReview.text = "Quiet and smooth." }
            "Lambo" -> { imgCar.setImageResource(R.drawable.lambo); txtReview.text = "Breathtaking speed!" }
            "Ferrari" -> { imgCar.setImageResource(R.drawable.ferrari); txtReview.text = "Balance of power." }
            "Bugatti" -> { imgCar.setImageResource(R.drawable.bugatti); txtReview.text = "Excellence in detail." }
        }

        findViewById<Button>(R.id.btnPromo).setOnClickListener {
            val intent = Intent(this, Screen9PromoActivity::class.java)
            startActivityForResult(intent, 100)
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            val res = Intent()
            res.putExtra("DISCOUNT_VALUE", dValue)
            res.putExtra("DISCOUNT_TYPE", dType)
            setResult(RESULT_OK, res)
            finish()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            dValue = data?.getDoubleExtra("DISCOUNT_VALUE", 0.0) ?: 0.0
            dType = data?.getStringExtra("DISCOUNT_TYPE") ?: "NONE"
            Toast.makeText(this, "Luxury Promo Applied Successfully!", Toast.LENGTH_LONG).show()
        }
    }
}