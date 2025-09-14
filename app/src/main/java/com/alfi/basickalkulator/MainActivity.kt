package com.alfi.basickalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView
    private lateinit var button0: Button
    private lateinit var button1: Button
    private lateinit var button2: Button
    private lateinit var button3: Button
    private lateinit var button4: Button
    private lateinit var button5: Button
    private lateinit var button6: Button
    private lateinit var button7: Button
    private lateinit var button8: Button
    private lateinit var button9: Button
    private lateinit var buttonClear: Button
    private lateinit var buttonEquals: Button
    private lateinit var buttonSubstract: Button
    private lateinit var buttonAdd: Button
    private lateinit var buttonMultiply: Button
    private lateinit var buttonDivide: Button
    private var operand1: Double? = null
    private var pendingOperation = ""
    private var isNewCalculation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        resultTextView = findViewById(R.id.resultTextView)
        button0 = findViewById(R.id.button0)
        button1 = findViewById(R.id.button1)
        button2 = findViewById(R.id.button2)
        button3 = findViewById(R.id.button3)
        button4 = findViewById(R.id.button4)
        button5 = findViewById(R.id.button5)
        button6 = findViewById(R.id.button6)
        button7 = findViewById(R.id.button7)
        button8 = findViewById(R.id.button8)
        button9 = findViewById(R.id.button9)
        buttonClear = findViewById(R.id.buttonClear)
        buttonEquals = findViewById(R.id.buttonEquals)
        buttonAdd = findViewById(R.id.buttonAdd)
        buttonSubstract = findViewById(R.id.buttonSubtract)
        buttonMultiply = findViewById(R.id.buttonMultiply)
        buttonDivide = findViewById(R.id.buttonDivide)

        button0.setOnClickListener { onNumberClick("0") }
        button1.setOnClickListener { onNumberClick("1") }
        button2.setOnClickListener { onNumberClick("2") }
        button3.setOnClickListener { onNumberClick("3") }
        button4.setOnClickListener { onNumberClick("4") }
        button5.setOnClickListener { onNumberClick("5") }
        button6.setOnClickListener { onNumberClick("6") }
        button7.setOnClickListener { onNumberClick("7") }
        button8.setOnClickListener { onNumberClick("8") }
        button9.setOnClickListener { onNumberClick("9") }

        buttonClear.setOnClickListener {
            resultTextView.text = "0"
        }
        buttonAdd.setOnClickListener {
            operand1 = resultTextView.text.toString().toDouble()
            pendingOperation = "+"
            resultTextView.text = "0"
        }
        buttonSubstract.setOnClickListener {
            operand1 = resultTextView.text.toString().toDouble()
            pendingOperation = "-"
            resultTextView.text = "0"
        }
        buttonMultiply.setOnClickListener {
            operand1 = resultTextView.text.toString().toDouble()
            pendingOperation = "*"
            resultTextView.text = "0"
        }
        buttonDivide.setOnClickListener {
            operand1 = resultTextView.text.toString().toDouble()
            pendingOperation = "/"
            resultTextView.text = "0"
        }
        buttonEquals.setOnClickListener {
            val operand2 = resultTextView.text.toString().toDoubleOrNull()
            if (operand1 != null && operand2 != null) {
                val result = when (pendingOperation) {
                    "+" -> operand1!! + operand2
                    "-" -> operand1!! - operand2
                    "*" -> operand1!! * operand2
                    "/" -> {
                        if (operand2 == 0.0) {
                            "NaN"
                        } else {
                            operand1!! / operand2
                        }
                    }
                    else -> 0.0
                }
                resultTextView.text = result.toString()
                operand1 = null
                pendingOperation = ""
                isNewCalculation = true
            }
        }
    }
    private fun MainActivity.onNumberClick(number: String) {
        if (isNewCalculation || resultTextView.text == "0") {
            resultTextView.text = number
            isNewCalculation = false
        } else {
            resultTextView.append(number)
        }
    }
}