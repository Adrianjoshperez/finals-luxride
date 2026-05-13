package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class Screen7 : AppCompatActivity() {

    private var selectedDestination = ""
    private var selectedFare = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_screen7)

        val txtCar = findViewById<TextView>(R.id.txtCar)
        val txtDestination = findViewById<TextView>(R.id.txtDestination)
        val txtFare = findViewById<TextView>(R.id.txtFare)

        val btnCebuIT = findViewById<Button>(R.id.btnCebuIT)
        val btnAyala = findViewById<Button>(R.id.btnAyala)
        val btnSM = findViewById<Button>(R.id.btnSM)
        val btnAirport = findViewById<Button>(R.id.btnAirport)

        val btnReport = findViewById<Button>(R.id.btnReport) // NEW BUTTON

        val selectedCar = intent.getStringExtra("car_name")

        txtCar.text = "Selected Car: $selectedCar"

        fun generateFare(destination: String) {

            selectedDestination = destination
            selectedFare = Random.nextInt(500, 5000)

            txtDestination.text = "Destination: $destination"
            txtFare.text = "Estimated Fare: ₱$selectedFare"

            Toast.makeText(this, "Fare Generated", Toast.LENGTH_SHORT).show()
        }

        btnCebuIT.setOnClickListener { generateFare("Cebu IT Park") }
        btnAyala.setOnClickListener { generateFare("Ayala Center Cebu") }
        btnSM.setOnClickListener { generateFare("SM City Cebu") }
        btnAirport.setOnClickListener { generateFare("Mactan Airport") }

        // OPEN SCREEN 8
        btnReport.setOnClickListener {

            val intent = Intent(this, Screen8::class.java)

            intent.putExtra("car_name", selectedCar)
            intent.putExtra("destination", selectedDestination)
            intent.putExtra("fare", selectedFare.toString())

            startActivity(intent)
        }
    }
}