
/*
 * Name: Vincent Gutierrez
 * Date: November 28, 2026
 * 2.4 Performance Assessment
 * Temperature Conversion App
 */

package com.example.temperatureconversionapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(bars.left, bars.top,
                bars.right, bars.bottom)
            insets
        }

        title = "Vincent Gutierrez - Temperature Conversion"

        val temperature = findViewById<EditText>(R.id.temperatureInput)
        val result = findViewById<TextView>(R.id.resultText)
        val fahrenheitButton = findViewById<Button>(R.id.btnFahrenheit)
        val celsiusButton = findViewById<Button>(R.id.btnCelsius)

        // Convert Fahrenheit to Celsius
        fahrenheitButton.setOnClickListener {

            val value = temperature.text.toString().toDoubleOrNull()

            if (value == null || !value.isFinite()) {
                result.text = "No conversion"
                Toast.makeText(this,
                    "Enter a valid temperature",
                    Toast.LENGTH_SHORT).show()

            } else if (value < -100 || value > 250) {
                result.text = "Out of range"
                Toast.makeText(this,
                    "Fahrenheit must be between -100 and 250",
                    Toast.LENGTH_LONG).show()

            } else {
                val converted = (value - 32) * 5.0 / 9.0
                result.text = String.format(
                    Locale.US, "%.2f °C", converted)
            }
        }

        // Convert Celsius to Fahrenheit
        celsiusButton.setOnClickListener {

            val value = temperature.text.toString().toDoubleOrNull()

            if (value == null || !value.isFinite()) {
                result.text = "No conversion"
                Toast.makeText(this,
                    "Enter a valid temperature",
                    Toast.LENGTH_SHORT).show()

            } else if (value < -75 || value > 125) {
                result.text = "Out of range"
                Toast.makeText(this,
                    "Celsius must be between -75 and 125",
                    Toast.LENGTH_LONG).show()

            } else {
                val converted = (value * 9.0 / 5.0) + 32
                result.text = String.format(
                    Locale.US, "%.2f °F", converted)
            }
        }
    }
}
