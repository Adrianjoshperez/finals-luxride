package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Screen7DestinationActivity : AppCompatActivity() {
    private var dest = ""
    private var fare = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen7_destination)

        val txtDest = findViewById<TextView>(R.id.txtDestination)
        val txtFare = findViewById<TextView>(R.id.txtFare)

        findViewById<Button>(R.id.btnTops).setOnClickListener { dest = "Tops"; fare = 10000; updateUI() }
        findViewById<Button>(R.id.btnSafari).setOnClickListener { dest = "Safari"; fare = 20000; updateUI() }
        findViewById<Button>(R.id.btnOslob).setOnClickListener { dest = "Oslob"; fare = 30000; updateUI() }

        findViewById<Button>(R.id.btnReport).setOnClickListener {
            val i = Intent(this, Screen8ReportActivity::class.java)
            // THE FIX: This line carries the Promo data from previous screens!
            intent.extras?.let { i.putExtras(it) }
            i.putExtra("destination", dest)
            i.putExtra("fare", fare.toString())
            startActivity(i)
        }
    }

    private fun updateUI() {
        findViewById<TextView>(R.id.txtDestination).text = dest
        findViewById<TextView>(R.id.txtFare).text = "₱${String.format("%,d", fare)}"
    }
}