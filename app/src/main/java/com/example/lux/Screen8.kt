package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class Screen8 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_screen8)

        val txtInfo = findViewById<TextView>(R.id.txtInfo)
        val spinnerIssue = findViewById<Spinner>(R.id.spinnerIssue)
        val edtDetails = findViewById<EditText>(R.id.edtDetails)

        val btnReport = findViewById<Button>(R.id.btnReport)
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        val car = intent.getStringExtra("car_name")
        val destination = intent.getStringExtra("destination")
        val fare = intent.getStringExtra("fare")

        txtInfo.text = "Car: $car\nDestination: $destination\nFare: ₱$fare"

        // 🚨 REPORT ISSUE
        btnReport.setOnClickListener {

            val issue = spinnerIssue.selectedItem.toString()
            val details = edtDetails.text.toString()

            if (details.isEmpty()) {
                Toast.makeText(this, "Please enter details", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Report Sent: $issue",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        // ➡️ CONTINUE → Screen10History (FIXED)
        btnContinue.setOnClickListener {

            val intent = Intent(this, Screen10History::class.java)

            intent.putExtra("car_name", car)
            intent.putExtra("destination", destination)
            intent.putExtra("fare", fare)

            startActivity(intent)
        }
    }
}