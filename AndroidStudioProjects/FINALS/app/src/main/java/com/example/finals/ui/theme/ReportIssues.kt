package com.example.finals.ui.theme

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.finals.R

class ReportIssues : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_report_issues)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rgIssues = findViewById<RadioGroup>(R.id.rgIssues)
        val etOther = findViewById<EditText>(R.id.etOther)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // Initially hide "Others" input
        etOther.isEnabled = false
        etOther.alpha = 0.5f

        rgIssues.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.rbOthers) {
                etOther.isEnabled = true
                etOther.alpha = 1f
            } else {
                etOther.isEnabled = false
                etOther.alpha = 0.5f
                etOther.text.clear()
            }
        }

        btnSubmit.setOnClickListener {
            val selectedId = rgIssues.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an issue", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val issue = when (selectedId) {
                R.id.rbReckless -> "Reckless Driving"
                R.id.rbOverprice -> "Overprice Fare"
                R.id.rbBadExperience -> "Bad Experiences"
                R.id.rbOthers -> etOther.text.toString().ifEmpty {
                    Toast.makeText(this, "Please describe the issue", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                else -> ""
            }

            Toast.makeText(this, "Report Submitted:\n$issue", Toast.LENGTH_LONG).show()

            // Reset
            rgIssues.clearCheck()
            etOther.text.clear()
            etOther.isEnabled = false
            etOther.alpha = 0.5f
        }
    }
}