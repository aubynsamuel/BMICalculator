package com.example.bmicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.widget.Toast.makeText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    lateinit var healthStatus: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val weightField = findViewById<EditText>(R.id.weightInputField)
        val heightField = findViewById<EditText>(R.id.heightInputfield)
        val calculateBtn = findViewById<Button>(R.id.calculateBtn)
        val bmiField = findViewById<TextView>(R.id.bmiValue)
        healthStatus = findViewById(R.id.healthStatus)

        calculateBtn.setOnClickListener {
            if (weightField.text.toString().isEmpty()) {
                makeText(this, "Weight cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (heightField.text.toString().isEmpty()) {
                makeText(this, "Height cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (heightField.text.toString().toInt() == 0) {
                makeText(this, "Height cannot be zero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (weightField.text.toString().toInt() == 0) {
                makeText(this, "Weight cannot be zero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val weight = weightField.text.toString().toInt()
            val height = heightField.text.toString().toInt()

            val bmi: Float = weight.toFloat() / ((height / 100.0f) * (height / 100.0f))
            bmiField.text = String.format(Locale.US, "%.2f", bmi)

            if (bmi < 18.5) {
                displayMessage(getString(R.string.underweight), getColor(R.color.orange))
            } else if (bmi >= 18.5 && bmi < 25) {
                displayMessage(getString(R.string.normal), getColor(R.color.green))
            } else if (bmi >= 25 && bmi < 30) {
                displayMessage(getString(R.string.overweight), getColor(R.color.orange))
            } else {
                displayMessage(getString(R.string.obese), getColor(R.color.red))
            }
        }
    }

    fun displayMessage(status: String, color: Int) {
        healthStatus.text = getString(R.string.you_are, status)
        healthStatus.setTextColor(color)
    }
}