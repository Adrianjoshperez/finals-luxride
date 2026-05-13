package com.example.lux

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Screen4ChooseLuxActivity : AppCompatActivity() {

    private var selectedCar = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen4_choose_lux)

        val s = findViewById<FrameLayout>(R.id.cardSedan)
        val l = findViewById<FrameLayout>(R.id.cardLambo)
        val f = findViewById<FrameLayout>(R.id.cardFerrari)
        val b = findViewById<FrameLayout>(R.id.cardBugatti)

        val btnConfirm = findViewById<Button>(R.id.btnConfirm)
        val btnReviews = findViewById<Button>(R.id.btnReviews)

        // SELECT VEHICLE

        s.setOnClickListener {

            selectedCar = "Sedan"

            Toast.makeText(
                this,
                "Sedan Selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        l.setOnClickListener {

            selectedCar = "Lambo"

            Toast.makeText(
                this,
                "Lambo Selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        f.setOnClickListener {

            selectedCar = "Ferrari"

            Toast.makeText(
                this,
                "Ferrari Selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        b.setOnClickListener {

            selectedCar = "Bugatti"

            Toast.makeText(
                this,
                "Bugatti Selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        // GO TO MAP SCREEN

        btnConfirm.setOnClickListener {

            if (selectedCar.isNotEmpty()) {

                startActivity(
                    Intent(
                        this,
                        Screen5MapActivity::class.java
                    )
                )

            } else {

                Toast.makeText(
                    this,
                    "Please select a car first",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // GO TO SCREEN 6 REVIEWS

        btnReviews.setOnClickListener {

            if (selectedCar.isNotEmpty()) {

                val intent = Intent(
                    this,
                    Screen6::class.java
                )

                // SEND SELECTED CAR
                intent.putExtra(
                    "car_name",
                    selectedCar
                )

                startActivity(intent)

            } else {

                Toast.makeText(
                    this,
                    "Please select a car first",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}