package com.example.simplecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.simplecalculator.model.Fraction

class MainActivity : AppCompatActivity() {
    private var lastResult: Fraction? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMin = findViewById<Button>(R.id.btnMinus)
        val btnMult = findViewById<Button>(R.id.btnMult)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        btnPlus.setOnClickListener { calculate('+') }
        btnMin.setOnClickListener { calculate('-') }
        btnMult.setOnClickListener { calculate('*') }
        btnDiv.setOnClickListener { calculate('/') }

        findViewById<Button>(R.id.btnDecimal).setOnClickListener {
            lastResult?.let {
                findViewById<TextView>(R.id.resDecimal).text = it.toDecimal(2)
            }
        }
    }

    private fun calculate(operation: Char) {
        try {
            val f1 = Fraction(
                findViewById<EditText>(R.id.num1).text.toString().toLong(),
                findViewById<EditText>(R.id.den1).text.toString().toLong()
            )
            val f2 = Fraction(
                findViewById<EditText>(R.id.num2).text.toString().toLong(),
                findViewById<EditText>(R.id.den2).text.toString().toLong()
            )

            val result = when (operation) {
                '+' -> f1.plus(f2)
                '-' -> f1.minus(f2)
                '*' -> f1.times(f2)
                '/' -> f1.div(f2)
                else -> f1
            }
            lastResult = result

            val (whole, num, den) = result.toMixedNumber()
            findViewById<TextView>(R.id.resWhole).text = if (whole != 0L) whole.toString() else ""
            findViewById<TextView>(R.id.resNum).text = if (num != 0L) num.toString() else ""
            findViewById<TextView>(R.id.resDen).text = if (num != 0L) den.toString() else ""

        } catch (e: Exception) {
            Toast.makeText(this, "Ошибка: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}