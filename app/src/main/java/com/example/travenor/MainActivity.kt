package com.example.travenor

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var etX: EditText
    private lateinit var etN: EditText
    private lateinit var tvResult1: TextView

    private lateinit var etInputString: EditText
    private lateinit var tvResult2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etX = findViewById(R.id.etX)
        etN = findViewById(R.id.etN)
        tvResult1 = findViewById(R.id.tvResult1)

        etInputString = findViewById(R.id.etInputString)
        tvResult2 = findViewById(R.id.tvResult2)

        val btnCalc: Button = findViewById(R.id.btnCalc)
        val btnNormalize: Button = findViewById(R.id.btnNormalize)

        btnCalc.setOnClickListener(this)
        btnNormalize.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btnCalc -> calculateSum()
            R.id.btnNormalize -> normalizeText()
        }
    }

    // Завдання 1: Сума (x - k)^(k + 1) / k! від k = 1 до n
    private fun calculateSum() {
        val xStr = etX.text.toString()
        val nStr = etN.text.toString()

        if (xStr.isEmpty() || nStr.isEmpty()) {
            tvResult1.text = "Помилка: заповніть обидва поля!"
            return
        }

        val x = xStr.toDouble()
        val n = nStr.toInt()

        if (n < 1) {
            tvResult1.text = "Помилка: n має бути >= 1"
            return
        }

        var sum = 0.0
        var factorial = 1.0

        for (k in 1..n) {
            factorial *= k
            val numerator = (x - k).pow(k + 1)
            sum += numerator / factorial
        }

        tvResult1.text = String.format("Результат: %.4f", sum)
    }

    // Завдання 2: Видалення пробілів на початку/в кінці та заміна кількох пробілів на один
    private fun normalizeText() {
        val rawText = etInputString.text.toString()
        val normalized = rawText.trim().replace(Regex("\\s+"), " ")
        tvResult2.text = "Нормований рядок:\n\"$normalized\""
    }
}