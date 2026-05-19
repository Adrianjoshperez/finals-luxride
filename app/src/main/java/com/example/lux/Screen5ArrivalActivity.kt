package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen5ArrivalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen5_arrival)

        val car = intent.getStringExtra("car_name") ?: "Sedan"
        val imgCar = findViewById<ImageView>(R.id.imgCar)
        val txtTimer = findViewById<TextView>(R.id.txtTimer)
        val btnArrived = findViewById<Button>(R.id.btnArrived)

        // Sync image with selection
        when(car) {
            "Sedan" -> imgCar.setImageResource(R.drawable.sedan)
            "Lambo" -> imgCar.setImageResource(R.drawable.lambo)
            "Ferrari" -> imgCar.setImageResource(R.drawable.ferrari)
            "Bugatti" -> imgCar.setImageResource(R.drawable.bugatti)
        }

        // Hide button until chauffeur arrives
        btnArrived.visibility = View.GONE

        // 5-sec Countdown Timer
        object : CountDownTimer(5000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val secs = (millisUntilFinished / 1000) % 60
                // Updates the text to show the remaining seconds
                txtTimer.text = "Arriving in 00:0${secs}"
            }

            override fun onFinish() {
                txtTimer.text = "Jotaro has Arrived!"
                // Shows the button so you can proceed
                btnArrived.visibility = View.VISIBLE
            }
        }.start()

        btnArrived.setOnClickListener {
            val i = Intent(this, Screen7DestinationActivity::class.java)
            intent.extras?.let { i.putExtras(it) }
            startActivity(i)
        }
    }
}