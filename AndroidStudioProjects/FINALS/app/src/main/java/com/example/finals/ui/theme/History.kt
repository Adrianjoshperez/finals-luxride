package com.example.finals.ui.theme

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.finals.R

class History : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_history)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvHistory = findViewById<RecyclerView>(R.id.rvHistory)
        rvHistory.layoutManager = LinearLayoutManager(this)

        // Sample rides – replace with your database later
        val rides = listOf(
            mapOf("carName" to "Toyota Prius", "fare" to "$12.50", "location" to "Downtown → Airport"),
            mapOf("carName" to "Honda Civic", "fare" to "$8.00", "location" to "Mall → Home"),
            mapOf("carName" to "Tesla Model 3", "fare" to "$20.75", "location" to "City Center → Stadium"),
            mapOf("carName" to "Ford Ranger", "fare" to "$15.00", "location" to "Hotel → Beach")
        )

        rvHistory.adapter = RideAdapter(rides)
    }
}