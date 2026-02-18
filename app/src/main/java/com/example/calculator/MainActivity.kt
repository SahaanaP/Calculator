package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etValue1 = findViewById<EditText>(R.id.etValue1)
        val etValue2 = findViewById<EditText>(R.id.etValue2)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)
        val btnMod = findViewById<Button>(R.id.btnMod)

        fun getValues(): Pair<Double, Double>? {
            val v1 = etValue1.text.toString().toDoubleOrNull()
            val v2 = etValue2.text.toString().toDoubleOrNull()

            if (v1 == null || v2 == null) {
                tvResult.text = "Enter valid values"
                return null
            }
            return Pair(v1, v2)
        }

        btnAdd.setOnClickListener {
            val values = getValues() ?: return@setOnClickListener
            tvResult.text = "Result: ${values.first + values.second}"
        }

        btnSub.setOnClickListener {
            val values = getValues() ?: return@setOnClickListener
            tvResult.text = "Result: ${values.first - values.second}"
        }

        btnMul.setOnClickListener {
            val values = getValues() ?: return@setOnClickListener
            tvResult.text = "Result: ${values.first * values.second}"
        }

        btnDiv.setOnClickListener {
            val values = getValues() ?: return@setOnClickListener
            if (values.second == 0.0) {
                tvResult.text = "Cannot divide by zero"
            } else {
                tvResult.text = "Result: ${values.first / values.second}"
            }
        }

        btnMod.setOnClickListener {
            val values = getValues() ?: return@setOnClickListener
            tvResult.text = "Result: ${values.first % values.second}"
        }
    }
}
