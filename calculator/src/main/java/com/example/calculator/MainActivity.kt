package com.example.calculator

import android.app.Activity
import android.os.Bundle
import android.widget.*
import java.math.BigDecimal
import java.math.MathContext

class MainActivity : Activity() {
    private lateinit var display: TextView
    private var first: BigDecimal? = null
    private var operator = ""
    private var startNew = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        display = findViewById(R.id.display)
        display.text = "0"

        val keys = findViewById<GridLayout>(R.id.keys)
        for (i in 0 until keys.childCount) {
            val key = keys.getChildAt(i) as Button
            key.setOnClickListener { press(key.text.toString()) }
        }
    }

    private fun press(key: String) {
        when (key) {
            "C" -> { display.text = "0"; first = null; operator = ""; startNew = true }
            "+", "-", "×", "÷" -> {
                if (!startNew) calculate()
                first = display.text.toString().toBigDecimalOrNull()
                operator = key
                startNew = true
            }
            "=" -> { calculate(); first = null; operator = ""; startNew = true }
            else -> {
                if (startNew) { display.text = if (key == ".") "0." else key; startNew = false }
                else if (key != "." || !display.text.contains(".")) display.append(key)
            }
        }
    }

    private fun calculate() {
        val a = first ?: return
        val b = display.text.toString().toBigDecimalOrNull() ?: return
        if (operator == "÷" && b.signum() == 0) {
            display.text = "Error"
            return
        }
        val result = when (operator) {
            "+" -> a + b
            "-" -> a - b
            "×" -> a * b
            "÷" -> a.divide(b, MathContext.DECIMAL64)
            else -> return
        }
        display.text = result.stripTrailingZeros().toPlainString()
    }
}
