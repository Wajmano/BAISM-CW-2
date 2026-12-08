package com.example.baismcw2

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pad = (16 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
        }

        val inputA = EditText(this).apply {
            hint = "Liczba A"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_SIGNED
        }
        val inputB = EditText(this).apply {
            hint = "Liczba B"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_SIGNED
        }
        val result = TextView(this).apply {
            textSize = 20f
            setPadding(0, pad, 0, 0)
        }

        fun compute(op: (Int, Int) -> Int) {
            val a = inputA.text.toString().toIntOrNull()
            val b = inputB.text.toString().toIntOrNull()
            result.text = if (a == null || b == null) "Podaj obie liczby" else "Wynik: ${op(a, b)}"
        }

        val btnAdd = Button(this).apply {
            text = "A + B"
            setOnClickListener { compute(Calculator::add) }
        }
        val btnSub = Button(this).apply {
            text = "A - B"
            setOnClickListener { compute(Calculator::subtract) }
        }

        root.addView(inputA)
        root.addView(inputB)
        root.addView(btnAdd)
        root.addView(btnSub)
        root.addView(result)
        setContentView(root)
    }
}
